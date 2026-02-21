package prototype;

import java.util.ArrayList;
import java.util.List;

public class Order implements Cloneable {

    private List<Product> products = new ArrayList<>();
    private Discount discount;
    private double deliveryCost;
    private String paymentMethod;

    public void addProduct(Product product) {
        products.add(product);
    }

    public void setDiscount(Discount discount) {
        this.discount = discount;
    }

    public void setDeliveryCost(double deliveryCost) {
        this.deliveryCost = deliveryCost;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public Order clone() {
        Order copy = new Order();
        for (Product p : products) {
            copy.addProduct(p.clone());
        }
        copy.setDiscount(discount.clone());
        copy.setDeliveryCost(deliveryCost);
        copy.setPaymentMethod(paymentMethod);
        return copy;
    }

    public void show() {
        System.out.println("Order:");
        products.forEach(System.out::println);
        System.out.println("Payment: " + paymentMethod);
        System.out.println("Delivery: " + deliveryCost);
    }
}