package com.ecom.ecom_backend.repository;

import com.ecom.ecom_backend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
