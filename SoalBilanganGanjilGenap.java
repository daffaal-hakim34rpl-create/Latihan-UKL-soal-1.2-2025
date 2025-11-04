package PakFirdausa;

import java.util.Scanner;

public class SoalBilanganGanjilGenap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Sebuah Bilangan Bulat Berikut ");
        if (input.hasNextInt()) {
            int bilangan = input.nextInt();
            if (bilangan %2 == 0) {
                System.out.println("Bilangan "+bilangan+"adalah **Genap**");
            } else {
                System.out.println("Bilangan "+bilangan+"adalah **Ganjil**");
            }
        } else {
            System.out.println("Input tidak valid. Harap masukkan BILANGAN BULAT.");
        }
        input.close();
    }
}
