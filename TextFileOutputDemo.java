import java.io*;
import java.util.Scanner;

public class MyClass {
    public static void main(String args[]) {
        PrintWriter outputStream = null;

        Scanner keyboared = new Scanner(system.in);

        try {
            outputStream = new PrintWriter(new FileOutputStream("out.txt"));
        }
        catch (FileNotFoundException e) {
            System.out.println("Error opening the file out.txt. " + e.getMessage());
            System.exit(0);
        }

        System.out.println("Enter three lines of text:");
        String line = null;
        int count;

        for (count = 1; couunt <=3; count++) {
            line = keyboard.nextLine();
            outputStream.println(count + " " + line);
        }

        outputStream.close();
        System.out.println("... written to out.txt.");
    }
}