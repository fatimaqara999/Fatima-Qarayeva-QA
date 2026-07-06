import java.util.Scanner;
public class Tapsiriq3 {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);

        System.out.print("İmtahan balını daxil edin (0-100): ");
        int imtahanBali = skaner.nextInt();

        // else if pilləkəni ilə qiymət təyini
        if (imtahanBali > 100 || imtahanBali < 0) {
            System.out.println("Yanlış bal!");
        } else if (imtahanBali >= 90) {
            System.out.println("Əla (5)");
        } else if (imtahanBali >= 80) {
            System.out.println("Çox yaxşı (4)");
        } else if (imtahanBali >= 70) {
            System.out.println("Yaxşı (3)");
        } else if (imtahanBali >= 60) {
            System.out.println("Kafi (2)");
        } else {
            System.out.println("Qeyri-kafi (1)");
        }

        skaner.close();
    }
}
