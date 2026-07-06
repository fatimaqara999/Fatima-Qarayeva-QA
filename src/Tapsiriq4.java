import java.util.Scanner;
public class Tapsiriq4 {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);

        System.out.print("İl ədədini daxil edin: ");
        int il = skaner.nextInt();

        // (4-ə bölünür VƏ 100-ə bölünmür) VƏ YA (400-ə bölünür)
        boolean sert = (il % 4 == 0 && il % 100 != 0) || (il % 400 == 0);

        System.out.println(sert ? "Uyğun il" : "Uyğun deyil");

        skaner.close();
    }
}