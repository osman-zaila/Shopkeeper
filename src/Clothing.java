public class Clothing extends Shop{
    Clothing(String itemName, double price) {
        super(itemName, price);
    }

    @Override
    double CalculateTotal() {
        return price + (price * 0.05);
    }
    void print(){
        System.out.println("Clothing item =" + itemName + "Total =" +CalculateTotal());
    }

    public static void main(String[] args) {
        Grocery g=new Grocery("Rice",100);
        Electric e=new Electric("Tv",500);
        Clothing c=new Clothing("Shirt",50);
        g.print();
        e.print();
        c.print();
    }
}
