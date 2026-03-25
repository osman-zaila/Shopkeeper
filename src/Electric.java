public class Electric extends Shop {
    Electric(String itemName, double price) {
        super(itemName, price);
    }

    @Override
    double CalculateTotal() {
        return price  +(price *0.2);
    }
    void print(){
        System.out.println("Electronic item =" + itemName + "Total" +CalculateTotal());
    }
}
