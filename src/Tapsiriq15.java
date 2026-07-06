import java.util.Scanner;
public class Tapsiriq15 {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);

        System.out.print("Parolunuzu daxil edin: ");
        String parol = skaner.nextLine();

        int uzunluq = parol.length();

        // Bonus: parol bosdursa ayrica mesaj
        if (uzunluq == 0) {
            System.out.println("Parol boş ola bilməz");
        } else if (uzunluq < 6) {
            System.out.println("Zəif");
        } else if (uzunluq <= 9) {
            System.out.println("Orta");
        } else {
            System.out.println("Güclü");
        }

        skaner.close();
    }
}