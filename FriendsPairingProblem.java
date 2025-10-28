public class FriendsPairingProblem {
    public static int friendsPairing(int n) {
        if (n == 1 || n == 2) {
            return n;
        }

        // // choice
        // // single
        // int frm1 = friendsPairing(n - 1);

        // // pair
        // int frm2 = friendsPairing(n - 2);
        // int pairways = (n - 1) * frm2;

        // // total ways
        // int totways = frm1 + pairways;
        // return totways;
        return friendsPairing(n-1) + (n-1) * friendsPairing(n-2);
    }

    public static void main(String[] args) {
        System.out.println(friendsPairing(3));
    }
}

