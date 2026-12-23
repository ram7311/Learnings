package com.ecom.ecom_backend.controller;

import com.ecom.ecom_backend.dto.CartProduct;
import com.ecom.ecom_backend.entity.Cart;
import com.ecom.ecom_backend.entity.Order;
import com.ecom.ecom_backend.repository.OrderRepository;
import com.ecom.ecom_backend.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @PostMapping
    public Order placeOrder(@RequestBody Order order) {

        return orderRepository.save(order);
    }

    @GetMapping
    public List<Order> placeOrder() {

        return orderRepository.findAll();
    }


}