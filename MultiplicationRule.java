import java.util.Scanner;

public class MultiplicationRule {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Multiplication Rule ===");
        System.out.print("Enter P(A): ");
        double pA = sc.nextDouble();

        System.out.print("Enter P(B): ");
        double pB = sc.nextDouble();

        double pAandB = pA * pB;

        System.out.println("P(A and B) = " + pAandB);
        sc.close();
    }
}
