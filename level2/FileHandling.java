package level2;
import java.io.*;
public class FileHandling {


    public static void main(String[] args) {
        String inputFile = "input.txt";
        String outputFile = "output.txt";

        try {
            // Reading from file
            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            String line;
            int lineCount = 0, wordCount = 0;

            while ((line = reader.readLine()) != null) {
                lineCount++;
                String[] words = line.split("\\s+");
                wordCount += words.length;
            }
            reader.close();

            // Writing to another file
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));
            writer.write("Lines: " + lineCount + "\n");
            writer.write("Words: " + wordCount + "\n");
            writer.close();

            System.out.println("File processed. Output written to " + outputFile);

        } catch (FileNotFoundException e) {
            System.out.println("Error: Input file not found.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

