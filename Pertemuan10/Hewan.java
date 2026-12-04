package Pertemuan10;

public class Hewan {
    private String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    protected void suara() {
        System.out.println("Hewan mengeluarkan suara");
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
    }
}
