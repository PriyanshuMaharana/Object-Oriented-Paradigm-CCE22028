/**
 * This is an ABSTRACT class representing a generic Animal.
 * It cannot be instantiated directly (you can't do `new Animal()`).
 * It serves as a blueprint for other concrete classes like Dog.
 */
public abstract class Animal {

    // PROTECTED: Accessible by this class, and any subclass (like Dog).
    protected String name;

    /**
     * A PUBLIC constructor. Subclasses will call this.
     * @param name The name of the animal.
     */
    public Animal(String name) {
        this.name = name;
    }

    /**
     * An ABSTRACT method. It has no implementation here.
     * Any concrete class that extends Animal MUST implement this method.
     */
    public abstract void eat();

    /**
     * A PUBLIC concrete method. It has an implementation and is inherited
     * by all subclasses.
     */
    public void sleep() {
        System.out.println(name + " is sleeping. Zzzz...");
    }
}

/**
 * This is a concrete class that extends the abstract Animal class.
 * It provides implementations for the abstract methods.
 */
public class Dog extends Animal {

    // PRIVATE: This variable is only accessible within the Dog class.
    // To access it from outside, we need public "getter" and "setter" methods.
    private int age;

    // PUBLIC STATIC FINAL: A constant that belongs to the CLASS, not an instance.
    // It is public, so anyone can access it.
    // It is static, so you access it via the class name: Dog.SPECIES.
    // It is final, so its value cannot be changed.
    public static final String SPECIES = "Canis lupus familiaris";

    /**
     * PUBLIC constructor for the Dog class.
     * It calls the constructor of the superclass (Animal) using `super()`.
     */
    public Dog(String name, int age) {
        super(name); // Calls the Animal(String name) constructor.
        this.age = age;
    }

    // This is the REQUIRED implementation of the abstract method from Animal.
    @Override
    public void eat() {
        // We can access the 'name' variable because it is 'protected' in the parent class.
        System.out.println(name + " is eating dog food.");
    }

    // A public method specific to the Dog class.
    public void bark() {
        System.out.println(name + " says: Woof! Woof!");
    }

    // A PUBLIC "getter" method to allow other classes to read the private 'age' variable.
    public int getAge() {
        return this.age;
    }

    /**
     * A PUBLIC STATIC method. It belongs to the class itself.
     * It cannot use instance variables like 'name' or 'age' because it's not
     * tied to a specific dog object.
     */
    public static void printSpecies() {
        System.out.println("The scientific name for a dog is: " + SPECIES);
    }
}

/**
 * This class serves as the entry point to demonstrate the modifiers.
 */
public class ModifiersDemo {

    public static void main(String[] args) {
        System.out.println("--- Demonstrating static members ---");
        // We can call a STATIC method without creating an instance of the class.
        Dog.printSpecies();
        // We can access a PUBLIC STATIC variable directly from the class.
        System.out.println("A dog is of the species: " + Dog.SPECIES);

        System.out.println("\n--- Demonstrating abstract and concrete classes ---");
        // Animal myAnimal = new Animal("Generic"); // COMPILE ERROR! Cannot instantiate an abstract class.

        // We create an instance of the CONCRETE class 'Dog'.
        Dog myDog = new Dog("Buddy", 5);

        // Calling methods inherited from the Animal class
        myDog.sleep(); // This is the concrete method from Animal.
        myDog.eat();   // This is the dog's implementation of the abstract method.

        // Calling a method specific to the Dog class
        myDog.bark();

        System.out.println("\n--- Demonstrating access modifiers (public, private) ---");
        // We can't access 'age' directly because it is PRIVATE to Dog.
        // System.out.println(myDog.age); // COMPILE ERROR!

        // We must use the PUBLIC getter method to access the private data.
        System.out.println(myDog.name + " is " + myDog.getAge() + " years old.");
        // We can access 'name' directly here because it is protected and we are in the same package,
        // but best practice is often to use getters for parent class fields too.
    }
}