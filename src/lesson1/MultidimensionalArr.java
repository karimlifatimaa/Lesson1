package lesson1;

public class MultidimensionalArr {
    public static void main(String[] args) {
        //2olculu array capa verilmesi
        int[][] matrix = {
                {1, 2, 3},  // array 1
                {4, 5, 6},  // array 2
                {7, 8, 9}   // array 3
        };

        System.out.println("For loop ile cap etme");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length ; j++ ){
                System.out.print(matrix[i][j]+ " ");
            }
            System.out.println();
        }
        System.out.println("Foreach ile cap etme");
        for(int[] nums : matrix){
            for(int num : nums){
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
}
