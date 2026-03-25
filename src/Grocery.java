public class Grocery extends Shop{
    Grocery(String itemName, double price) {
        super(itemName, price);
    }


    double CalculateTotal() {
        return price +(price*1);
    }
    void print(){
        System.out.println("Grocery Item =" + itemName + "Total =" +CalculateTotal());
    }
}
