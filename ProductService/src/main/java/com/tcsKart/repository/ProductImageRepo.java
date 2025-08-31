package com.tcsKart.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcsKart.bean.ProductImage;

public interface ProductImageRepo extends JpaRepository<ProductImage, Integer> {

	List<ProductImage> findByProductProductId(Integer productId);

}
