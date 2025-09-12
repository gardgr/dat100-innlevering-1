//oppgave O1

import java.util.Scanner;

public class Trinnskatt2025 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Skriv inn bruttoinntekt (personinntekt): ");
        double inntekt = scanner.nextDouble();

        double trinnskatt = beregnTrinnskatt(inntekt);

        System.out.printf("Trinnskatt å betale: %.2f kr%n", trinnskatt);
    }

    public static double beregnTrinnskatt(double inntekt) {
        double skatt = 0.0;

        // Trinn 5
        if (inntekt > 1_410_750) {
            skatt += (inntekt - 1_410_750) * 0.177;
            inntekt = 1_410_750;
        }

        // Trinn 4
        if (inntekt > 942_400) {
            skatt += (inntekt - 942_400) * 0.167;
            inntekt = 942_400;
        }

        // Trinn 3
        if (inntekt > 697_150) {
            skatt += (inntekt - 697_150) * 0.137;
            inntekt = 697_150;
        }

        // Trinn 2
        if (inntekt > 306_050) {
            skatt += (inntekt - 306_050) * 0.04;
            inntekt = 306_050;
        }

        // Trinn 1
        if (inntekt > 217_400) {
            skatt += (inntekt - 217_400) * 0.017;
        }

    

        return skatt;
    }
}
