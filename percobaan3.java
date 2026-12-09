import java.util.Scanner;

public class percobaan3 {

    static double hitungLaba(double saldo, int tahun, double persen) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return ((1 + persen / 100) * hitungLaba(saldo, tahun - 1, persen));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan saldo awal: ");
        double saldoAwal = sc.nextDouble();
        System.out.print("Masukkan persentase laba (%): ");
        double persen = sc.nextDouble();
        System.out.print("Masukkan jumlah tahun: ");
        int tahun = sc.nextInt();

        System.out.println("Saldo setelah " + tahun + " tahun: ");
        System.out.println(hitungLaba(saldoAwal, tahun, persen));
    }
}