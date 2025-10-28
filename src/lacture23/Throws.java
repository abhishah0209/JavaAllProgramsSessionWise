package lacture23;

import java.io.IOException;

public class Throws
{
    public static void main(String[] args) throws IOException {
        checkFile();
    }

    public static void checkFile() throws IOException {
        throw new IOException("File not found");
    }
}
