import java.util.Locale;
import java.util.Scanner;

public class tugas225 {

    static String rupiah(double angka) {
        return "Rp" + String.format(Locale.forLanguageTag("id-ID"), "%.2f", angka);
    }

    // Menghitung harga akhir setelah diskon 10% per tahap
    static double hitungDiskon(double harga, int tahap, int totalTahap) {
        if (tahap > totalTahap) {                       // base case
            return harga;
        } else {                                        // recursion call
            double hargaBaru = harga * 0.9;
            System.out.println("Harga setelah diskon tahap " + tahap + ": " + rupiah(hargaBaru));
            return hitungDiskon(hargaBaru, tahap + 1, totalTahap);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int tahap = sc.nextInt();

        System.out.println();
        double hargaAkhir = hitungDiskon(hargaAwal, 1, tahap);

        System.out.println();
        System.out.println("Harga akhir: " + rupiah(hargaAkhir));
    }
}