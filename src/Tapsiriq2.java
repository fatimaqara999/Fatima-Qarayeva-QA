import java.util.Scanner;
public class Tapsiriq2 {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);

        System.out.print("Birinci ədədi daxil edin: ");
        int ededBirinci = skaner.nextInt();

        System.out.print("İkinci ədədi daxil edin: ");
        int ededIkinci = skaner.nextInt();

        System.out.print("Üçüncü ədədi daxil edin: ");
        int ededUcuncu = skaner.nextInt();

        // Ən böyük ədədin tapılması
        int enBoyuk;
        if (ededBirinci >= ededIkinci && ededBirinci >= ededUcuncu) {
            enBoyuk = ededBirinci;
        } else if (ededIkinci >= ededBirinci && ededIkinci >= ededUcuncu) {
            enBoyuk = ededIkinci;
        } else {
            enBoyuk = ededUcuncu;
        }

        // Bonus: Ən kiçik ədədin tapılması
        int enKicik;
        if (ededBirinci <= ededIkinci && ededBirinci <= ededUcuncu) {
            enKicik = ededBirinci;
        } else if (ededIkinci <= ededBirinci && ededIkinci <= ededUcuncu) {
            enKicik = ededIkinci;
        } else {
            enKicik = ededUcuncu;
        }

        System.out.println("Ən böyük: " + enBoyuk);
        System.out.println("Ən kiçik: " + enKicik);

        skaner.close();
    }
}