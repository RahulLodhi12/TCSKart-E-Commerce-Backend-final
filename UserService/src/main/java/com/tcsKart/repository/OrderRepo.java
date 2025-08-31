package com.tcsKart.repository;

import com.tcsKart.bean.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepo extends JpaRepository<Orders,Integer> {
    List<Orders> findByCustomerCustomerEmail(String customerEmail);
}
