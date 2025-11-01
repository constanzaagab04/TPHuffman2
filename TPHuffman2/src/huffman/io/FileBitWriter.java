package huffman.io;

import huffman.interfaces.BitWriter;
import java.io.OutputStream;
import java.io.IOException;

public class FileBitWriter implements BitWriter {

    private OutputStream os;
    private int buffer;
    private int bitsInBuffer;

    public FileBitWriter() {
        this.buffer = 0;
        this.bitsInBuffer = 0;
    }

    @Override
    public void using(OutputStream os) {
        this.os = os;
    }

    @Override
    public void writeBit(int bit) throws IOException {
        if (os == null) {
            throw new IllegalStateException("Output stream no establecido.");
        }
        if (bit != 0 && bit != 1) {
            throw new IllegalArgumentException("El bit a escribir debe ser 0 o 1.");
        }

        buffer <<= 1;
        buffer |= bit;

        bitsInBuffer++;

        if (bitsInBuffer == 8) {
            os.write(buffer);
            buffer = 0;
            bitsInBuffer = 0;
        }
    }

    @Override
    public void flush() throws IOException {
        if (os == null) return;

        if (bitsInBuffer > 0) {
            // Rellena con ceros a la derecha
            int padding = 8 - bitsInBuffer;
            buffer <<= padding;

            os.write(buffer);

            buffer = 0;
            bitsInBuffer = 0;
        }
    }
}