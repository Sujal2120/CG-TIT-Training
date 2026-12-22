package Day4;

public class ParcelPriority {

    static void calculatePriority(boolean fragile, boolean perishable,
            boolean express, int distance) {

        int score = 0;

        if (fragile) {
            score += 40;
        }

        if (perishable) {
            score += 50;
        }

        if (express) {
            score += 30;
        }

        if (distance > 200) {
            score += 20;
        }

        String tier;

        if (score >= 80) {
            tier = "Tier-1 Urgent"; 
        }else if (score >= 40) {
            tier = "Tier-2 Fast"; 
        }else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score + " | Tier: " + tier);
    }

    public static void main(String[] args) {

        calculatePriority(true, false, true, 250);
    }
}
