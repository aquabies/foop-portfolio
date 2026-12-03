import java.util.Scanner;

public class Lu{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int days = input.nextInt();
        
        final int GOAL = 10000;
        int total = 0;
        int goalDays = 0;
        for (int day = 1; day <= days; day++){
            int steps = input.nextInt();
            System.out.println("Day " + day + ": " + steps + " steps");
            total += steps;
            
            if (steps >= GOAL){
                goalDays++;
            }
        }
        
        double average = (double) total / days;
        System.out.println("Total Steps: " + total);
        System.out.printf("Average Steps: %.2f%n", average);
        System.out.println("Days Goal Reached: " + goalDays);
        
        input.close();
    }
}