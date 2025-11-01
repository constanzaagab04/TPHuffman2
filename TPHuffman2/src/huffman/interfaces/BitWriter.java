package huffman.interfaces;

import java.io.OutputStream;
import java.io.IOException;

public interface BitWriter {

    public void using(OutputStream os);

    public void writeBit(int bit) throws IOException;

    public void flush() throws IOException;
}