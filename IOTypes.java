import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

/**
 * This class demonstrates two ways to get user input in Java:
 * 1. Using the Scanner class (modern, simpler).
 * 2. Using the BufferedReader class (traditional, faster).
 */
public class IOTypes {

    public static void main(String[] args) throws IOException {
        System.out.println("--- DEMONSTRATING INPUT WITH SCANNER CLASS ---");
        ioWithScanner();

        System.out.println("\n--- DEMONSTRATING INPUT WITH BUFFEREDREADER CLASS ---");
        ioWithBufferedReader();
    }

    /**
     * Demonstrates getting user input using the Scanner class.
     */
    public static void ioWithScanner() {
        // Scanner is attached to the standard input stream (the console).
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("Enter your GPA: ");
        double gpa = scanner.nextDouble();

        // IMPORTANT: After nextInt() or nextDouble(), a newline character is left in the buffer.
        // We must consume it before reading the next line of text.
        scanner.nextLine(); 

        System.out.print("Enter your favorite quote: ");
        String quote = scanner.nextLine();

        System.out.println("\n--- Scanner Input Received ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
        System.out.println("Quote: " + quote);

        // It's good practice to close the scanner when you're done with it.
        // Note: Closing a Scanner wrapped around System.in will also close System.in,
        // so you generally only do this at the very end of your program.
        // For this demo, we will not close it to allow the next method to run.
        // scanner.close(); 
    }

    /**
     * Demonstrates getting user input using the BufferedReader class.
     * The `throws IOException` is necessary because I/O operations can fail.
     */
    public static void ioWithBufferedReader() throws IOException {
        // We wrap System.in (a byte stream) in an InputStreamReader (a character stream),
        // which is then wrapped in a BufferedReader for efficiency.
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter your name: ");
        String name = reader.readLine();

        System.out.print("Enter your age: ");
        // readLine() only reads Strings, so we must manually parse it to an integer.
        int age = Integer.parseInt(reader.readLine());

        System.out.print("Enter your GPA: ");
        // Similarly, we parse the String to a double.
        double gpa = Double.parseDouble(reader.readLine());
        
        System.out.print("Enter your favorite quote: ");
        String quote = reader.readLine();

        System.out.println("\n--- BufferedReader Input Received ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
        System.out.println("Quote: " + quote);

        // reader.close(); // Similar to Scanner, we avoid closing System.in here.
    }
}