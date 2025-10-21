package be.kdg.sa.restaurantservice.domain.order;

public class Order {
    private int id;
    private String name;
    private String description;
    private double totalPrice;

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", totalPrice=" + totalPrice +
                '}';
    }
}
