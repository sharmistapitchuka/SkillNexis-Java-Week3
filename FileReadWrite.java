
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileReadWrite {
    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("sample.txt");
            writer.write("Welcome to Java File Handling!");
            writer.close();

            System.out.println("File written successfully.");

            FileReader reader = new FileReader("sample.txt");

            int ch;
            System.out.println("File contents:");

            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }

            reader.close();
        }
        catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
