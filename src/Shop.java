public class Shop {
    String itemName;
    double price;
    Shop(String itemName,double price){
        this.itemName=itemName;
        this.price=price;
    }
    double CalculateTotal(){
        return price;
    }
}



