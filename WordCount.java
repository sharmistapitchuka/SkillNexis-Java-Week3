
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class WordCount {
    public static void main(String[] args) {

        try {
            File file = new File("sample.txt");
            Scanner sc = new Scanner(file);

            int count = 0;

            while (sc.hasNext()) {
                sc.next();
                count++;
            }

            System.out.println("Total words: " + count);

            sc.close();
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}
