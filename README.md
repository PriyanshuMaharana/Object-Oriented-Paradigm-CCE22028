# Java I/O Demonstrations

This project contains a single Java file, `IOTypes.java`, that demonstrates two fundamental methods for reading user input from the console.

## Concepts Demonstrated

1.  **Input with `Scanner` Class**:
    * Introduced in Java 5, `Scanner` is a versatile and easy-to-use class for parsing primitive types and strings.
    * It can read from any source implementing the `Readable` interface (like `System.in`).
    * It tokenizes the input, meaning it breaks it down into individual pieces based on a delimiter (whitespace by default).
    * **Pros**: Simple methods (`nextInt()`, `nextDouble()`, `nextLine()`).
    * **Cons**: Slightly slower than `BufferedReader` for large amounts of input.

2.  **Input with `BufferedReader` Class**:
    * This is the more traditional and faster method for reading character streams.
    * It reads text in large chunks (buffers) from a character-input stream, making it highly efficient.
    * It is often wrapped around an `InputStreamReader`, which bridges byte streams (`System.in`) to character streams.
    * **Pros**: High performance, ideal for reading large files or streams.
    * **Cons**: More verbose. It only reads strings (`readLine()`), so you must manually parse them into other data types (e.g., using `Integer.parseInt()`).

## How to Compile and Run

1.  **Compile the code:**
    ```sh
    javac IOTypes.java
    ```
2.  **Run the application:**
    ```sh
    java IOTypes
    ```
3.  Follow the on-screen prompts to provide input.

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# Java Operator Showcase

This project, `AllOperations.java`, provides a comprehensive demonstration of the various operators available in the Java programming language.

## Operator Categories Covered

1.  **Arithmetic Operators**: Used for mathematical calculations.
    * `+` (Addition), `-` (Subtraction), `*` (Multiplication), `/` (Division), `%` (Modulus/Remainder).

2.  **Unary Operators**: Act on a single operand.
    * `+` (Unary Plus), `-` (Unary Minus), `++` (Increment), `--` (Decrement), `!` (Logical NOT).

3.  **Assignment Operators**: Assign values to variables.
    * `=`, `+=`, `-=`, `*=`, `/=`, `%=`.

4.  **Relational Operators**: Compare two values, resulting in a boolean (`true`/`false`).
    * `==` (Equal to), `!=` (Not equal to), `>` (Greater than), `<` (Less than), `>=` (Greater than or equal to), `<=` (Less than or equal to).

5.  **Logical Operators**: Operate on boolean values.
    * `&&` (Logical AND), `||` (Logical OR).

6.  **Bitwise Operators**: Perform bit-level operations on integer types.
    * `&` (Bitwise AND), `|` (Bitwise OR), `^` (Bitwise XOR), `~` (Bitwise Complement), `<<` (Left Shift), `>>` (Signed Right Shift), `>>>` (Unsigned Right Shift).

7.  **Ternary Operator**: A shorthand for an `if-else` statement.
    * `variable = (condition) ? valueIfTrue : valueIfFalse;`

8.  **instanceof Operator**: Checks if an object is an instance of a particular class or interface.

## How to Compile and Run

1.  **Compile the code:**
    ```sh
    javac AllOperations.java
    ```
2.  **Run the application:**
    ```sh
    java AllOperations
    ```

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# Java Data Types Showcase

This file, `AllDataTypes.java`, demonstrates the usage and combination of all data types in Java.

## Data Types Covered

### 1. Primitive Data Types
These are the most basic data types and are not objects. They store the actual value.

* `byte`: 8-bit signed integer. Range: -128 to 127.
* `short`: 16-bit signed integer.
* `int`: 32-bit signed integer (most commonly used).
* `long`: 64-bit signed integer (used for very large numbers).
* `float`: 32-bit single-precision floating-point number.
* `double`: 64-bit double-precision floating-point number (more precise).
* `char`: 16-bit Unicode character.
* `boolean`: Represents `true` or `false`.

### 2. Reference Data Types
These refer to objects stored in memory.

