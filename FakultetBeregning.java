//Oppgave O3

import java.util.Scanner;

public class FakultetBeregning {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Skriv inn et heltall n (n > 0): ");
        int n = scanner.nextInt();

        
        if (n <= 0) {
            System.out.println("Ugyldig verdi! n må være større enn 0.");
        } else {
            long fakultet = 1;

            for (int i = 1; i <= n; i++) {
                fakultet *= i;
            }

            System.out.println(n + "! = " + fakultet);
        }

        scanner.close();
    }
}
