package huffman.io;

import huffman.interfaces.BitReader;
import java.io.InputStream;
import java.io.IOException;

public class FileBitReader implements BitReader {

    private InputStream is;
    private int buffer;
    private int bitsInBuffer;

    public FileBitReader() {
        this.buffer = 0;
        this.bitsInBuffer = 0;
    }

    @Override
    public void using(InputStream is) {
        this.is = is;
    }

    private boolean fillBuffer() throws IOException {
        if (is == null) {
            throw new IllegalStateException("Input stream no establecido.");
        }

        int byteRead = is.read();

        if (byteRead == -1) {
            return false; // EOF
        }

        this.buffer = byteRead;
        this.bitsInBuffer = 8;
        return true;
    }

    @Override
    public int readBit() throws IOException {
        if (bitsInBuffer == 0) {
            if (!fillBuffer()) {
                return -1; // End of File
            }
        }

        int bit = (buffer >> (bitsInBuffer - 1)) & 1;

        bitsInBuffer--;

        return bit;
    }

    @Override
    public void flush() {
        // Para reiniciar el estado int del buffer
        this.buffer = 0;
        this.bitsInBuffer = 0;
    }
}