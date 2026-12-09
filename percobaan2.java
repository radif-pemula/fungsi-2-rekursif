import java.util.Scanner;

public class percobaan2 {
    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return 1; // base case
        } else {
            return x * hitungPangkat(x, y - 1); // recursion call
        }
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
        System.out.println("Hasil: " + hitungPangkat(bilangan, pangkat));
        System.out.print("Deret: ");
        cetakDeret(bilangan, pangkat);
    }
}