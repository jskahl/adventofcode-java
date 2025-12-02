import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.math.*;

public class PartOne {
    static int position = 50;
    static int password = 0;

    public static void getZero(char direction, int steps) {
        if (direction == 'R') {
            position = position + steps;

            if (position == 0) {
                password++;
                return;
            }

            while (position > 99) {
                int toSum = position - 100;
                position = 0;
                position = position + toSum;
            }

            if (position == 0) {
                password++;
                return;
            }
        }

        if (direction == 'L') {
            position = position - steps;

            if (position == 0) {
                password++;
                return;
            }

            while (position < 0) {
                int toSub = Math.abs(position);
                position = 100;
                position = position - toSub;
            }

            if (position == 0) {
                password++;
                return;
            }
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
        } finally {
           System.out.println("Password: " + password); 
        }
    }

}
