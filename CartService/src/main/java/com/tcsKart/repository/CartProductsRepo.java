package com.tcsKart.repository;

import com.tcsKart.bean.CartProducts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


public interface CartProductsRepo extends JpaRepository<CartProducts,Integer> {
//    List<CartProducts> findAllByCartId(int cartId);

    List<CartProducts> findByCartCartId(int cartId);

    Optional<CartProducts> findByCartCartIdAndProductProductId(int cartId, Integer productId);

    @Transactional
	void deleteByCartCartId(int cartId);
}
