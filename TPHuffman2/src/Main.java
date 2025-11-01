import huffman.core.HuffmanCompressor;
import huffman.core.HuffmanDecompressor;

import java.io.File;

public class Main {

    private static final String HUFF_EXTENSION = ".huff";

    public static void main(String[] args) {

        // 1. Lógica de Manejo de Línea de Comandos
        if (args.length != 1) {
            System.out.println("Uso:");
            System.out.println("  java -jar TPHuffman2.jar <nombre_archivo>");
            System.out.println("\nEl programa comprime o descomprime basado en la extensión.");
            return;
        }

        String inputPath = args[0];

        File inputFile = new File(inputPath);
        if (!inputFile.exists()) {
            System.err.println("Error: Archivo no encontrado en la ruta: " + inputPath);
            return;
        }

        System.out.println("--- Compresor/Descompresor Huffman ---");
        System.out.println("Archivo de entrada: " + inputPath);

        // 2 -  Logica de Decisión (compresion / descompresion)

        if (inputPath.endsWith(HUFF_EXTENSION)) {
            // Caso 1 - Si el archivo termina en .huff entonces debemos DESCOMPRIMIR

            String outputPath = inputPath.substring(0, inputPath.length() - HUFF_EXTENSION.length());
            System.out.println("Operación: DESCOMPRIMIR");
            System.out.println("Archivo de salida: " + outputPath);

            HuffmanDecompressor decompressor = new HuffmanDecompressor();
            decompressor.decompress(inputPath, outputPath);

        } else {
            // Caso 2: Si el archivo NO termina en .huff entonces debemos COMPRIMIR

            String outputPath = inputPath + HUFF_EXTENSION;
            System.out.println("Operación: COMPRIMIR");
            System.out.println("Archivo de salida: " + outputPath);

            HuffmanCompressor compressor = new HuffmanCompressor();
            compressor.compress(inputPath, outputPath);
        }
    }
}