package Day4;

public class TrainArrival {

    static void calculateArrival(int hour, int minute, int duration) {

        int totalMinutes = hour * 60 + minute + duration;

        int days = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        System.out.print("Arrival Time: ");

        if (arrivalHour < 10) {
            System.out.print("0");
        }

        System.out.print(arrivalHour + ":");

        if (arrivalMinute < 10) {
            System.out.print("0");
        }

        System.out.println(arrivalMinute + " (+" + days + " day)");
    }

    public static void main(String[] args) {

        calculateArrival(22, 45, 195);
    }
}
