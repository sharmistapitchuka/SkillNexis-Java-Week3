
import java.io.*;
import java.util.*;

public class WordFrequency {
    public static void main(String[] args) {

        HashMap<String, Integer> frequency = new HashMap<>();

        try {
            File file = new File("input.txt");
            Scanner sc = new Scanner(file);

            while (sc.hasNext()) {
                String word = sc.next().toLowerCase()
                        .replaceAll("[^a-z0-9]", "");

                if (!word.isEmpty()) {
                    frequency.put(word,
                        frequency.getOrDefault(word, 0) + 1);
                }
            }

            sc.close();

            FileWriter writer = new FileWriter("output.txt");

            for (String word : frequency.keySet()) {
                writer.write(word + " : " +
                        frequency.get(word) + "\n");
            }

            writer.close();

            System.out.println("Word frequency calculated!");
            System.out.println("Result saved in output.txt");

        }
        catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
