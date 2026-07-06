 import java.util.Scanner;
 public class Tapsiriq1 {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);

        System.out.print("Bir tam ədəd daxil edin: ");
        int reqem = skaner.nextInt();

        // Cüt/Tək yoxlanışı
        if (reqem % 2 == 0) {
            System.out.println(reqem + " ədədi cütdür.");
        } else {
            System.out.println(reqem + " ədədi təkdir.");
        }

        // Müsbət/Mənfi/Sıfır yoxlanışı
        if (reqem > 0) {
            System.out.println(reqem + " ədədi müsbətdir.");
        } else if (reqem < 0) {
            System.out.println(reqem + " ədədi mənfidir.");
        } else {
            System.out.println(reqem + " ədədi sıfırdır.");
        }

        skaner.close();
    }
 }

