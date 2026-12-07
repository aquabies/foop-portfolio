public class CoopItem{
    private String name;
    private double price;
    
    public CoopItem(String name, double price){
        this.name = name;
        this.price = price;
    }
    
    public void showInfo(){
        System.out.printf("%nItem: %s%nPrice: P%.2f%n", name, price);
    }
    
    public void setPrice(double newPrice){
        if (newPrice > 0){
            price = newPrice;
        }
    }
    
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }
}
