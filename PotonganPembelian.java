import java.util.Scanner;

public class PotonganPembelian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan total pembelian (Rp.) ");
        double totalPembelian = input.nextDouble();

        double potongan;
        if (totalPembelian < 50000){
            potongan = totalPembelian * 0.05;
        } else {
            potongan = totalPembelian * 0.20;
        }
        double totalBayar = totalPembelian - potongan;

        System.out.println("\n=== RINCIAN PEMBELIAN ===");
        System.out.printf("Total Pembelian : Rp %.0f\n", totalPembelian);
        System.out.printf("Potongan        : Rp %.0f\n", potongan);
        System.out.printf("Total Bayar     : Rp %.0f\n", totalBayar);

        input.close();
    }
}
