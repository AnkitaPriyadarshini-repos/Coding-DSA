public class Hierarchicalinteritance {
    public static void main(String[] args) {
        Mammal dog = new Mammal();
        dog.eat();
        dog.breathe();
        dog.walk();

        Fish shark = new Fish();
        shark.eat();
        shark.breathe();
        shark.swim();

        Bird sparrow = new Bird();
        sparrow.eat();
        sparrow.breathe();
        sparrow.fly();
    }
}

// Base class
class Animal {
    String color;

    void eat() {
        System.out.println("eats");
    }

    void breathe() {
        System.out.println("breathes");
    }
}

class Mammal extends Animal {
    void walk() {
        System.out.println("walks");
    }
}

class Fish extends Animal {
    void swim() {
        System.out.println("swim");
    }
}

class Bird extends Animal {
    void fly() {
        System.out.println("fly");
    }
}

