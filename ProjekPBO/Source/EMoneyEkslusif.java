package Source;

public class EMoneyEkslusif extends EMoneyPremium {

    public EMoneyEkslusif(String nama, long saldoAwal) {
        super(nama, saldoAwal);
    }

    public void tampilkanFiturEkslusif() {
        System.out.println("================================");
        System.out.println("====  EKSLUSIF DAN PREMIUM  ====");
        System.out.println("================================");

        tampilkanFiturPremium();

        System.out.println("\n=== FITUR E-MONEY EKSLUSIF ===");
        System.out.println("Status Akan Menjadi Pengguna Ekslusif");
        System.out.println("Keuntungan tambahan Cashback khusus");
        System.out.println("Mendapatkan layanan eksklusif.");
    }
}