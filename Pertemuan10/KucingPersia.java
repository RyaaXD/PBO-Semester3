package Pertemuan10;

public class KucingPersia extends Hewan {

    public KucingPersia(String nama) {
        super(nama);
    }

    @Override
    protected void suara() {
        System.out.println("Meong... Meong...");
    }

    public void ciriKhas() {
        System.out.println("Ras: Kucing Persia");
        System.out.println("Ciri: Bulu panjang dan wajah datar");
    }
}