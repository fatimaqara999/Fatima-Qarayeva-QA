import java.util.Scanner;
public class Tapsiriq8 {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);

        System.out.print("Birinci tərəfi (a) daxil edin: ");
        double tereфA = skaner.nextDouble();

        System.out.print("İkinci tərəfi (b) daxil edin: ");
        double terefB = skaner.nextDouble();

        System.out.print("Üçüncü tərəfi (c) daxil edin: ");
        double terefC = skaner.nextDouble();

        // Üçbucağın mümkünlüyünün yoxlanışı: hər tərəf digər ikisinin cəmindən kiçik olmalıdır
        boolean ucbucaqMumkundur = (tereфA + terefB > terefC)
                && (terefB + terefC > tereфA)
                && (tereфA + terefC > terefB);

        if (!ucbucaqMumkundur) {
            System.out.println("Belə üçbucaq mövcud deyil");
        } else if (tereфA == terefB && terefB == terefC) {
            System.out.println("Bərabərtərəfli");
        } else if (tereфA == terefB || terefB == terefC || tereфA == terefC) {
            System.out.println("Bərabəryanlı");
        } else {
            System.out.println("Müxtəliftərəfli");
        }

        skaner.close();
    }
}