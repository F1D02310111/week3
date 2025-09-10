package week3.Input;

import java.util.Scanner;

public class Input{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean lanjut = true;

        do { 
            System.out.print("Masukkan Angka pertama: ");
            int a = scanner.nextInt();
            System.out.println("Angka pertama adalah: " + a);

            System.out.print("Masukkan Angka kedua: ");
            int b = scanner.nextInt();
            System.out.println("Angka kedua adalah: " + b);

            System.out.println("Pilih operasi: 1.Tambah  2.Kurang  3.Kali  4.Bagi ");
            int operasi = scanner.nextInt();

            int hasil;

            switch(operasi){
                case 1:
                    hasil = a + b;
                    System.out.println("Hasil: " + hasil);
                    break;
                case 2:
                    hasil = a - b;
                    System.out.println("Hasil: " + hasil);
                    break;
                case 3:
                    hasil = a * b;
                    System.out.println("Hasil: " + hasil);
                    break;
                case 4:
                    hasil = a / b;
                    System.out.println("Hasil: " + hasil);
                    break;
            }
            System.out.println("");
        } while (lanjut);
        

        scanner.close();
    }
}