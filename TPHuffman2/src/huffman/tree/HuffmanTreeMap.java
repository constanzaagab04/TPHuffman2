package huffman.tree;

import huffman.model.HuffmanInfo;
import java.util.HashMap;
import java.util.Set;

public class HuffmanTreeMap {

    private HashMap<Integer, String> codeMap;

    public HuffmanTreeMap(HuffmanInfo root) {
        this.codeMap = new HashMap<>();

        generateCodes(root, "");
    }

    private void generateCodes(HuffmanInfo node, String code) {
        if (node == null) return;

        if (node.isLeaf()) {
            // Si es una hoja entonces es un byte
            codeMap.put(node.getC(), code);
        } else {
            // Rama izquierda: agrega 0
            generateCodes(node.getLeft(), code + "0");
            // Rama derecha: agrega 1
            generateCodes(node.getRight(), code + "1");
        }
    }

    public Set<Integer> keys() {
        return codeMap.keySet();
    }

    public String get(int byteValue) {
        return codeMap.get(byteValue);
    }
}