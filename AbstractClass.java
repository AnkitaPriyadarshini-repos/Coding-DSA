public class AbstractClass {
    public static void main(String args[]) {
        Mustang myHorse = new Mustang(); // Animal -> Horse -> Mustang
        myHorse.eat();
        myHorse.walk();
        myHorse.changeColor();
        System.out.println(myHorse.color);
    }
}

abstract class Animal {
    String color;

    Animal() {
        System.out.println("animal constructor called");
        color = "brown";
    }

    void eat() {
        System.out.println("animal eats");
    }

    abstract void walk();
}

class Horse extends Animal {
    Horse() {
        System.out.println("Horse constructor called");
    }

    void changeColor() {
        color = "dark brown";
    }

    void walk() {
        System.out.println("walks on 4 legs");
    }
}

class Mustang extends Horse {
    Mustang() {
        System.out.println("Mustang constructor called");
    }
}

class Chicken extends Animal {
    Chicken() {
        System.out.println("Chicken constructor called");
    }

    void changeColor() {
        color = "yellow";
    }

    void walk() {
        System.out.println("walks on 2 legs");
    }
}

