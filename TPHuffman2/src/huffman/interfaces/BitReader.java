package huffman.interfaces;

import java.io.InputStream;
import java.io.IOException;

public interface BitReader {

    public void using(InputStream is);

    public int readBit() throws IOException;

    public void flush();
}