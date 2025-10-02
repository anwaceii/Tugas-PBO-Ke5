import java.util.Scanner;

public class NilaiMHS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NPM: ");
        String npm = input.nextLine();
        System.out.print("Masukkan Nama Mahasiswa: ");
        String nama = input.nextLine();
        System.out.print("Masukkan Nilai Kehadiran: ");
        double absen = input.nextDouble();
        System.out.print("Masukkan Nilai Tugas: ");
        double tugas = input.nextDouble();
        System.out.print("Masukkan Nilai UTS: ");
        double uts = input.nextDouble();
        System.out.print("Masukkan Nilai UAS: ");
        double uas = input.nextDouble();
            double nilaiAkhir = (0.10 * absen) + (0.20 * tugas) + (0.30 * uts) + (0.40 * uas);

        String grade;
        String keterangan;
        if (nilaiAkhir <= 45){
            grade = "E";
            keterangan = "KURANG SEKALI";
        } else if (nilaiAkhir <= 55){
            grade = "D";
            keterangan = "KURANG";
        } else if (nilaiAkhir <= 65){
            grade = "C";
            keterangan = "CUKUP";
        } else if (nilaiAkhir <= 75){
            grade = "B";
            keterangan = "BAIK";
        } else {
            grade = "A";
            keterangan = "ISTIMEWA";
        }

        System.out.println("\n=== HASIL NILAI MAHASISWA ===");
        System.out.println("NPM Mahasiswa   : " + npm);
        System.out.println("Nama Mahasiswa  : " + nama);
        System.out.printf("Nilai Rata-rata : %.2f\n", nilaiAkhir);
        System.out.println("Grade           : " + grade);
        System.out.println("Keterangan      : " + keterangan);

        input.close();

    }
}
