package huffman.model;

public class HuffmanInfo implements Comparable<HuffmanInfo> {

    // c: caracter o byte
    private int c;
    // n: frecuencia
    private int n;
    // left: puntero al hijo izquierdo
    private HuffmanInfo left;
    // right: puntero al hijo derecho
    private HuffmanInfo right;

    // Constructor para hojas (byte real)
    public HuffmanInfo(int c, int n) {
        this.c = c;
        this.n = n;
        this.left = null;
        this.right = null;
    }

    // Constructor para nodos internos
    public HuffmanInfo(HuffmanInfo left, HuffmanInfo right) {
        this.c = -1; // para nodos internos
        this.n = left.getN() + right.getN();
        this.left = left;
        this.right = right;
    }

    // Getters
    public int getC() { return c; }
    public int getN() { return n; }
    public HuffmanInfo getLeft() { return left; }
    public HuffmanInfo getRight() { return right; }

    public boolean isLeaf() {
        return left == null && right == null;
    }

    // Deja que la PriorityQueue ordene los nodos por frecuencia
    @Override
    public int compareTo(HuffmanInfo other) {
        return Integer.compare(this.n, other.n);
    }

    @Override
    public String toString() {
        return "HuffmanInfo [c=" + c + ", n=" + n + "]";
    }
}