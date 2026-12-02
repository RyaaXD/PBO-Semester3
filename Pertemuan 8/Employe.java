class Employee {
    String nama;
    int id;

    void tampilkanEmployee() {
        System.out.println("Nama: " + nama);
        System.out.println("ID: " + id);
    }
}

class Staff extends Employee {
    String departemen;

    void tampilkanStaff() {
        System.out.println("Departemen: " + departemen);
    }
}

class Manager extends Staff {
    int jumlahTim;

    void tampilkanManager() {
        System.out.println("Jumlah Tim: " + jumlahTim);
    }
}

public class Employe {
    public static void main(String[] args) {
        Manager m = new Manager();

        m.nama = "Dapon";
        m.id = 67;
        m.departemen = "IT";
        m.jumlahTim = 5;

        m.tampilkanEmployee();
        m.tampilkanStaff();
        m.tampilkanManager();
    }
}