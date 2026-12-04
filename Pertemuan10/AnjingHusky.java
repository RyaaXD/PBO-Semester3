package Pertemuan10;

public class AnjingHusky extends Hewan {

    public AnjingHusky(String nama) {
        super(nama);
    }

    @Override
    protected void suara() {
        System.out.println("Auuuu... Auuuu...");
    }

    public void ciriKhas() {
        System.out.println("Ras: Anjing Husky");
        System.out.println("Ciri: Bulu tebal dan mata mencolok");
    }
}