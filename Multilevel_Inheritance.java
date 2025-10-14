// Base superclass
class Animal {
    void eat() {
        System.out.println("Eating...");
    }
}

// Intermediate subclass
class Dog extends Animal {
    void bark() {
        System.out.println("Barking...");
    }
}

// Derived class
class Puppy extends Dog {
    void weep() {
        System.out.println("Weeping...");
    }
}

// Main class to demonstrate Multilevel Inheritance
public class MultilevelInheritanceDemo {
    public static void main(String[] args) {
        System.out.println("--- Multilevel Inheritance Demo ---");
        Puppy myPuppy = new Puppy();
        myPuppy.eat();   // Inherited from Animal
        myPuppy.bark();  // Inherited from Dog
        myPuppy.weep();  // Own method
    }
}