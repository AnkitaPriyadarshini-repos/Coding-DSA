public class TilingProblem {
    public static int tilingProblem(int n) { // 2 x n floor
        // Base case
        if (n == 0 || n == 1) {
            return 1;
        }

        // Vertical choice
        int fnm1 = tilingProblem(n - 1);

        // Horizontal choice
        int fnm2 = tilingProblem(n - 2);

        int totways = fnm1 + fnm2;
        return totways;
    }

    public static void main(String args[]) {
        System.out.println(tilingProblem(3));
        System.out.println(tilingProblem(4));
    }
}

