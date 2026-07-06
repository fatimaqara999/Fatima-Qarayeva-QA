import java.util.Scanner;
public class Tapsiriq13 {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);

        System.out.print("Cekinizi daxil edin (kq): ");
        double ceki = skaner.nextDouble();

        System.out.print("Boyunuzu daxil edin (metrle, mes: 1.75): ");
        double boy = skaner.nextDouble();

        // BMI dusturu: ceki / (boy * boy)
        double bmi = ceki / (boy * boy);

        System.out.printf("BMI deyeriniz: %.2f%n", bmi);

        if (bmi < 18.5) {
            System.out.println("Arıq");
        } else if (bmi <= 24.9) {
            System.out.println("Normal");
        } else if (bmi <= 29.9) {
            System.out.println("Artıq çəkili");
        } else {
            System.out.println("Piylənmə");
        }

        skaner.close();
    }
}