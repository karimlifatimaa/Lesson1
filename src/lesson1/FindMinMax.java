package lesson1;

import java.util.Arrays;

public class FindMinMax {
    public static void main(String[] args) {
        //hard code
        int[] nums = {-3,7676,234,24,23,3};
        int min = nums[0];
        int max = nums[0];
        for(int num : nums){
            if(num>max){
                max= num;
            }
            if(num<min){
                min= num;
            }
        }
        System.out.println("Min: "+ min);
        System.out.println("Max: "+max);

        // Easy solution
        // Analyzing rainfall data
        double[] rainfall = {10.2, 5.8, 7.4, 12.5};
        double maxRainfall = Arrays.stream(rainfall).max().getAsDouble();
        double minRainfall = Arrays.stream(rainfall).min().getAsDouble();
        System.out.println("Max :"+ maxRainfall);
        System.out.println("Min :"+ minRainfall);
    }
}
