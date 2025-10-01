package my_practise;

import java.util.Scanner;

public class Practise123 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		while(true) {
			System.out.println("User want to play : ");
			String uplay = sc.nextLine().toLowerCase();
			if(uplay.equals("no")) {
				break;
			} else if(!uplay.equals("yes")) {
				System.out.println("Invalid Input yes/no");
				continue;
			}
			
			sc.close();
			
						
			System.out.println("Enter User A : ");
			String A = sc.nextLine().toLowerCase();
			System.out.println("Enter User B : ");
			String B = sc.nextLine().toLowerCase();  
			

			if (!isValidChoice(A) || !isValidChoice(B)) {
                System.out.println("Invalid Input by one or both players.");
                continue;
            }
			
			if(A.equals(B)) {
				System.out.println("TIE...");
			} else if(A.equals("paper") && B.equals("stone") || A.equals("stone") && B.equals("Scissor")  || A.equals("Scissor") && B.equals("paper")) {
				System.out.println("A WON...");
			} else {
				System.out.println("B WON...");
			}
					
					
			
		}
		
	}

	private static boolean isValidChoice(String b) {
		// TODO Auto-generated method stub
		return false;
	}
	
		
}
