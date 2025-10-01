package my_practise;

public class Activity11 {
    public static void main(String[] args) {
        int[][] sales = {
            {100, 150, 200},  
            {90, 120, 180}    
        };

        for (int i = 0; i < sales.length; i++) {
            int totalSales = 0;
            System.out.print("Sales for day " + (i + 1) + ": ");

            for (int j = 0; j < sales[i].length; j++) {
                System.out.print(sales[i][j] + " ");
                totalSales += sales[i][j];  
            }

            System.out.println("\nTotal sale for day " + (i + 1) + ": " + totalSales);
            System.out.println(); 
        }
    }
}
