// Superclass or Parent class
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Subclass or Child class
class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}

// Main class to demonstrate Single Inheritance
public class SingleInheritanceDemo {
    public static void main(String[] args) {
        System.out.println("--- Single Inheritance Demo ---");
        Dog myDog = new Dog();
        myDog.eat();  // Method from Animal class
        myDog.bark(); // Method from Dog class
    }
}