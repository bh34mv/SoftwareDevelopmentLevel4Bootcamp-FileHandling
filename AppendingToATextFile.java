import java.io.file;
import java.io.*;
import java.util.Scanner;
import java.io.IOException;

public class Main{
    public static void main(String args[]){
        Writer writer = new Writer();

        writer.run();
    }
}

class Writer{
    Scanner in;
    PrinterWriter outputStream;
    File out;

    public void run(){
        in = new Scanner(System.in);

        try{
            out = new File("out.txt");
            if(out.createNewFile()) System.out.println("file created out.txt");
            else System.out.println("file out.txt already exists");

            outputStream = new PrintWriter(new FileOutputStream("out.txt"));
        }catch (IOException e){
            System.out.println("Error creating the file out.txt. " + e.getMessage()):
        }
        write();

        outputStream.close();
        System.out.println("EXIT");

    }

    public voidwrite(){
        System.out.println("Enter lines of text, terminate with END");
        String line;
        boolean exit = false;
        int count = 1;

        while(!exit){
            line = in.nextLine();
            if (line.contains("END")) exit = true;
            else outputStream.println(count++ + "" + line);
        }
    }
}