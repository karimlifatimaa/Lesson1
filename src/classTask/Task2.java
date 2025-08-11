package classTask;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        //Task2
        Scanner sc = new Scanner(System.in);
        int cols=3;
        int rows=3;
        int[][] matrix = new int[rows][cols];
        System.out.println("Elementleri daxil edin");
        for(int i = 0 ; i<matrix.length ;i++){
            for(int j = 0 ; j< matrix[i].length;j++){
                System.out.println("Element " +"["+ (i)+"]"+"["+(j)+"]");
                matrix[i][j]=sc.nextInt();
            }
        }

        int sumAllElemets=0;
        for(int i = 0 ; i<matrix.length ;i++){
            for(int j = 0 ; j< matrix[i].length;j++){
                System.out.print(matrix[i][j]+" ");
                sumAllElemets+=matrix[i][j];
            }
            System.out.println();
        }
        System.out.println("Sum: "+sumAllElemets);
    }
}
