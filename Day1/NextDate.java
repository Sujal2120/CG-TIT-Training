package Day1;

import java.util.Scanner;

public class NextDate {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter Day:");
            int day = sc.nextInt();

            System.out.println("Enter Month:");
            int month = sc.nextInt();

            System.out.println("Enter Year:");
            int year = sc.nextInt();

            int days = 31;

            if (month == 4 || month == 6 || month == 9 || month == 11) {
                days = 30;
            } else if (month == 2) {
                if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                    days = 29;
                } else {
                    days = 28;
                }
            }

            if (day < days) {
                day++;
            } else {
                day = 1;
                month++;

                if (month > 12) {
                    month = 1;
                    year++;
                }
            }

            System.out.println("Next Date: " + day + "-" + month + "-" + year);
        }
    }
}
