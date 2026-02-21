package prototype;

public class PrototypeTest {

    public static void main(String[] args) {

        Order original = new Order();
        original.addProduct(new Product("Laptop", 1000, 1));
        original.setDiscount(new Discount("Sale", 10));
        original.setDeliveryCost(20);
        original.setPaymentMethod("Card");

        Order copy = original.clone();

        original.show();
        System.out.println("---- CLONE ----");
        copy.show();
    }
}
