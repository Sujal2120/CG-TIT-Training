package Day3;

import java.util.Scanner;

public class SmartThermostat {

    static String getMode(char season, int temp) {

        switch (season) {

            case 'S':
                switch (temp > 28 ? 1 : temp >= 23 ? 2 : 3) {
                    case 1:
                        return "High Cool";
                    case 2:
                        return "Eco Cool";
                    default:
                        return "Fan Only";
                }

            case 'W':
                switch (temp < 16 ? 1 : temp <= 22 ? 2 : 3) {
                    case 1:
                        return "High Heat";
                    case 2:
                        return "Eco Heat";
                    default:
                        return "Fan Only";
                }

            default:
                return "Invalid Season";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S/W): ");
        char season = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Temperature: ");
        int temp = sc.nextInt();

        String mode = getMode(season, temp);

        String seasonName;

        switch (season) {
            case 'S':
                seasonName = "Summer";
                break;
            case 'W':
                seasonName = "Winter";
                break;
            default:
                seasonName = "Invalid";
        }

        System.out.println("Season: " + seasonName +
                " | Temp: " + temp + " C -> Mode: " + mode);

        sc.close();
    }
}
