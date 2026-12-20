package Day2;

public class HotelTariff {

    public static void main(String[] args) {

        char room = 'D';
        int nights = 3;

        boolean peak = true;
        boolean weekend = true;
        boolean breakfast = true;

        double rate;

        rate = switch (room) {
            case 'S' -> 2500;
            case 'D' -> 4000;
            case 'U' -> 7000;
            default -> 0;
        };

        rate = peak ? rate * 1.25 : rate;
        rate = weekend ? rate + 500 : rate;
        rate = breakfast ? rate + 350 : rate;

        double total = rate * nights;

        System.out.println("Nightly Rate : Rs " + rate);
        System.out.println("3-Night Total: Rs " + total);
    }
}
