package lacture22;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class CheckedException
{
    public static void main(String[] args) throws FileNotFoundException {
        try {
            FileReader file = new FileReader("abhi.txt");
        }
        catch (FileNotFoundException  file)
        {
            System.out.println("File Not Found");
        }
    }
}