import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
public class DataSaver {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();

        int idCounter = 0;
        String fileName;

        boolean moreRecords = true;
        while (moreRecords) {
            System.out.println("Enter First Name: ");
            String firstName = scan.nextLine();

            System.out.println("Enter Last Name: ");
            String lastName = scan.nextLine();

            String idNumber = String.format("%06d", idCounter++);
            idCounter++;

            System.out.println("Enter email address: ");
            String email = scan.nextLine();

            System.out.println("Enter Year of Birth: ");
            String yearOfBirth = scan.nextLine();

            String record = firstName + " " + lastName + " " + idNumber + " " + email + " " + yearOfBirth;
            records.add(record);

            System.out.println("Do You want to add another record? [Y/N]: ");
            String response = scan.nextLine().trim().toUpperCase();
            if (response.equals("Y")) {
                moreRecords = false;
            }else if (response.equals("N")) {
                moreRecords = false;
            }else if (response.equals("YES")) {
                moreRecords = true;
            }else {
                System.out.println("Thank You for Inputing a Record");
            }
        }
        System.out.print("Enter file name to save (include .csv): ");
        fileName = scan.nextLine();

        try (FileWriter writer = new FileWriter("src/" + fileName)) {
            for (String rec : records) {
                writer.write(rec + "\n");
            }
            System.out.println("Data saved successfully to " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
