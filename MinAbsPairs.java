import java.util.Arrays;
public class MinAbsPairs {
    public static void main(String args[]) {
        int A[] = {1, 2, 3};
        int B[] = {2, 1, 2};

        Arrays.sort(A);
        Arrays.sort(B);

        int minDiff = 0;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < A.length; i++) {
            minDiff = Math.abs(A[i] - B[i]);
            if (minDiff < min) {
                min = minDiff;
            }
        }
        System.out.println("min absolute diff of pairs = " + min);
    }
}

