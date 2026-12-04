package Pertemuan10;

public class Main {
    public static void main(String[] args) {

        Hewan hewan1 = new KucingPersia("Milo");
        Hewan hewan2 = new AnjingHusky("Max");

        hewan1.tampilkanInfo();
        hewan1.suara();

        System.out.println();

        hewan2.tampilkanInfo();
        hewan2.suara();

        System.out.println();

        KucingPersia kucing = new KucingPersia("Milo");
        kucing.ciriKhas();

        System.out.println();

        AnjingHusky anjing = new AnjingHusky("Max");
        anjing.ciriKhas();
    }
}