import java.util.Scanner;

public class tugas125 {

    // ===== REKURSIF =====
    // Jumlah N bilangan ganjil pertama: 1 + 3 + 5 + ...
    static int jumlahRekursif(int n) {
        if (n == 0) {                                   // base case
            return 0;
        } else {                                        // recursion call
            return (2 * n - 1) + jumlahRekursif(n - 1);
        }
    }

    // Membuat tulisan deret: "1 + 3 + 5 + ..."
    static String deretRekursif(int n) {
        if (n == 1) {                                   // base case
            return "1";
        } else {                                        // recursion call
            return deretRekursif(n - 1) + " + " + (2 * n - 1);
        }
    }

    // ===== ITERATIF =====
    static int jumlahIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total = total + (2 * i - 1);
        }
        return total;
    }

    static String deretIteratif(int n) {
        String deret = "";
        for (int i = 1; i <= n; i++) {
            if (i == 1) {
                deret = deret + "1";
            } else {
                deret = deret + " + " + (2 * i - 1);
            }
        }
        return deret;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Absen Ganjil:");
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("N harus minimal 1!");
            return;
        }

        int hasilRek = jumlahRekursif(n);
        int hasilIter = jumlahIteratif(n);

        System.out.println();
        System.out.println("Rekursif:");
        System.out.println(deretRekursif(n) + " = " + hasilRek);

        System.out.println();
        System.out.println("Iteratif:");
        System.out.println(deretIteratif(n) + " = " + hasilIter);

        System.out.println();
        if (hasilRek == hasilIter) {
            System.out.println("Perbandingan: hasil rekursif dan iteratif SAMA (" + hasilRek + ")");
        } else {
            System.out.println("Perbandingan: hasil BEDA!");
        }
    }
}