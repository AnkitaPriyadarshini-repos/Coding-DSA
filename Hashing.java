import java.util.*;
public class Hashing {
    public static void main(String args[]) {
        // Create
        HashMap<String, Integer> hm = new HashMap<>();

        // Insert  (O(1))
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);

        System.out.println(hm);

        // Get  (O(1))
        int population = hm.get("India");
        System.out.println(population);      // 100

        System.out.println(hm.get("Indonesia")); // null

        // ContainsKey  (O(1))
        System.out.println(hm.containsKey("India"));     // true
        System.out.println(hm.containsKey("Indonesia")); // false

        // Size  (O(1))
        System.out.println(hm.size());       // 3

        // Remove  (O(1))
        System.out.println(hm.remove("Indonesia")); // null
        System.out.println(hm);                     // {China=150, US=50, India=100}

        System.out.println(hm.remove("China"));     // 150
        System.out.println(hm);                     // {US=50, India=100}

        // Is Empty  (O(1))
        hm.clear();
        System.out.println(hm.isEmpty());   // true
    }
}

