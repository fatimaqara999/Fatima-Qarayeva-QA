import java.util.Scanner;
public class Tapsiriq8 {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);

        System.out.print("Birinci tərəfi (a) daxil edin: ");
        double terefA = skaner.nextDouble();

        System.out.print("İkinci tərəfi (b) daxil edin: ");
        double terefB = skaner.nextDouble();

        System.out.print("Üçüncü tərəfi (c) daxil edin: ");
        double terefC = skaner.nextDouble();

        // Üçbucağın mümkünlüyünün yoxlanışı: hər tərəf digər ikisinin cəmindən kiçik olmalıdır
        boolean ucbucaqMumkundur = (terefA + terefB > terefC)
                && (terefB + terefC > terefA)
                && (terefA + terefC > terefB);

        if (!ucbucaqMumkundur) {
            System.out.println("Belə üçbucaq mövcud deyil");
        } else if (terefA == terefB && terefB == terefC) {
            System.out.println("Bərabərtərəfli");
        } else if (terefA == terefB || terefB == terefC || terefA == terefC) {
            System.out.println("Bərabəryanlı");
        } else {
            System.out.println("Müxtəliftərəfli");
        }

        skaner.close();
    }
}