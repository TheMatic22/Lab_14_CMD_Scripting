import javax.swing.*;
import java.io.*;
public class FileInspector {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser("src");
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();

            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {

                    System.out.println(line);


                    lineCount++;


                    if (!line.trim().isEmpty()) {
                        String[] words = line.trim().split("\\s+");
                        wordCount += words.length;
                    }


                    charCount += line.length();
                }


                System.out.println("\n--- File Summary Report ---");
                System.out.println("File name: " + file.getName());
                System.out.println("Number of lines: " + lineCount);
                System.out.println("Number of words: " + wordCount);
                System.out.println("Number of characters: " + charCount);

            } catch (IOException e) {
                System.out.println("Error Reading File: " + e.getMessage());
            }
        } else {
            System.out.println("No file selected.");
        }
    }
}
