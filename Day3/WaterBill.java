
package Day3;

import java.util.Scanner;

public class WaterBill {

    // Method to calculate progressive water charge
    static double calculateBill(double usage) {

        return usage <= 20 ? usage * 15
                : usage <= 50 ? (20 * 15) + (usage - 20) * 28
                : (20 * 15) + (30 * 28) + (usage - 50) * 42;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Sample Input: 65
        System.out.print("Enter water usage in kL: ");
        double usage = sc.nextDouble();

        // Calculate usage charge
        double charge = calculateBill(usage);

        // Calculate rebate and levy using ternary operator
        double rebate = usage < 15 ? 100 : 0;
        double levy = usage > 60 ? charge * 0.12 : 0;

        // Calculate total bill
        double total = charge + levy - rebate;

        // Sample Output:
        // Usage Charge: Rs 1770.0
        // Levy: Rs 212.4
        // Total: Rs 1982.4

        System.out.println("Usage Charge: Rs " + charge
                + " | Levy: Rs " + levy
                + " | Total: Rs " + total);

        sc.close();
    }
}
2