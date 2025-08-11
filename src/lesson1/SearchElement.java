package lesson1;

import java.util.Scanner;

public class SearchElement {
    public static void main(String[] args) {

        //Ededin tapilmasi

        int numbers[] = {1,2,3,4,5,6,7,8,9,11};
        Scanner sc = new Scanner(System.in);
        System.out.println("Axtarmaq istediyiniz ededi daxil edin:");
        if(sc.hasNextInt()){
            int number = sc.nextInt();

            boolean check = false;
            for(int num : numbers){
                if(num == number){
                    check = true;
                    break;
                }
            }
            //Ternary operator alternativ olaraq if else yaza bilersiz
            System.out.println( check ? "tapildi" : "tapilmadi");
            //meselen
//            if(check){
//                System.out.println("Tapildi");
//            }else{
//                System.out.println("Tapilmadi");
//            }
        }else{
            System.out.println("yanlis secim");
       }

    }
}
