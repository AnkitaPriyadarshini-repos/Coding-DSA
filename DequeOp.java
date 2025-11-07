import java.util.Deque;
import java.util.LinkedList;
public class DequeOp {
        public static void main(String[] args) {
            Deque<Integer> deque = new LinkedList<>();
            deque.addFirst(1);
            deque.addFirst(2);
            deque.addFirst(3);
            deque.addFirst(4);
            System.out.println(deque);    // Output: [4, 3, 2, 1]
            deque.removeLast();
            System.out.println(deque);    // Output: [4, 3, 2]
            System.out.println("first el = " + deque.getFirst());
            System.out.println("last el = " + deque.getLast());
        }
    }
