// Superclass
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Subclass 1
class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}

// Subclass 2
class Cat extends Animal {
    void meow() {
        System.out.println("The cat meows.");
    }
}

// Main class to demonstrate Hierarchical Inheritance
public class HierarchicalInheritanceDemo {
    public static void main(String[] args) {
        System.out.println("--- Hierarchical Inheritance Demo ---");

        System.out.println("\nCreating a Cat object:");
        Cat myCat = new Cat();
        myCat.eat();
        myCat.meow();

        System.out.println("\nCreating a Dog object:");
        Dog myDog = new Dog();
        myDog.eat();
        myDog.bark();
    }
}