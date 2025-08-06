/**
 * This class demonstrates all major control flow statements in Java.
 */
public class ControlStatements {

    public static void main(String[] args) {
        demonstrateDecisionMaking(75);
        demonstrateSwitch("Tuesday");
        demonstrateLoops();
        demonstrateBranching();
    }

    /**
     * Demonstrates if, if-else, and if-else-if ladder.
     * @param score A sample score to determine the grade.
     */
    public static void demonstrateDecisionMaking(int score) {
        System.out.println("--- 1. Decision-Making Statements ---");
        
        // Simple if
        if (score > 50) {
            System.out.println("Score is greater than 50.");
        }

        // if-else
        if (score % 2 == 0) {
            System.out.println("Score is an even number.");
        } else {
            System.out.println("Score is an odd number.");
        }

        // if-else-if ladder
        char grade;
        if (score >= 90) {
            grade = 'A';
        } else if (score >= 80) {
            grade = 'B';
        } else if (score >= 70) {
            grade = 'C';
        } else if (score >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        System.out.println("Your grade for score " + score + " is: " + grade);
    }

    /**
     * Demonstrates traditional and enhanced switch statements.
     * @param day The day of the week.
     */
    public static void demonstrateSwitch(String day) {
        System.out.println("\n--- 2. Switch Statements ---");

        // Traditional switch with break
        System.out.print("Traditional Switch: ");
        switch (day) {
            case "Monday":
                System.out.println("Start of the work week.");
                break;
            case "Wednesday":
                System.out.println("Midweek!");
                break;
            case "Friday":
                System.out.println("End of the work week!");
                break;
            case "Saturday":
            case "Sunday":
                System.out.println("It's the weekend!");
                break;
            default:
                System.out.println("It's another day.");
                break;
        }

        // Enhanced switch (Java 14+) - more concise
        System.out.print("Enhanced Switch: ");
        String activity = switch (day) {
            case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" -> "Work";
            case "Saturday", "Sunday" -> "Rest";
            default -> "Invalid Day";
        };
        System.out.println("Today's activity is: " + activity);
    }

    /**
     * Demonstrates for, while, do-while, and for-each loops.
     */
    public static void demonstrateLoops() {
        System.out.println("\n--- 3. Looping Statements ---");

        // for loop
        System.out.print("For loop (0-4): ");
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // while loop
        System.out.print("While loop (5-1): ");
        int j = 5;
        while (j > 0) {
            System.out.print(j + " ");
            j--;
        }
        System.out.println();
        
        // do-while loop (executes at least once)
        System.out.print("Do-While loop (starts at 5): ");
        int k = 5;
        do {
            System.out.print(k + " ");
            k++;
        } while (k < 5); // Condition is false, but it runs once.
        System.out.println();

        // Enhanced for (for-each) loop
        System.out.print("For-each loop: ");
        int[] numbers = {10, 20, 30, 40, 50};
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();
    }

    /**
     * Demonstrates break, continue, and return statements.
     */
    public static void demonstrateBranching() {
        System.out.println("\n--- 4. Branching Statements ---");

        // Demonstrating break and continue
        System.out.println("Loop with break (stops at 5) and continue (skips 2):");
        for (int i = 0; i < 10; i++) {
            if (i == 2) {
                System.out.println("(Skipping 2 with continue)");
                continue; // Skip the rest of this iteration
            }
            if (i == 5) {
                System.out.println("(Stopping at 5 with break)");
                break; // Exit the loop entirely
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // Demonstrating return
        int sum = addNumbers(10, 20);
        System.out.println("The return statement in addNumbers(10, 20) gave: " + sum);
    }

    /**
     * A helper method to demonstrate the 'return' statement.
     * @return The sum of a and b.
     */
    public static int addNumbers(int a, int b) {
        // The 'return' statement exits the method and sends a value back.
        return a + b;
    }
}