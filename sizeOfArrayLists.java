import java.util.ArrayList;
public class sizeOfArrayLists {
    public static void main(String args[]) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println(list.size());

        // print the arraylist
        for (int i = 0; i < list.size(); i++) { // This method is used to get the object size
            System.out.print(list.get(i) + " "); // This method is used to get th ith value from our arraylist i.e to get values
        }
        System.out.println();
    }
}

