public class BinaryStringsProblem {
    public static void printBinStrings(int n, int lastPlace, String str) {
        // Base Case
        if (n == 0) {
            System.out.println(str);
            return;
        }

        // if (lastPlace == 0) {
        //     // Sit on chair n
        //     printBinStrings(n - 1, 0, str + "0");
        //     printBinStrings(n - 1, 1, str + "1");
        // } else {
        //     printBinStrings(n - 1, 0, str + "0");
        // }

        printBinStrings(n-1, 0, str + "0");
        if(lastPlace == 0) {
            printBinStrings(n-1, 1, str + "1");
        }
    }

    public static void main(String[] args) {
        printBinStrings(3, 0, ""); 
    }
}

