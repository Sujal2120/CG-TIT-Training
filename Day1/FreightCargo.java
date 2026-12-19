package Day1;

import java.util.Scanner;

class FreightCargo {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter Zone:");
            char zone = sc.next().charAt(0);

            System.out.println("Enter Weight:");
            double weight = sc.nextDouble();

            System.out.println("Hazardous? (true/false):");
            boolean hazard = sc.nextBoolean();

            System.out.println("Priority? (true/false):");
            boolean priority = sc.nextBoolean();

            double rate = 0;

            switch (zone) {
                case 'N' ->
                    rate = 12;
                case 'S' ->
                    rate = 15;
                case 'E' ->
                    rate = 18;
                case 'W' ->
                    rate = 14;
            }

            double base = weight * rate;
            double heavy = 0;
            double extra = 0;

            if (weight > 50) {
                heavy = base * 0.10;
            }

            if (hazard) {
                extra = 500;
            }

            double total = base + heavy + extra;

            if (priority) {
                total = total * 1.25;
            }

            System.out.println("Zone Base Charge: Rs " + base);
            System.out.println("Heavy Fee: Rs " + heavy);
            System.out.println("Hazard Fee: Rs " + extra);
            System.out.println("Priority Total: Rs " + total);
        }
    }
}
