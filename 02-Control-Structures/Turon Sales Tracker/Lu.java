import java.util.Scanner;

public class Lu{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int days = input.nextInt();
        
        final double TURON = 15;
        final int SOLD_OUT = 120;
        int totalPieces = 0;
        int soldOutDays = 0;
        for (int day = 1; day <= days; day++){
            int pieces = input.nextInt();
            System.out.println("Day " + day + ": " + pieces + " pieces");
            totalPieces += pieces;
            
            if (pieces >= SOLD_OUT){
                soldOutDays++;
            }
        }
        
        double totalSales = totalPieces * TURON;
        double average = (double) totalPieces / days;
        System.out.println("Total Pieces: " + totalPieces);
        System.out.printf("Total Sales: P%.2f%n", totalSales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.println("Sold-Out Days: " + soldOutDays);
        
    }
}