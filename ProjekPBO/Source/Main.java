
package Source;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Membuat objek dari turunan terakhir
        EMoneyEkslusif emoney = new EMoneyEkslusif("Pengguna", 0);

        int pilihan;

        do {
            System.out.println("============================");
            System.out.println("==== MENU UTAMA E-MONEY ====");
            System.out.println("============================");
            System.out.println("1. Lihat informasi saldo");
            System.out.println("2. Isi saldo");
            System.out.println("3. Transaksi");
            System.out.println("4. Riwayat transaksi");
            System.out.println("5. Memory Management");
            System.out.println("6. Informasi Fitur Premium dan Ekslusif ");
            System.out.println("7. Keluar");
            System.out.println("============================");
            System.out.print("Pilih menu (1-7): ");

            pilihan = input.nextInt();

            if (pilihan == 1) {
                emoney.tampilkanInformasi();

            } else if (pilihan == 2) {
                emoney.isiSaldo(input);

            } else if (pilihan == 3) {
                emoney.transaksi(input);

            } else if (pilihan == 4) {
                emoney.tampilkanRiwayat();

            } else if (pilihan == 5) {
                emoney.simulasiMemoryManagement();

            } else if (pilihan == 6) {
                emoney.tampilkanFiturEkslusif();

            } else if (pilihan == 7) {
                System.out.println(
                    "Terima kasih telah menggunakan E-Money!");

            } else {
                System.out.println(
                    "Pilihan tidak valid! Silakan pilih 1-7.");
            }

        } while (pilihan != 7);

        input.close();
    }
}