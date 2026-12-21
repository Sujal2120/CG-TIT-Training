
package Day3;

import java.util.Scanner;

public class UniversityScore {

    static String getStanding(double score, int m1, int m2, int m3) {

        if (m1 < 40 || m2 < 40 || m3 < 40) {
            return "Fail";
        } 
        else if (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
            return "First Division with Distinction";
        } 
        else if (score >= 6.0) {
            return "First Division";
        } 
        else if (score >= 4.0) {
            return "Pass";
        } 
        else {
            return "Fail";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Sample Input: 92 88 90
        System.out.print("Enter marks of 3 subjects: ");

        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        // Calculate percentage
        double percentage = (m1 + m2 + m3) / 3.0;

        // Calculate 10-point score
        double score = percentage / 10.0;

        // Get final academic standing
        String standing = getStanding(score, m1, m2, m3);

        // Sample Output:
        // Percentage: 90.0%
        // 10-Point Score: 9.0
        // Ending Standing: First Division with Distinction

        System.out.println("Percentage: " + percentage + "%");
        System.out.println("10-Point Score: " + score);
        System.out.println("Ending Standing: " + standing);

        sc.close();
    }
}
