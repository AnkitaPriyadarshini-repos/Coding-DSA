import java.util.PriorityQueue;

public class NearByCars {

    // Custom Point class used in the priority queue
    static class Point implements Comparable<Point> {
        int x;
        int y;
        int distSq;
        int idx;

        Point(int x, int y, int distSq, int idx) {
            this.x = x;
            this.y = y;
            this.distSq = distSq;
            this.idx = idx;
        }

        @Override
        public int compareTo(Point other) {
            // Min-heap by distance: smaller distance comes first
            return this.distSq - other.distSq;
        }
    }

    public static void main(String[] args) {
        int[][] pts = { {3, 3}, {5, -1}, {-2, 4} };
        int k = 2;

        PriorityQueue<Point> pq = new PriorityQueue<>();

        // Push all points along with their squared distance
        for (int i = 0; i < pts.length; i++) {
            int x = pts[i][0];
            int y = pts[i][1];
            int distSq = x * x + y * y;
            pq.add(new Point(x, y, distSq, i));
        }

        // Print indices (or coordinates) of nearest k points
        for (int i = 0; i < k && !pq.isEmpty(); i++) {
            Point p = pq.remove();
            System.out.println("C" + p.idx + " -> (" + p.x + ", " + p.y + ")");
        }
    }
}