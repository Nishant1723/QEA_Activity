package my_practise;

import java.util.Scanner;

public class Activity8 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String corrpass = "Nishant";
		int attempt = 0;
		
		while(attempt < 3) {
			System.out.println("Enter th password");
			String inp = sc.nextLine();
			
			if(inp.equals(corrpass)) {
				System.out.println("Login Success");
				break;
			}else {
				System.out.println("Incorrect Password");
				attempt++;
			}
		}
		
		System.out.println("Your Attempt Finished");
		
		sc.close();
	
	}

}
