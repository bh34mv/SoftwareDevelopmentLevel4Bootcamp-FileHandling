import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class MyClass {
    public static void main(String[] args) {
        String fileName = null;

        try {
            Scanner keyboard = new Scanner(System.in);
            System.out.println("Enter file name:");
            fileName = keyboard.nextLine();

            BufferedReader inputStream = new BufferedReader(new FileReader(fileName));

            String line1 = inputStreamreadLine();
            String line2 = inputStreamreadLine();

            System.out.println("The first line in " + fileName + "is");
            System.out.println(line1);

            System.out.println("The second line in " + fileName + "is");
            System.out.println(line2);

            inputStream.close();

        } catch (FileNotFoundException e) {
            System.out.println("File " + fileName + " not found.") ;
        } catch (IOException e) {
            System.out.println("Error reading from file " + fileName);
        }
    }
}           