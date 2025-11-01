package huffman.model;

public class HuffmanTable {

    private int n; // frecuencia
    private String cod;

    public HuffmanTable() {
        this.n = 0;
        this.cod = "";
    }

    // Getters y Setters
    public int getN() { return n; }
    public String getCod() { return cod; }
    public void setN(int n) { this.n = n; }
    public void setCod(String cod) { this.cod = cod; }

    @Override
    public String toString() {
        return "HuffmanTable [n=" + n + ", cod='" + cod + "']";
    }
}