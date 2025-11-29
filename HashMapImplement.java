import java.util.ArrayList;
import java.util.LinkedList;

public class HashMapImplement {
    static class HashMap<K, V> {
        private static class Node<K, V> {
            K key;
            V value;

            Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        // n = number of key-value pairs
        private int n;
        private int N; //N =  buckets.length
        // buckets.length = number of buckets (N)
        private LinkedList<Node<K, V>>[] buckets;

        @SuppressWarnings("unchecked")
        public HashMap() {
            this.n = 4;
            this.buckets = new LinkedList[4];      // initial bucket count
            for (int i = 0; i < 4; i++) {
                buckets[i] = new LinkedList<>();
            }
        }

        private int hashFunction(K key) {
            int hc = key.hashCode();
            return Math.abs(hc) % buckets.length;
        }

        private int searchInLL(K key, int bi) {
            LinkedList<Node<K, V>> ll = buckets[bi];
            int di = 0;
            for (int i = 0; i < ll.size(); i++) {
                Node<K, V> node = ll.get(i);
                if (node.key.equals(key)) {
                    return di;
                }
                di++;
            }
            return -1;
        }

        public void put(K key, V value) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if (di != -1) {
                Node<K, V> node = buckets[bi].get(di);
                node.value = value;                 // update value
            } else {
                buckets[bi].add(new Node<>(key, value));
                n++;
            }

            double lambda = (double) n / buckets.length;
            if (lambda > 2.0) {
                rehash();
            }
        }

        @SuppressWarnings("unchecked")
        private void rehash() {
            LinkedList<Node<K, V>>[] oldBuck = buckets;
            buckets = new LinkedList[N * 2];
            N = 2*N;
            for (int i = 0; i < buckets.length; i++) {
                buckets[i] = new LinkedList<>();
            }
            //nodes -> add in bucket
            for (int i = 0; i < oldBuck.length; i++) {
             LinkedList<Node<K,V>> ll = oldBuck[i];
             while (!ll.isEmpty()) {
              Node<K,V> node = ll.remove();   // generic type
              put(node.key, node.value); 
                }
            }
        }

        public boolean containsKey(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);
            return di != -1;
        }

        public V remove(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if (di != -1) {
                Node<K, V> node = buckets[bi].remove(di);
                n--;
                return node.value;
            } else {
                return null;
            }
        }

        public V get(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if (di != -1) {
                Node<K, V> node = buckets[bi].get(di);
                return node.value;
            } else {
                return null;
            }
        }

        public ArrayList<K> keySet() {
            ArrayList<K> keys = new ArrayList<>();
            for (int i = 0; i < buckets.length; i++) {
                LinkedList<Node<K, V>> ll = buckets[i];
                for (Node<K, V> node : ll) {
                    keys.add(node.key);
                }
            }
            return keys;
        }

        public boolean isEmpty() {
            return n == 0;
        }
    }

    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();

        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Nepal", 5);

        ArrayList<String> keys = hm.keySet();
        for (String key : keys) {
            System.out.println(key);
        }

        System.out.println(hm.get("India"));
        System.out.println(hm.remove("India"));
        System.out.println(hm.get("India"));
    }
}