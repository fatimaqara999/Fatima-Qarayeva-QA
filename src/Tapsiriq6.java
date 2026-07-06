import java.util.Scanner;
public class Tapsiriq6 {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);

        System.out.print("Birinci ədədi daxil edin: ");
        double ededBirinci = skaner.nextDouble();

        System.out.print("İkinci ədədi daxil edin: ");
        double ededIkinci = skaner.nextDouble();

        System.out.print("Əməliyyat işarəsini daxil edin (+, -, *, /): ");
        String emeliyyatIsaresi = skaner.next();

        switch (emeliyyatIsaresi) {
            case "+":
                System.out.println("Nəticə: " + (ededBirinci + ededIkinci));
                break;
            case "-":
                System.out.println("Nəticə: " + (ededBirinci - ededIkinci));
                break;
            case "*":
                System.out.println("Nəticə: " + (ededBirinci * ededIkinci));
                break;
            case "/":
                if (ededIkinci == 0) {
                    System.out.println("0-a bölmək olmaz!");
                } else {
                    System.out.println("Nəticə: " + (ededBirinci / ededIkinci));
                }
                break;
            default:
                System.out.println("Naməlum əməliyyat işarəsi!");
        }

        skaner.close();
    }
}