class Person {
    String nama;
    int umur;

    void tampilkanPerson() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
    }
}

class Student extends Person {
    String nim;
    String jurusan;

    void tampilkanStudent() {
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
    }
}

class CollegeStudent extends Student {
    String universitas;
    int semester;

    void tampilkanCollegeStudent() {
        System.out.println("Universitas: " + universitas);
        System.out.println("Semester: " + semester);
    }
}

public class Personn {
    public static void main(String[] args) {
        CollegeStudent s = new CollegeStudent();

        s.nama = "Egha Sahputra";
        s.umur = 30;
        s.nim = "20240803334";
        s.jurusan = "Teknik Mesin";
        s.universitas = "Universitas Esa Unggul";
        s.semester = 5;

        s.tampilkanPerson();
        s.tampilkanStudent();
        s.tampilkanCollegeStudent();
    }
}