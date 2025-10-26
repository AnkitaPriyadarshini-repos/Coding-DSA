public class clearLastIBits {
    public static int clearIBitsC(int n, int i) {
        int bitMask = (~0) << i;
        return n & bitMask;
    }

    public static void main(String[] args) {
        System.out.println(clearIBitsC(15, 2));
    }
}

