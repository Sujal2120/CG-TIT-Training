package Day1;

import java.util.*;

public class IncomeTaxCalculator {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter Annual Income:");
            double income = sc.nextDouble();

            double tax = 0;

            if (income > 1200000) {
                tax = 70000 + (income - 1200000) * 0.15;
            } else if (income > 700000) {
                tax = 20000 + (income - 700000) * 0.10;
            } else if (income > 300000) {
                tax = (income - 300000) * 0.05;
            }

            double cess = tax * 0.04;
            double total = tax + cess;
            double net = income - total;

            System.out.println("Base Tax: Rs " + tax);
            System.out.println("Cess (4%): Rs " + cess);
            System.out.println("Total Tax: Rs " + total);
            System.out.println("Net Take-Home: Rs " + net);
        }

    }
}
