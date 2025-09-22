package co.vinni.kafka.SBConsumidor.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class Order {
    private String id;
    private String customerName;
    private List<String> items;
    private BigDecimal total;
    private Instant createdAt;

    // Constructor vacío (necesario para deserialización JSON)
    public Order() {}

    // Constructor para crear pedidos
    public Order(String customerName, List<String> items, BigDecimal total) {
        this.id = UUID.randomUUID().toString();
        this.customerName = customerName;
        this.items = items;
        this.total = total;
        this.createdAt = Instant.now();
    }

    // Getters y Setters
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<String> getItems() {
        return items;
    }
    public void setItems(List<String> items) {
        this.items = items;
    }

    public BigDecimal getTotal() {
        return total;
    }
    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id='" + id + '\'' +
                ", customerName='" + customerName + '\'' +
                ", items=" + items +
                ", total=" + total +
                ", createdAt=" + createdAt +
                '}';
    }
}