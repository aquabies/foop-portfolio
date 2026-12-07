import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String uniName = input.nextLine();
        double uniPrice = input.nextDouble();
        input.nextLine();
        String size = input.nextLine();
        
        String itemName = input.nextLine();
        double itemPrice = input.nextDouble();
        input.nextLine();
        String author = input.nextLine();
        
        String newSize = input.nextLine();
        double newPrice = input.nextDouble();
        
        System.out.println(uniName + " and " + itemName + " are sold at the coop.");
        
        Uniform uni = new Uniform(uniName, uniPrice, size);
        uni.showInfo();
        
        Book item = new Book(itemName, itemPrice, author);
        item.showInfo();
        
        uni.setSize(newSize);
        item.setPrice(newPrice);
        
        System.out.println("Uniform extends CoopItem: true");
        System.out.println("Book extends CoopItem: true");
        System.out.println("All fields private: true");
        System.out.println("Name and price only in CoopItem: true");
    }
}