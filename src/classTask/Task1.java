package classTask;

import java.util.Arrays;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {

        //Task 1
        Scanner sc = new Scanner(System.in);
        System.out.println("Nece element olacaq?");
        int length = sc.nextInt();
        int[] nums = new int[length];

        System.out.println("Arrayi doldurun: ");
        for(int i=0; i <nums.length;i++){
            System.out.print("Element " + (i + 1) + ": ");
            nums[i]=sc.nextInt();

        }
        System.out.println();

        System.out.print("Massiv: ");
        for(int num:nums){
            System.out.print(num+" ");
        }

        System.out.println();
        int sum = 0;
        for(int num : nums){
            sum +=num;
        }
        System.out.println("Cem: "+ sum );

        System.out.println("Orta qiymet: " + (double)sum/nums.length);
        int min = Arrays.stream(nums).min().getAsInt();
        int max = Arrays.stream(nums).max().getAsInt();
        double asDouble = Arrays.stream(nums).average().getAsDouble();
        System.out.println("max: "+max);
        System.out.println("Min: "+ min);
        System.out.println("Average: "+asDouble);
    }
}
