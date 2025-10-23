import java.util.Collections;
import java.util.Arrays;
public class InbuiltSortFour {

    public static void printArr(Integer arr[]){
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Integer arr[] = {5,4,1,3,2}; // now it is a object of Integer class
        Arrays.sort(arr, 0,3,Collections.reverseOrder());
        printArr(arr);
    }
}



