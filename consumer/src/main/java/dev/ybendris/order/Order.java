package dev.ybendris.order;

public class Order {

    public String id;
    public double amount;

    public Order(String id, double amount) {
        this.id = id;
        this.amount = amount;
    }

    public Order() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
