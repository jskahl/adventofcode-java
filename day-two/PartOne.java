import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.File;

public class PartOne {
    static int totalSum = 0;

    public static boolean checkValidation(Long f, Long s) { // f = first and s = second
        return true;
    }

    public static void main(String[] args) {
        // Get input file content
        File file = new File("input.txt");

        try (Scanner data = new Scanner(file)) {
            String allIds = data.nextLine();
            // Replace all hifens with commas for spliting all id's
            String separatedIds = allIds.replace("-", ",");

            // Make a array of all of the id's
            String[] arrayIds = separatedIds.split(",");

            // Arrays lists for separating id's
            ArrayList<Long> validIds = new ArrayList<Long>();
            ArrayList<Long> invalidIds = new ArrayList<Long>();

            // Loops through all ids
            for (String i : arrayIds) {
                Boolean isValid = checkValidation(i);

                if (isValid) validIds.add(Long.parseLong(i));
                if (!isValid) invalidIds.add(Long.parseLong(i));
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error.");
        }
    }
}
