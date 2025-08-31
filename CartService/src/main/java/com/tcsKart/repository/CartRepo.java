package com.tcsKart.repository;

import com.tcsKart.bean.Cart;
import com.tcsKart.bean.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface CartRepo extends JpaRepository<Cart,Integer> {
    Optional<Cart> findByCustomer(Customer customer);

    Optional<Cart> findByCustomerCustomerEmail(String customerEmail);
    
    @Modifying
    @Transactional
    @Query(value = "DELETE FROM cart WHERE cart_id = :cartId", nativeQuery = true)
    void deleteById(int cartId);
}
