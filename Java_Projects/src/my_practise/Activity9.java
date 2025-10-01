package my_practise;

import java.util.Scanner;

public class Activity9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("User want to play (yes/no): ");
            String uplay = sc.nextLine().toLowerCase();

            if (uplay.equals("no")) {
                break;
            } else if (!uplay.equals("yes")) {
                System.out.println("Invalid input. Please enter 'yes' or 'no'.");
                continue;
            }

            System.out.print("Enter User A (stone/paper/scissor): ");
            String A = sc.nextLine().toLowerCase();
            System.out.print("Enter User B (stone/paper/scissor): ");
            String B = sc.nextLine().toLowerCase();

            if (A.equals(B)) {
                System.out.println("TIE...");
            } else if ((A.equals("paper") && B.equals("stone")) ||
                       (A.equals("stone") && B.equals("scissor")) ||
                       (A.equals("scissor") && B.equals("paper"))) {
                System.out.println("A WON...");
            } else {
                System.out.println("B WON...");
            }
        }

        sc.close();
        System.out.println("Game Over.");
    }
}
