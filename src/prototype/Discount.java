package prototype;

public class Discount implements Cloneable {
    private String type;
    private double value;

    public Discount(String type, double value) {
        this.type = type;
        this.value = value;
    }

    @Override
    public Discount clone() {
        return new Discount(type, value);
    }
}