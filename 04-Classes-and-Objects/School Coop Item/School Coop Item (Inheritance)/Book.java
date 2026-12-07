public class Book extends CoopItem{
    private String author;
    
    public Book(String name, double price, String author){
        super(name, price);
        this.author = author;
    }
    
    @Override
    public void showInfo(){
        super.showInfo();
        System.out.printf("Author: %s%n", author);
    }
    
    @Override
    public void setPrice(double newPrice){
        super.setPrice(newPrice);
        System.out.printf("Book price is now: P%.2f%n", getPrice());
    }
    
    public String getAuthor(){
        return author;
    }
}