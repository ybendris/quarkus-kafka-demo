package dev.ybendris.order;

public record OrderRequest(String id, double amount) {

    public Order toOrder() {
        return new Order(id, amount);
    }
}
