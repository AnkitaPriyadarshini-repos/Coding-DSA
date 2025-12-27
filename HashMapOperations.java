import java.util.*;
public class HashMapOperations {
    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();

        // Adding elements
        set.add(1);
        set.add(2);
        set.add(4);
        set.add(2);   // duplicate
        set.add(1);   // duplicate

        // Print set
        System.out.println(set);

        // Check if set contains 2
        if (set.contains(2)) {
            System.out.println("set contains 2");
        }

        // Check if set contains 3
        if (set.contains(3)) {
            System.out.println("set contains 3");
        }

        // Remove element
        set.remove(2);
        System.out.println(set);

        // Clear the set
        set.clear();

        // Size of set
        System.out.println(set.size());

        // Check if empty
        System.out.println(set.isEmpty());
    }
}

