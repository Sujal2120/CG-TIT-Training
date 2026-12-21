package Day3;

import java.util.Scanner;

public class AccessRightsChecker {

    static boolean checkPermission(int code, int flag) {
        return (code & flag) != 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Permission Code: ");
        int code = sc.nextInt(); //5

        String view = checkPermission(code, 1) ? "Yes" : "No";
        String edit = checkPermission(code, 2) ? "Yes" : "No";
        String delete = checkPermission(code, 4) ? "Yes" : "No";

        System.out.println("Code " + code + " -> View: " + view
                + " | Edit: " + edit
                + " | Delete: " + delete);

        sc.close();
    }
}
