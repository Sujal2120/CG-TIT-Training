package Day1;

import java.util.Scanner;

class ClockAngle {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter Hour:");
            int hour = sc.nextInt();

            System.out.println("Enter Minute:");
            int minute = sc.nextInt();

            double hourAngle = (hour % 12) * 30 + minute * 0.5;
            double minuteAngle = minute * 6;

            double angle = Math.abs(hourAngle - minuteAngle);

            if (angle > 180) {
                angle = 360 - angle;
            }

            System.out.println("Smaller Hand Angle: " + angle + " degrees");
        }
    }
}
