package com.muks.order_service.repository;

import com.muks.order_service.model.Order;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class OrderRepository {

    private final Map<UUID, Order> orders = new ConcurrentHashMap<>();

    public Order save(Order order){
        orders.put(order.getId(), order);
        return order;
    }

    public Optional<Order> findById(UUID orderId){
        return Optional.ofNullable(orders.get(orderId));
    }

    public List<Order> findAll(){
        return new ArrayList<>(orders.values());
    }

    public boolean deleteById(UUID orderId){
       return orders.remove(orderId) != null;
    }


}
