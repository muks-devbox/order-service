package com.muks.order_service.service;

import com.muks.order_service.exception.OrderNotFoundException;
import com.muks.order_service.model.Order;
import com.muks.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(String customerName, String product, int quantity){
        Order order = new Order(customerName, product, quantity);
        order.setId(UUID.randomUUID());
        order.setCreatedAt(Instant.now());

        return orderRepository.save(order);
    }

    public Order getOrder(UUID orderId){
        return orderRepository.findById(orderId).orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }
    public void deleteOrder(UUID orderId){
        if(!orderRepository.deleteById(orderId)){
            throw new OrderNotFoundException(orderId);
        }
    }
}
