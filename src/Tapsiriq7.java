import java.util.Scanner;
public class Tapsiriq7 {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);

        System.out.print("Yaşınızı daxil edin: ");
        int yas = skaner.nextInt();

        System.out.print("Aylıq gəlirinizi daxil edin: ");
        double aylıqGelir = skaner.nextDouble();

        System.out.print("Kredit məbləğini daxil edin: ");
        double kreditMeblegi = skaner.nextDouble();

        // Hər şərt ayrıca yoxlanılır
        boolean yasUygundur = (yas >= 21 && yas <= 65);
        boolean gelirUygundur = (aylıqGelir > 800);
        boolean meblegUygundur = (kreditMeblegi >= 300 && kreditMeblegi <= 50000);

        boolean hamisiOk = true;

        if (!yasUygundur) {
            System.out.println("Rədd edildi: yaş uyğun deyil");
            hamisiOk = false;
        }

        if (!gelirUygundur) {
            System.out.println("Rədd edildi: gəlir uyğun deyil");
            hamisiOk = false;
        }

        if (!meblegUygundur) {
            System.out.println("Rədd edildi: kredit məbləği uyğun deyil");
            hamisiOk = false;
        }

        if (hamisiOk) {
            System.out.println("TƏSDİQ EDİLDİ");
        }

        skaner.close();
    }
}