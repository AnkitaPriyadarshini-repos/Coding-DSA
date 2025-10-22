public class hollowRect {
    public static void hollow_rectangle(int totRows, int totCols) {
        // Outer Loop
        for(int i = 1; i <= totRows; i++){
            for(int j = 1; j <= totCols; j++){
                // boundary cells (i,j)
                if(i == 1 || i == totRows || j == 1 || j == totCols){
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
        public static void main(String args[]){
            hollow_rectangle(4, 5);
        
    }
}
