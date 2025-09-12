//Oppgave O2b
import java.util.Scanner;

public class KarakterVurderingFlereStudenter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        for (int i = 1; i <= 10; i++) {
            System.out.print("Skriv inn poengsum for student " + i + " (0 - 100): ");
            int poeng = scanner.nextInt();

            
            if (poeng < 0 || poeng > 100) {
                System.out.println("Ugyldig poengsum! Poengsummen må være mellom 0 og 100.");
            } else {
                char karakter;

                if (poeng >= 90) {
                    karakter = 'A';
                } else if (poeng >= 80) {
                    karakter = 'B';
                } else if (poeng >= 60) {
                    karakter = 'C';
                } else if (poeng >= 50) {
                    karakter = 'D';
                } else if (poeng >= 40) {
                    karakter = 'E';
                } else {
                    karakter = 'F';
                }

                System.out.println("Student " + i + " får karakter: " + karakter);
            }
        }

        scanner.close();
    }
}
