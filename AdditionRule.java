import java.util.Scanner;

public class AdditionRule {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Addition Rule ===");
        System.out.print("Enter P(A): ");
        double pA = sc.nextDouble();

        System.out.print("Enter P(B): ");
        double pB = sc.nextDouble();

        System.out.print("Enter P(A and B): ");
        double pAandB = sc.nextDouble();

        double pAorB = pA + pB - pAandB;

        System.out.println("P(A or B) = " + pAorB);
        sc.close();
    }
}
