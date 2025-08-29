package lab;

import java.util.Scanner;

public class lab12 {
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        System.out.println("Masukkan angka 1: ");
        int b = a.nextInt();
        System.out.println("Masukkan angka 2: ");
        int c = a.nextInt();
        System.out.println("Masukkan angka 3: ");
        int d = a.nextInt();
        System.out.println("Masukkan angka 4: ");
        int e = a.nextInt();

        if (b>=c && b>=d && b>=e) {
            System.out.println(b + " adalah angka terbesar");
        }

        if (b<=c && b<=d && b<=e) {
            System.out.println(b + " adalah angka terkecil");
        }

        if (c>=b && c>=d && c>=e) {
            System.out.println(c + " adalah angka terbesar");
        }

        if (c<=e && c<=b && c<=d) {
            System.out.println(c + " adalah angka terkecil");
        }

        if (d>=c && d>=b && d>=e) {
            System.out.println(d + " adalah angka terbesar");
        }

        if (d<=c && d<=b && d<=e) {
            System.out.println(d + " adalah angka terkecil");
        }

        if (e>=b && e>=c && e>=d) {
            System.out.println(d + " adalah angka terbesar");
        }

        if (e<=c && e<=d && e<=b) {
            System.out.println(d + " adalah angka terkecil");
        }
        a.close();
    }
}
