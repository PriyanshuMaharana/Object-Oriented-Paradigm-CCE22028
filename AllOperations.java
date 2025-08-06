/**
 * This class demonstrates all major types of operators in Java.
 */
public class AllOperations {

    public static void main(String[] args) {
        // --- 1. Arithmetic Operators ---
        System.out.println("--- 1. Arithmetic Operators ---");
        int a = 20, b = 8;
        System.out.println("a + b = " + (a + b)); // Addition: 28
        System.out.println("a - b = " + (a - b)); // Subtraction: 12
        System.out.println("a * b = " + (a * b)); // Multiplication: 160
        System.out.println("a / b = " + (a / b)); // Division (integer division): 2
        System.out.println("a % b = " + (a % b)); // Modulus (remainder): 4

        // --- 2. Unary Operators ---
        System.out.println("\n--- 2. Unary Operators ---");
        int c = 10;
        System.out.println("Post-increment (c++): " + (c++)); // Prints 10, then c becomes 11
        System.out.println("Pre-increment (++c): " + (++c)); // c becomes 12, then prints 12
        System.out.println("Post-decrement (c--): " + (c--)); // Prints 12, then c becomes 11
        System.out.println("Pre-decrement (--c): " + (--c)); // c becomes 10, then prints 10
        boolean flag = true;
        System.out.println("Logical NOT (!flag): " + !flag); // false

        // --- 3. Assignment Operators ---
        System.out.println("\n--- 3. Assignment Operators ---");
        int d = 15;
        d += 5; // d = d + 5
        System.out.println("d += 5: " + d); // 20
        d -= 10; // d = d - 10
        System.out.println("d -= 10: " + d); // 10
        d *= 2; // d = d * 2
        System.out.println("d *= 2: " + d); // 20
        d /= 4; // d = d / 4
        System.out.println("d /= 4: " + d); // 5

        // --- 4. Relational Operators ---
        System.out.println("\n--- 4. Relational Operators ---");
        int e = 10, f = 20;
        System.out.println("e == f: " + (e == f)); // false
        System.out.println("e != f: " + (e != f)); // true
        System.out.println("e > f: " + (e > f)); // false
        System.out.println("e < f: " + (e < f)); // true
        System.out.println("e >= 10: " + (e >= 10)); // true

        // --- 5. Logical Operators ---
        System.out.println("\n--- 5. Logical Operators ---");
        boolean x = true, y = false;
        System.out.println("x && y (AND): " + (x && y)); // false
        System.out.println("x || y (OR): " + (x || y)); // true

        // --- 6. Bitwise Operators ---
        System.out.println("\n--- 6. Bitwise Operators ---");
        int g = 6; // Binary: 0110
        int h = 3; // Binary: 0011
        System.out.println("g & h (AND): " + (g & h));   // 0010 -> 2
        System.out.println("g | h (OR): " + (g | h));    // 0111 -> 7
        System.out.println("g ^ h (XOR): " + (g ^ h));   // 0101 -> 5
        System.out.println("~g (Complement): " + (~g));  // Inverts all bits
        System.out.println("g << 2 (Left Shift): " + (g << 2)); // 011000 -> 24
        System.out.println("g >> 1 (Right Shift): " + (g >> 1)); // 0011 -> 3
        
        int negativeNum = -8; // 1111...1000
        System.out.println("negativeNum >>> 1 (Unsigned Right Shift): " + (negativeNum >>> 1)); // Fills with 0

        // --- 7. Ternary Operator ---
        System.out.println("\n--- 7. Ternary Operator ---");
        int result = (e < f) ? e : f; // If e < f, result is e, else result is f.
        System.out.println("The smaller number is: " + result);

        // --- 8. instanceof Operator ---
        System.out.println("\n--- 8. instanceof Operator ---");
        String text = "Hello";
        if (text instanceof String) {
            System.out.println("The 'text' variable is an instance of the String class.");
        }
    }
}