import java.util.Scanner;
public class Tapsiriq10 {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);

        // Menyunun çap edilməsi
        System.out.println("1 - Balans yoxla");
        System.out.println("2 - Pul yatır");
        System.out.println("3 - Pul çıxar");
        System.out.println("4 - Çıxış");
        System.out.print("Seçiminizi daxil edin (1-4): ");

        int secim = skaner.nextInt();

        switch (secim) {
            case 1:
                System.out.println("Balansınız: 1250 AZN");
                break;
            case 2:
                System.out.println("Əməliyyat uğurludur: hesabınıza pul yatırıldı");
                break;
            case 3:
                System.out.println("Əməliyyat uğurludur: hesabınızdan pul çıxarıldı");
                break;
            case 4:
                System.out.println("Sistemdən çıxış edilir...");
                break;
            default:
                System.out.println("Yanlış seçim");
        }

        skaner.close();
    }
}
