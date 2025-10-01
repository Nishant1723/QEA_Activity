package my_practise;

import java.util.Scanner;

public class SimpIntre {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter principal: ");
		float prin = sc.nextInt();
		System.out.println("Enter rate: ");
		float rat = sc.nextInt();
		System.out.println("Enter time: ");
		float time = sc.nextInt();
		double s = prin * rat * time;
		System.out.println("Simple Intrest is : " + s/100);
		
		sc.close();

	}

}
