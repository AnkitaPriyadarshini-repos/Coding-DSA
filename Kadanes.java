import java.util.*;
public class Kadanes {
    public static void kadanes(int numbers[]) {
        int ms = Integer.MIN_VALUE;
        int cs = 0;
        for(int i = 0; i < numbers.length; i++){
            cs = cs + numbers[i];
            if(cs < 0){
                cs = 0;
            }
            ms = Math.max(cs,ms);
        }
        // Special case -> when all numbers are negative
        boolean allNegative = true;
        int maxElement = numbers[0];
        for(int i = 0; i < numbers.length; i++) {
            if(numbers[i] > 0) {
                allNegative = false;
                break;
            }
            if(numbers[i] > maxElement) {
                maxElement = numbers[i];
            }
        }
        if(allNegative){
            ms = maxElement;
        }
        System.out.println("Our max subarray sum is : " + ms);
    }
    public static void main(String[] args) {
        //int numbers[] = {-1,-2,-4,-3};
        int numbers[] = {-2,-3,4,-1,-2,1,5,-3};
        kadanes(numbers);
    }
}
