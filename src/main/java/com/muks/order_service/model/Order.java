package com.muks.order_service.model;
import java.time.Instant;
import java.util.UUID;

public class Order {

    private UUID id;
    private String customerName;
    private String product;
    private int quantity;
    private OrderStatus status;
    private Instant createdAt; 

    public Order(){}

    public Order(String customerName, String product, int quantity){
        this.customerName = customerName;
        this.product = product;
        this.quantity = quantity;
        this.status = OrderStatus.CREATED;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
