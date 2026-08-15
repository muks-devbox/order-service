package com.muks.order_service.controller;

import com.muks.order_service.dto.CreateOrderRequest;
import com.muks.order_service.model.Order;
import com.muks.order_service.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;


    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@Valid @RequestBody CreateOrderRequest order){
        Order createdOrder = orderService.createOrder(
                order.customerName(),
                order.product(),
                order.quantity()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdOrder);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrderById(@PathVariable UUID orderId){


        Order order =  orderService.getOrder(orderId);
        return ResponseEntity.status(HttpStatus.OK).body(order);
    }

    @GetMapping
    public List<Order> getAllOrders(){
        return orderService.getAllOrders();
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> deleteOrderById(@PathVariable UUID orderId){
        orderService.deleteOrder(orderId);
        return ResponseEntity.noContent().build();
    }
}
