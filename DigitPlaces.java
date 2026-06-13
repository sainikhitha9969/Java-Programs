import java.util.Scanner;

public class DigitPlaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a 4-digit number: ");
        int num = sc.nextInt();

        int thousands = num / 1000;
        int hundreds = (num / 100) % 10;
        int tens = (num / 10) % 10;
        int ones = num % 10;

        System.out.println("Thousands = " + thousands);
        System.out.println("Hundreds = " + hundreds);
        System.out.println("Tens = " + tens);
        System.out.println("Ones = " + ones);
    }
}