import java.util.Scanner;
public class Tapsiriq9 {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);

        System.out.print("Ay nömrəsini daxil edin (1-12): ");
        int ayNomresi = skaner.nextInt();

        switch (ayNomresi) {
            case 12:
            case 1:
            case 2:
                System.out.println("Qış");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Yaz");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("Yay");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("Payız");
                break;
            default:
                System.out.println("Yanlış ay nömrəsi");
        }

        skaner.close();
    }
}