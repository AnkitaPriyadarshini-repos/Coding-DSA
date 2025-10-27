// Interface 1: Herbivore
interface Herbivore {
    void eatPlants();
}

// Interface 2: Carnivore
interface Carnivore {
    void eatMeat();
}

// Bear implements both Herbivore and Carnivore = Multiple Inheritance
class Bear implements Herbivore, Carnivore {
    public void eatPlants() {
        System.out.println("Bear eats plants");
    }

    public void eatMeat() {
        System.out.println("Bear eats meat");
    }
}

public class Multipleinheritance {
    public static void main(String[] args) {
        Bear b = new Bear();
        b.eatPlants();
        b.eatMeat();
    }
}

