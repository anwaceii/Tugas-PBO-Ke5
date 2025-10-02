import java.util.Scanner;

public class HitungIMT {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan berat badan (kg): ");
        double berat = input.nextDouble();
        System.out.println("Masukkan tinggi badan (m): ");
        double tinggi = input.nextDouble();
            double imt = berat / (tinggi * tinggi);

        String kriteria;
        if (imt < 18.5){
            kriteria = "Berat Badan Kurang";
        } else if (imt <= 24.9){
            kriteria = "Berat Badan Ideal";
        } else if (imt <= 29.9){
            kriteria = "Berat Badan Lebih";
        } else if (imt < 39.9){
            kriteria = "Gemuk";
        } else {
            kriteria = "Sangat Gemuk";
        }

        System.out.println("\n=== HASIL PERHITUNGAN IMT ===");
        System.out.printf("Nilai IMT     : %.2f\n", imt);
        System.out.println("Kriteria IMT  : " + kriteria);

        input.close();
    }
}
