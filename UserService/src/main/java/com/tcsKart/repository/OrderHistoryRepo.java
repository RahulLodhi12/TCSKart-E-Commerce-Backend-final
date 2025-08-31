package com.tcsKart.repository;

import com.tcsKart.bean.OrderHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderHistoryRepo extends JpaRepository<OrderHistory,Integer> {
    List<OrderHistory> findByOrdersCustomerCustomerEmail(String customerEmail);
}
