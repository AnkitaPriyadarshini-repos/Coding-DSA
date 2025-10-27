public class Hybridinheritance {
    public static void main(String[] args) {
        Shark shark = new Shark();
        shark.eat();
        shark.breathe();
        shark.swim();

        Dog dog = new Dog();
        dog.eat();
        dog.breathe();
        dog.walk();

        Human human = new Human();
        human.eat();
        human.breathe();
        human.walk();
        human.talk();

        Peacock peacock = new Peacock();
        peacock.eat();
        peacock.breathe();
        peacock.fly();
    }
}

// Base class
class Animal {
    void eat() {
        System.out.println("eats");
    }
    void breathe() {
        System.out.println("breathes");
    }
}

// Hierarchical Inheritance
class Fish extends Animal {
    void swim() {
        System.out.println("swims");
    }
}

class Bird extends Animal {
    void fly() {
        System.out.println("flies");
    }
}

class Mammal extends Animal {
    void walk() {
        System.out.println("walks");
    }
}

// Multilevel/based subclasses
class Tuna extends Fish {}
class Shark extends Fish {}

class Dog extends Mammal {}
class Cat extends Mammal {}

class Human extends Mammal {
    void talk() {
        System.out.println("talks");
    }
}

class Peacock extends Bird {}

