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
