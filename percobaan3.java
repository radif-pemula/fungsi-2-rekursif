import java.util.Scanner;
public class percobaan3 {
    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return (saldo);  // base case
        } else {
            return (1.11 * hitungLaba(saldo, tahun - 1));   // recursion call
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal;
        int tahun;
        System.out.print("Masukkan saldo awal: ");
        saldoAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahun: ");
        tahun = sc.nextInt();
        System.out.println("Saldo setelah " + tahun + " tahun: ");
        System.out.println(hitungLaba(saldoAwal, tahun));
    }
}
