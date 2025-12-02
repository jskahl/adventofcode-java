import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.math.*;

public class PartTwo {
    static int position = 50;
    static int password = 0;
    static int counter = 0;

    public static void getZero(char direction, int steps) {
        for (int c = 0; c < steps; c++) {

            if (direction == 'R') {
                position++;
                if (position > 99)
                    position = 0;
            } 

            if (direction == 'L') {
                position--;
                if (position < 0)
                    position = 99;
            }

            if (position == 0)
                password++;
        }
    }

    public static void main(String[] args) {
        File file = new File("input.txt");

        try (Scanner line = new Scanner(file)) {
            while (line.hasNextLine()) {
                String data = line.nextLine();

                String stepsString = data.substring(1);

                char direction = data.charAt(0);
                int steps = Integer.parseInt(stepsString);

                getZero(direction, steps);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error.");
        }
        System.out.println("Password: " + password);
    }

}
