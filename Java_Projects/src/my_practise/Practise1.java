package my_practise;

import java.util.Arrays;
import java.util.Scanner;

public class Practise1 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of Element: ");
		int n = sc.nextInt();	
		 
		int[] numbers = new int[n];
		
		System.out.println("Enter " + n + " elements");
		for(int i=0; i<n; i++) {
			numbers[i] = sc.nextInt();		
			
		}
		
		System.out.println("Array: " + Arrays.toString(numbers));
		sc.close();
	}

}
