package com.tcsKart.repository;

import com.tcsKart.bean.OrderProducts;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderProductsRepo extends JpaRepository<OrderProducts,Integer> {

    List<OrderProducts> findByOrders_OrderId(Integer orderId);
}
