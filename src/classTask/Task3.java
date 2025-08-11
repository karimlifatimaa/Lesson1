package classTask;

public class Task3 {
    public static void main(String[] args) {

        //Task3
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int rows = 2;
        for(int i= 0; i<matrix[rows].length; i++){
            System.out.print(matrix[rows][i]+" ");
        }
        System.out.println();

        int column=1;
        for(int i=0; i<matrix.length; i++){
            System.out.println(matrix[i][column]);}
    }
}
