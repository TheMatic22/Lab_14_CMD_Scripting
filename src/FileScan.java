import javax.swing.*;
import java.io.*;
import java.util.Scanner;

public class FileScan {
    public static void main(String[] args) {
        File file = null;

        if (args.length > 0) {
            file = new File("src/" + args[0]);  // assumes file is in src directory
            if (!file.exists()) {
                System.out.println("File not found: " + args[0]);
                return;
            }
        } else {
            JFileChooser chooser = new JFileChooser("src"); // start in src directory
            int result = chooser.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                file = chooser.getSelectedFile();
            } else {
                System.out.println("No file selected. Exiting.");
                return;
            }
        }

        try (Scanner scanner = new Scanner(file)) {
            System.out.println("Scanning file: " + file.getName());
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.println(line); // print each line
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
