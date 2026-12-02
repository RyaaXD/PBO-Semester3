import java.util.Scanner;

public class KelilingLingkaran {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jari-jari lingkaran (r): ");
        double r = input.nextDouble();

        double keliling = 2 * Math.PI * r;

        System.out.println("Keliling Lingkaran adalah: " + keliling);

        input.close();
    }
}