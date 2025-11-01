package huffman.core;

import huffman.io.FileBitReader;
import huffman.model.HuffmanInfo;
import huffman.model.HuffmanTable;

import java.io.*;
import java.util.PriorityQueue;

public class HuffmanDecompressor {

    private HuffmanTable[] frequencyTable;
    private HuffmanInfo huffmanTreeRoot;

    public HuffmanDecompressor() {
        frequencyTable = new HuffmanTable[256];
        for (int i = 0; i < 256; i++) {
            frequencyTable[i] = new HuffmanTable();
        }
    }

    // 1. Lee la tabla de frecuencias del encabezado del archivo comprimido
    private long readFrequencies(InputStream is) throws IOException {
        long totalBytes = 0;
        for (int i = 0; i < 256; i++) {
            // Lee 4 bytes para reconstruir la frecuencia
            int b1 = is.read();
            int b2 = is.read();
            int b3 = is.read();
            int b4 = is.read();

            if (b4 == -1) {
                throw new EOFException("Archivo comprimido corrupto: Faltan datos del encabezado.");
            }

            // Reconstruye el entero (frecuencia)
            int freq = (b1 << 24) | (b2 << 16) | (b3 << 8) | b4;

            frequencyTable[i].setN(freq);
            totalBytes += freq;
        }
        return totalBytes;
    }

    // 2. Reconstruye el arbol de Huffman a partir de las frecuencias leidas
    private void rebuildTree() {
        PriorityQueue<HuffmanInfo> pq = new PriorityQueue<>();

        for (int i = 0; i < 256; i++) {
            if (frequencyTable[i].getN() > 0) {
                pq.add(new HuffmanInfo(i, frequencyTable[i].getN()));
            }
        }

        if (pq.isEmpty()) return;
        if (pq.size() == 1) {
            huffmanTreeRoot = new HuffmanInfo(pq.poll(), null);
            return;
        }

        while (pq.size() > 1) {
            HuffmanInfo left = pq.poll();
            HuffmanInfo right = pq.poll();
            HuffmanInfo parent = new HuffmanInfo(left, right);
            pq.add(parent);
        }

        huffmanTreeRoot = pq.poll();
    }

    // 3. Leo bit por bit recorriendo el árbol para obtener los bytes originales

    private void decodeData(InputStream is, String outputPath, long totalOriginalBytes) throws IOException {
        try (OutputStream os = new FileOutputStream(outputPath)) {
            FileBitReader reader = new FileBitReader();
            reader.using(is);

            long bytesWritten = 0;
            HuffmanInfo current = huffmanTreeRoot;

            while (bytesWritten < totalOriginalBytes) {
                int bit = reader.readBit();
                if (bit == -1) {
                    // Esto no debería pasar si totalOriginalBytes es correcto
                    break;
                }

                if (bit == 0) {
                    current = current.getLeft();
                } else { // bit == 1
                    current = current.getRight();
                }

                // Si llegamos a una hoja encontramos el byte original
                if (current.isLeaf()) {
                    os.write(current.getC());
                    bytesWritten++;
                    current = huffmanTreeRoot; // Reiniciar en la raíz para el próximo byte
                }
            }
        }
    }

    public void decompress(String inputPath, String outputPath) {
        try (InputStream is = new FileInputStream(inputPath)) {

            System.out.println("1. Leyendo frecuencias del encabezado...");
            long totalOriginalBytes = readFrequencies(is);

            if (totalOriginalBytes == 0) {
                System.out.println("Archivo vacío. Descompresión terminada.");
                return;
            }

            System.out.println("2. Reconstruyendo el árbol de Huffman...");
            rebuildTree();

            System.out.println("3. Decodificando datos a: " + outputPath);
            decodeData(is, outputPath, totalOriginalBytes);

            System.out.println("Descompresión exitosa.");

        } catch (IOException e) {
            System.err.println("Error durante la descompresión: " + e.getMessage());
        }
    }
}