package Source;

import java.util.Scanner;

public class EMoney {
    private String namaPengguna;
    private long saldo;
    private String riwayat;

    public EMoney(String nama, long saldoAwal) {
        namaPengguna = nama;
        saldo = saldoAwal;
        riwayat = "";
    }

    public String getNamaPengguna() {
        return namaPengguna;
    }

    public long getSaldo() {
        return saldo;
    }

    public String getRiwayat() {
        return riwayat;
    }

    public void setNamaPengguna(String nama) {
        namaPengguna = nama;
    }

    public void setSaldo(long saldoBaru) {
        if (saldoBaru >= 0) {
            saldo = saldoBaru;
        }
    }

    public void tampilkanInformasi() {
        System.out.println("\n=== INFORMASI E-MONEY ===");
        System.out.println("Nama Pengguna: " + namaPengguna);
        System.out.println("Saldo saat ini: Rp" + saldo);
    }

    public void isiSaldo(Scanner input) {
        System.out.print("\nMasukkan nominal isi saldo: Rp");
        long nominal = input.nextLong();

        if (nominal > 0 &&
            saldo <= Long.MAX_VALUE - nominal) {

            setSaldo(saldo + nominal);

            System.out.println("Pengisian saldo berhasil!");
            System.out.println("Saldo sekarang: Rp" + saldo);

            System.out.print("Masukkan tanggal (tgl-bln-thn): ");
            String tanggal = input.next();

            catatRiwayat("Isi Saldo", nominal, tanggal);
        } else {
            System.out.println("Nominal tidak valid.");
        }
    }

    public void transaksi(Scanner input) {
        System.out.print("\nMasukkan nominal transaksi: Rp");
        long nominal = input.nextLong();

        if (nominal <= 0) {
            System.out.println("Nominal harus lebih dari 0.");

        } else if (nominal <= saldo) {
            setSaldo(saldo - nominal);

            System.out.println("Transaksi berhasil!");
            System.out.println("Pembayaran: Rp" + nominal);
            System.out.println("Sisa saldo: Rp" + saldo);

            System.out.print("Masukkan tanggal (tgl-bln-thn): ");
            String tanggal = input.next();

            catatRiwayat("Pembayaran", nominal, tanggal);
        } else {
            System.out.println("Transaksi gagal.");
            System.out.println("Saldo tidak mencukupi.");
        }
    }

    private void catatRiwayat(
        String jenis, long nominal, String tanggal) {

        riwayat = riwayat
            + "\nTanggal: " + tanggal
            + " | Jenis: " + jenis
            + " | Nominal: Rp" + nominal
            + " | Saldo: Rp" + saldo;
        }

    public void tampilkanRiwayat() {
        System.out.println("\n=== RIWAYAT TRANSAKSI ===");

        if (riwayat.equals("")) {
            System.out.println("Belum ada transaksi.");
        } else {
            System.out.println(riwayat);
        }
    }

    public void simulasiMemoryManagement() {
        System.out.println("\n=== SIMULASI MEMORY MANAGEMENT ===");

        long saldoSementara = saldo;
        int jumlahRiwayat = riwayat.length();

        System.out.println("\n--- Call Frames: Simple Variables ---");
        System.out.println("Saldo sementara: Rp" + saldoSementara);
        System.out.println("Jumlah karakter riwayat: " + jumlahRiwayat);

        String referensiNama = namaPengguna;
        String objekSimulasi = new String("Data E-Money");

        System.out.println("\n--- Call Frames: Reference Variables ---");
        System.out.println("Referensi nama: " + referensiNama);
        System.out.println("Objek pada heap: " + objekSimulasi);

        System.out.println("\nSimulasi Memory Management selesai.");
    }
}