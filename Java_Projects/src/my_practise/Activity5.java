package my_practise;
import java.util.Scanner;

public class Activity5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the age : ");
		int a = sc.nextInt();
		
		if(a < 5) {
			System.out.println("FREE.....");
		} else if(a > 5 && a < 18) {
			System.out.println("50RS....");
		} else if(a > 19 && a < 60) {
			System.out.println("100RS...");
		} else if(a > 70){
			System.out.println("70RS....");
		}
		
		sc.close();
	}

}
