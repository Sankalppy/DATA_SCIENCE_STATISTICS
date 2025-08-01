import java.util.Scanner;

public class BayesTheorem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Bayes' Theorem ===");
        System.out.print("Enter P(H): ");
        double pH = sc.nextDouble();

        System.out.print("Enter P(E|H): ");
        double pE_given_H = sc.nextDouble();

        System.out.print("Enter P(E|not H): ");
        double pE_given_not_H = sc.nextDouble();

        double pNotH = 1 - pH;
        double pE = (pE_given_H * pH) + (pE_given_not_H * pNotH);
        double pH_given_E = (pE_given_H * pH) / pE;

        System.out.printf("P(H|E) = %.4f or %.2f%%\n", pH_given_E, pH_given_E * 100);
        sc.close();
    }
}
