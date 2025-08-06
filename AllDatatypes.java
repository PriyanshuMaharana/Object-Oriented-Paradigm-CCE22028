/**
 * This class demonstrates all primitive data types in Java, a reference type (String),
 * and how they can be combined through type casting.
 */
public class AllDataTypes {

    public static void main(String[] args) {

        // --- 1. Primitive Data Types Declaration and Initialization ---
        System.out.println("--- 1. Primitive Data Types ---");
        
        // Integer types
        byte myByte = 100;                 // 8-bit
        short myShort = 30000;             // 16-bit
        int myInt = 2000000000;            // 32-bit
        long myLong = 9000000000000000000L; // 64-bit, note the 'L' suffix

        // Floating-point types
        float myFloat = 3.14f;             // 32-bit, note the 'f' suffix
        double myDouble = 99.999999;       // 64-bit

        // Other types
        boolean myBoolean = true;          // true or false
        char myChar = 'A';                 // 16-bit Unicode character

        System.out.println("byte: " + myByte);
        System.out.println("short: " + myShort);
        System.out.println("int: " + myInt);
        System.out.println("long: " + myLong);
        System.out.println("float: " + myFloat);
        System.out.println("double: " + myDouble);
        System.out.println("boolean: " + myBoolean);
        System.out.println("char: " + myChar);
        
        // --- 2. Reference Data Type (String) ---
        System.out.println("\n--- 2. Reference Data Type (String) ---");
        String myString = "Hello, Java!";
        System.out.println("String: " + myString);

        // --- 3. Data Type Combinations & Casting ---
        System.out.println("\n--- 3. Data Type Combinations & Casting ---");

        // Widening Casting (Implicit/Automatic)
        // Smaller type is converted to a larger type
        System.out.println("\n-- Widening Casting (Implicit) --");
        int smallInt = 100;
        long bigLong = smallInt;      // int to long
        double bigDouble = bigLong;   // long to double

        System.out.println("Original int: " + smallInt);
        System.out.println("Implicitly cast to long: " + bigLong);
        System.out.println("Implicitly cast to double: " + bigDouble);

        // Narrowing Casting (Explicit/Manual)
        // Larger type is converted to a smaller type
        System.out.println("\n-- Narrowing Casting (Explicit) --");
        double hugeDouble = 99.987;
        // int smallIntAgain = hugeDouble; // This would cause a compile error without a cast
        int smallIntAgain = (int) hugeDouble; // double to int
        byte tinyByte = (byte) smallIntAgain; // int to byte

        System.out.println("Original double: " + hugeDouble);
        System.out.println("Explicitly cast to int (fractional part lost): " + smallIntAgain);
        System.out.println("Explicitly cast to byte: " + tinyByte);

        // Combination in expressions
        double result = (myFloat * myInt) + (myDouble / myByte);
        System.out.println("\nResult of mixed-type expression: " + result);
    }
}