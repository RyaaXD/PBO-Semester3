class Fruits {
    String nama;
    String warna;

    void tampilkanFruits() {
        System.out.println("Nama Buah: " + nama);
        System.out.println("Warna: " + warna);
    }
}

class Citrus extends Fruits {
    String rasa;

    void tampilkanCitrus() {
        System.out.println("Jenis: Buah Citrus");
        System.out.println("Rasa: " + rasa);
    }
}

class Orange extends Citrus {
    String vitamin;

    void tampilkanOrange() {
        System.out.println("Buah: Jeruk");
        System.out.println("Kandungan: " + vitamin);
    }
}

public class Jeruk {
    public static void main(String[] args) {
        Orange o = new Orange();

        o.nama = "Jeruk";
        o.warna = "Oranye";
        o.rasa = "Manis dan Asam";
        o.vitamin = "Vitamin C";

        o.tampilkanFruits();
        o.tampilkanCitrus();
        o.tampilkanOrange();
    }
}