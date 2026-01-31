package com.ecommerce.orderservice.service;

import com.ecommerce.orderservice.model.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    public List<Order> getAllOrders(){
        List<Order> orderList = new ArrayList<>();
        Order  order = new Order();
        String orderId = UUID.randomUUID().toString();
        order.setOrderId(orderId);
        order.setOrderName("Test");
        order.setQty(10);
        order.setPrice(10000);
        orderList.add(order);
        return orderList;
    }
}
