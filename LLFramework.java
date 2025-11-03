import java.util.LinkedList;
public class LLFramework {
    public static void main(String[] args) {
        // create
        LinkedList<Integer> ll = new LinkedList<>();
        
        // add
        ll.addLast(1);
        ll.addLast(2);
        ll.addFirst(0); // After this: [0, 1, 2]
        
        System.out.println(ll); // Output: [0, 1, 2]
        
        // remove
        ll.removeLast();  // Removes 2 -> [0, 1]
        ll.removeFirst(); // Removes 0 -> [1]
        
        System.out.println(ll); // Output: [1]
    }
}

