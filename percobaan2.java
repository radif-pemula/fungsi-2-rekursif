import java.util.Scanner;

public class percobaan2 {

    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return 1;
        } else {
            return x * hitungPangkat(x, y - 1);
        }
    }

    static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;
        for (int i = 1; i <= y; i++) {
            hasil = hasil * x;
        }
        return hasil;
    }

    static void cetakDeret(int x, int y) {
        for (int i = 0; i < y; i++) {
            System.out.print(x + "x");
        }
        System.out.print("1");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan bilangan yang akan dihitung: ");
        int bilangan = sc.nextInt();
        System.out.print("Masukkan pangkat: ");
        int pangkat = sc.nextInt();

        cetakDeret(bilangan, pangkat);
        System.out.println(" = " + hitungPangkat(bilangan, pangkat));

        System.out.println("Hasil rekursif : " + hitungPangkat(bilangan, pangkat));
        System.out.println("Hasil iteratif : " + hitungPangkatIteratif(bilangan, pangkat));
    }
}