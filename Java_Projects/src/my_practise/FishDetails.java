package my_practise;

import java.util.Scanner;

public class FishDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the number");
        int n = sc.nextInt();
        for(int i=n; i<=n+10; i++) {
        	System.out.println(i*i + 1);
        }
        
        sc.close();
        
        
    }
}
