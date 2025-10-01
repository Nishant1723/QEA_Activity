package my_practise;

import java.util.Scanner;

public class Activity6 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Week : ");
		String w = sc.nextLine();
		switch(w) {
		case "Monday" :
			System.out.println("Study...");
			break;
		case "Tuesday" : 
			System.out.println("Playing..");
			break;
		case "Wednesday" : 
			System.out.println("Climbing..");
			break;
		case "Thrusday" : 	
			System.out.println("School..");
			break;
		case "Friday" : 	
			System.out.println("Game..");
			break;	
		case "Saturday" : 	
			System.out.println("Playing..");
			break;	
		case "Sunday" : 	
			System.out.println("Study..");
			break;		
		default : 
			System.out.println("INVALID");
			
		}
		sc.close();
			
	}

}
