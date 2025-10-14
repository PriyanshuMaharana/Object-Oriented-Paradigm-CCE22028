# Java Fundamentals for OOP: A Showcase

This repository contains a collection of Java programs created for my Object-Oriented Programming (OOP) course. Each program demonstrates a fundamental concept of the Java language, from basic data types and operators to core OOP principles like Inheritance and Polymorphism.

## Projects Included

1.  [**Data Types (`AllDataTypes.java`)**](#1-java-data-types-showcase-alldatatypesjava) - A demonstration of all primitive and reference data types in Java.
2.  [**Operators (`AllOperations.java`)**](#2-java-operator-showcase-alloperationsjava) - A showcase of arithmetic, unary, relational, logical, and other operators.
3.  [**Control Flow (`ControlStatements.java`)**](#3-java-control-flow-statements-controlstatementsjava) - An exploration of decision-making, looping, and branching statements.
4.  [**I/O (`IOTypes.java`)**](#4-java-io-demonstrations-iotypesjava) - A comparison of reading console input using the `Scanner` and `BufferedReader` classes.
5.  [**Modifiers (`ModifiersDemo.java`)**](#5-java-modifiers-showcase-modifiersdemojava) - A practical example of `public`, `protected`, `private`, `static`, and `abstract` modifiers.
6.  [**Inheritance and Polymorphism (`InheritanceAndPolymorphism.java`)**](#6-inheritance-and-polymorphism-inheritanceandpolymorphismjava) - A demonstration of Inheritance types and Polymorphism (Method Overloading and Overriding).

---

## How to Compile and Run Any Program

All programs are self-contained and can be compiled and run from the command line.

1.  **Navigate to the source directory.**
2.  **Compile the Java file:**
    ```sh
    javac FileName.java
    ```
    *(Replace `FileName.java` with the specific file you want to compile, e.g., `AllDataTypes.java`)*
3.  **Run the application:**
    ```sh
    java FileName
    ```
    *(Replace `FileName` with the class name, e.g., `AllDataTypes`)*

---

## 1. Java Data Types Showcase (`AllDataTypes.java`)

*(...Content from your previous "Java Data Types Showcase" here...)*

---

## 2. Java Operator Showcase (`AllOperations.java`)

*(...Content from your previous "Java Operator Showcase" here...)*

---

## 3. Java Control Flow Statements (`ControlStatements.java`)

*(...Content from your previous "Java Control Flow Statements" here...)*

---

## 4. Java I/O Demonstrations (`IOTypes.java`)

*(...Content from your previous "Java I/O Demonstrations" here...)*

---

## 5. Java Modifiers Showcase (`ModifiersDemo.java`)

*(...Content from your previous "Java Modifiers Showcase" here...)*

---

## 6. Inheritance and Polymorphism (`InheritanceAndPolymorphism.java`)

This single file demonstrates several core Object-Oriented Programming principles, including various types of inheritance and polymorphism.

### Concepts Demonstrated

#### Inheritance
Inheritance is a mechanism where a new class (subclass) derives properties and behaviors (fields and methods) from an existing class (superclass).

* **Single Inheritance**: A class inherits from only one superclass.
    * *Example*: `class Dog extends Animal`

* **Multilevel Inheritance**: A class inherits from a subclass, creating a chain of inheritance.
    * *Example*: `class Puppy extends Dog`, where `Dog` already extends `Animal`. (`Animal` -> `Dog` -> `Puppy`)

* **Hierarchical Inheritance**: Multiple subclasses inherit from a single superclass.
    * *Example*: Both `class Dog extends Animal` and `class Cat extends Animal`.



#### Polymorphism
Polymorphism ("many forms") allows us to perform a single action in different ways. It is categorized into compile-time and runtime polymorphism.

* **Method Overloading (Compile-time Polymorphism)**: Occurs when a class has multiple methods with the same name but different parameters (e.g., different number of arguments or different types of arguments). The correct method is chosen at compile time.
    * *Example*: The `Calculator` class has three `add` methods.

* **Method Overriding (Runtime Polymorphism)**: Occurs when a subclass provides a specific implementation for a method that is already defined in its superclass. The method to be executed is decided at runtime based on the object type.
    * *Example*: The `Dog` class provides its own `makeSound()` method, overriding the one in the `Animal` class.

* **Constructor Overloading**: A form of overloading applied to constructors. A class can have multiple constructors, each with a different parameter list. This provides different ways to initialize an object.
    * *Example*: The `Box` class has three different constructors to create a box object.
