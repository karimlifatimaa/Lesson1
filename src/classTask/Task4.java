package classTask;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {

        //Task4
        Scanner sc = new Scanner(System.in);
        String[] names = {"Yusif", "Rəsul", "Ənvər"};
        System.out.println("Indeks daxil edin (0," + (names.length - 1) + ") " + "araliginda");
        int index = sc.nextInt();
        if (index >= 0 && index < names.length) {

            // Bu üsulda hər dəfə 'reversed' dəyişəninə yeni dəyər əlavə ediləndə
            // heap-də yeni String obyekti yaranır (çünki String immutable-dır).
            // Bu, çoxlu təkrar əməliyyatda yaddaş baxımından səmərəsizdir.

            String original = names[index];
            String reversed = "";

            for (int i = original.length() - 1; i >= 0; i--) {
                reversed += original.charAt(i);
            }


            // Daha səmərəli üsul: StringBuilder istifadə etmək.
            // StringBuilder mutable olduğu üçün mövcud obyekt üzərində dəyişiklik edilir,
            // hər dəfə yeni String obyekti yaradılmır.

//            String reversed = new StringBuilder(names[index]).reverse().toString();

            System.out.println("Reversed string: " + reversed);
        } else {
            System.out.println("Invalid choise!!!");
        }
    }
}
