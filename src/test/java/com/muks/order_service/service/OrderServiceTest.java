package com.muks.order_service.service;

import com.muks.order_service.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    OrderRepository orderRepository;

    //Create this object and inject the fields annotated with @Mock into it (i.e. repository).
    @InjectMocks
    OrderService orderService;


}