* `String`: A sequence of characters. It is an immutable object.

## Concepts Demonstrated

* **Declaration and Initialization**: How to create variables of each type.
* **Type Casting**: The process of converting one data type to another.
    * **Widening (Implicit) Casting**: Automatic conversion from a smaller type to a larger type (e.g., `int` to `long`). No data loss.
    * **Narrowing (Explicit) Casting**: Manual conversion from a larger type to a smaller type (e.g., `double` to `int`). Requires parentheses and may result in data loss.

## How to Compile and Run

1.  **Compile the code:**
    ```sh
    javac AllDataTypes.java
    ```
2.  **Run the application:**
    ```sh
    java AllDataTypes
    ```
-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# Java Modifiers Showcase

This project demonstrates several key Java modifiers using a hierarchy of classes related to animals. It shows how `public`, `protected`, `private`, `static`, and `abstract` work together.

## Files
* `ModifiersDemo.java`: The main class with the `main` method to run the demonstration.
* `Animal.java`: An `abstract` base class.
* `Dog.java`: A concrete class that `extends` `Animal`.

## Modifiers Explained

* **`public`**: The member (class, method, or variable) is accessible from any other class in any package.
    * Example: `public void makeSound()` in `Animal`.

* **`protected`**: The member is accessible within its own package and by subclasses in other packages.
    * Example: `protected String name` in `Animal`. `Dog` can access it directly.

* **`private`**: The member is only accessible within its own class. This is the strictest level of access control.
    * Example: `private int age` in `Dog`. It can only be accessed via public getter/setter methods like `getAge()`.

* **`static`**: The member belongs to the class itself, rather than to an instance (object) of the class.
    * `static` variable: Shared among all instances of the class. Example: `public static final int LEGS = 4;` in `Dog`.
    * `static` method: Can be called without creating an object of the class. Example: `Dog.getFamily()`.

* **`abstract`**:
    * `abstract` class: A class that cannot be instantiated. It is designed to be subclassed. It can have both abstract and concrete methods. Example: `public abstract class Animal`.
    * `abstract` method: A method declared without an implementation (no body). The subclass is forced to provide an implementation. Example: `public abstract void eat();`.

## How to Compile and Run

1.  **Compile all Java files:**
    ```sh
    javac Animal.java Dog.java ModifiersDemo.java
    ```
2.  **Run the main application:**
    ```sh
    java ModifiersDemo
    ```
-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# Java Control Flow Statements

This project, `ControlStatements.java`, provides a comprehensive demonstration of the control flow statements in Java. These statements allow you to control the execution path of your program.

## Statements Covered

### 1. Decision-Making Statements
These statements decide which block of code to execute based on a condition.
* **`if`**: Executes a block of code if a condition is true.
* **`if-else`**: Executes the `if` block if the condition is true, otherwise executes the `else` block.
* **`if-else-if` Ladder**: A chain of `if-else` statements to test multiple conditions.
* **`switch`**: Selects one of many code blocks to be executed.
    * **Traditional `switch`**: Uses `case` labels with `break` statements.
    * **Enhanced `switch` (Java 14+)**: Uses arrow `->` syntax for more concise code.

### 2. Looping Statements
These statements execute a block of code repeatedly.
* **`for` loop**: Repeats a block of code a specific number of times.
* **`while` loop**: Repeats a block of code as long as a condition is true.
* **`do-while` loop**: Similar to a `while` loop, but the code block is executed at least once before the condition is checked.
* **Enhanced `for` (for-each) loop**: Iterates through the elements of an array or collection.

### 3. Branching (Jump) Statements
These statements transfer control to another part of the program.
* **`break`**: Terminates the loop or `switch` statement.
* **`continue`**: Skips the current iteration of a loop and proceeds to the next one.
* **`return`**: Exits from the current method and optionally returns a value.

## How to Compile and Run

1.  **Compile the code:**
    ```sh
    javac ControlStatements.java
    ```
2.  **Run the application:**
    ```sh
    java ControlStatements
    ```
