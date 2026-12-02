package Source;

public class EMoneyPremium extends EMoney {

    public EMoneyPremium(String nama, long saldoAwal) {
        super(nama, saldoAwal);
    }

    public void tampilkanFiturPremium() {
        System.out.println("\n=== FITUR E-MONEY PREMIUM ===");
        System.out.println("Status Akan Menjadi Pengguna Premium");
        System.out.println("Keuntungan Layanan transaksi premium");
        System.out.println("Akun mendapatkan layanan prioritas.");
    }
}