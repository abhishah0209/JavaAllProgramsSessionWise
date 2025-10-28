package lacture24;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class FileCreate
{
    public static void main(String[] args) {
        File file = new File("\\Users\\abhi\\IdeaProjects\\STAD\\Yelowsoft.txt");
        try{
            if(file.createNewFile())
            {   System.out.println("Your New File is created successfully");
                try{
                    FileWriter fileWriter = new FileWriter(file);
                    fileWriter.write("Hello Abhi, Your data is entered in this file");
                    fileWriter.close();
                    FileReader fileReader = new FileReader(file);
                    int read;
                    while ((read = fileReader.read()) != -1)
                    {
                        System.out.print((char) read);
                    }
                    System.out.println(" ");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("Same File name already exist");
                file.delete();
                System.out.println("We found same file was their,so we have deleted that file");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Your File content length is: " +file.length());
        System.out.println("Your File Name is :" +file.getName());
        System.out.println("Your File Path is: " +file.getAbsolutePath());
    }
}