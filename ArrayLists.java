import java.util.ArrayList;
public class ArrayLists {
    public static void main(String args[]) {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>();
        ArrayList<Boolean> list3 = new ArrayList<>();

        // Add operation
        list.add(1); // O(1) : Constant T.C
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(list);

        list.add(1, 9); // 2nd way of adding elements
        System.out.println(list);

        // Get operation
        int element = list.get(2); // O(1)
        System.out.println(element);

        // Remove operation
        list.remove(2); // O(n) : Linear T.C
        System.out.println(list);

        // Set operation
        list.set(2, 10); // O(n)
        System.out.println(list);

        // Contains operation
        System.out.println(list.contains(1)); // O(n)
        System.out.println(list.contains(11));
    }
}

