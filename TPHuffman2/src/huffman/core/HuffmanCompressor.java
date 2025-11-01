package huffman.core;

import huffman.io.FileBitWriter;
import huffman.model.HuffmanInfo;
import huffman.model.HuffmanTable;
import huffman.tree.HuffmanTreeMap;

import java.io.*;
import java.util.Arrays;
import java.util.PriorityQueue;

/*/
Esta clase:
1- Toma un archivo
2 - Lo analiza para encontrar las frecuencias de sus bytes
3 - construye un árbol de codificación óptimo
4 - Escribe los datos codificados bit a bit en un nuevo archivo.
 */

public class HuffmanCompressor {

    private HuffmanTable[] frequencyTable; // Array de 256 para frecuencias // cada elemento es un objeto
    private HuffmanInfo huffmanTreeRoot;   // Raíz del arbol
    private HuffmanTreeMap codeMap;       // Mapa de codigos generado


    public HuffmanCompressor() {
        // Inicializa la tabla de frecuencias para 256 bytes
        frequencyTable = new HuffmanTable[256];
        for (int i = 0; i < 256; i++) {
            frequencyTable[i] = new HuffmanTable();
        }
    }


    //1. Cuenta las frecuencias de los bytes en el archivo de entrada.

    private void countFrequencies(String inputPath) throws IOException {
        try (InputStream is = new FileInputStream(inputPath)) {
            int byteRead;
            while ((byteRead = is.read()) != -1) {
                // Incrementa la frecuencia del byte leído
                frequencyTable[byteRead].setN(frequencyTable[byteRead].getN() + 1);
            }
        }
    }

    // 2 - Construyo arbol
    private void buildTree() {

        // 1 - Ordeno los elementos por frecuencia
        PriorityQueue<HuffmanInfo> pq = new PriorityQueue<>();

        // 2 - Agrego todas las hojas con frecuencia > 0
        for (int i = 0; i < 256; i++) {
            if (frequencyTable[i].getN() > 0) {
                pq.add(new HuffmanInfo(i, frequencyTable[i].getN()));
            }
        }

        // CASO LIMITE : archivo vacío o con un solo byte
        if (pq.isEmpty()) return;
        if (pq.size() == 1) {
            // Si solo hay un símbolo, se crea un nodo padre dummy
            huffmanTreeRoot = new HuffmanInfo(pq.poll(), null);
            return;
        }

        // Proceso de construcción del árbol
        while (pq.size() > 1) {  // mientras la cola tenga mas de un nodo
            // Extraigo clos nodos con la menor frecuenci ag
            HuffmanInfo left = pq.poll();
            HuffmanInfo right = pq.poll();
            // Creo nuevo nodo padre con ;la frecuencia nueva (la suma de la frecuencia d elos hijos
            HuffmanInfo parent = new HuffmanInfo(left, right);
            // Inserto el nodo padre en la cola
            pq.add(parent);
        }
        huffmanTreeRoot = pq.poll();
    }

    // Recorro el arbol para obtener el codigo binario final de cada byte.
    private void generateCodes() {
        if (huffmanTreeRoot == null) return;
        codeMap = new HuffmanTreeMap(huffmanTreeRoot);
        // asignos los codigos generados a la tabla de frecuencias
        for (int b : codeMap.keys()) {
            frequencyTable[b].setCod(codeMap.get(b));
        }
    }

    // escribe el archivo comprimido usando la codificación bit a bit.
    private void writeCompressedFile(String inputPath, String outputPath) throws IOException {
        // uso try-with-resources para asegurar el cierre del stream
        try (OutputStream os = new FileOutputStream(outputPath);
             InputStream is = new FileInputStream(inputPath)) {

            FileBitWriter writer = new FileBitWriter();
            writer.using(os);

            // --- A. Escribir Encabezado (Tabla de Frecuencias) ---
            // Una forma simple: escribir las 256 frecuencias (usando 4 bytes por frecuencia)
            for (int i = 0; i < 256; i++) {
                // Escribimos la frecuencia como un entero de 4 bytes
                int freq = frequencyTable[i].getN();
                os.write((freq >> 24) & 0xFF);
                os.write((freq >> 16) & 0xFF);
                os.write((freq >> 8) & 0xFF);
                os.write(freq & 0xFF);
            }

            // --- B. Escribir Datos Codificados ---
            int byteRead;
            while ((byteRead = is.read()) != -1) {
                String code = frequencyTable[byteRead].getCod();
                for (char bitChar : code.toCharArray()) {
                    writer.writeBit(bitChar == '1' ? 1 : 0);
                }
            }

            // --- C. Flush y Cierre ---
            writer.flush(); // Escribe el ultm byte parcial
        }
    }

    public void compress(String inputPath, String outputPath) {
        try {
            System.out.println("1. Contando frecuencias...");
            countFrequencies(inputPath);

            System.out.println("2. Construyendo el arbol de Huffman...");
            buildTree();

            if (huffmanTreeRoot == null) {
                System.out.println("Archivo vacío. Compresión terminada.");
                return;
            }

            System.out.println("3. Generando códigos...");
            generateCodes();

            System.out.println("4. Escribiendo archivo comprimido a: " + outputPath);
            writeCompressedFile(inputPath, outputPath);

            System.out.println("Compresión exitosa.");

        } catch (IOException e) {
            System.err.println("Error durante la compresión: " + e.getMessage());
        }
    }
}