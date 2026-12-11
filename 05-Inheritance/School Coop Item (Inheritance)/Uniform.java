public class Uniform extends CoopItem{
    private String size;
    
    public Uniform(String name, double price, String size){
        super(name, price);
        this.size = size;
    }
    
    @Override
    public void showInfo(){
        super.showInfo();
        System.out.printf("Size: %s", size);
    }
    
    public void setSize(String newSize){
        switch (newSize){
            case "S":
            case "M":
            case "L":
            case "XL":
                size = newSize;
                break;
            default:
            System.out.printf("%nInvalid size: %s. Only S, M, L, or XL is allowed.%n", newSize);
        }
    }
    
    public String getSize(){
        return size;
    }
}