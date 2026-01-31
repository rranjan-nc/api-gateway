package com.ecommerce.orderservice.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private String orderId;
    private String orderName;
    private double price;
    private int qty;
}
