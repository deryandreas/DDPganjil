package lab;

import java.util.Random;
import java.util.Scanner;

public class lab13 {
    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);
        // Random r = new Random();
        // int angkaacak = r.nextInt(10);
        // int acak2 = r.nextInt(10);
        System.out.print("Masukkan sebuah kalimat: ");
        String a = m.nextLine();

        Random r = new Random();
        int angkaacak = r.nextInt(a.length());
        int acak2 = r.nextInt((a.length()-angkaacak)) + angkaacak+1;
        
        System.out.println("Apa substring dari indeks " + angkaacak + " hingga " + acak2 + " ?");
        String f = m.nextLine();
        String b = a.substring(angkaacak, acak2);
        if (b.equals(f)) {
            System.out.println("✔ Benar! Keren, kamu jago string!");
        }
        else { System.out.println("✗ Kurang tepat. Jawaban yang benar: " + b);}

    }
}
