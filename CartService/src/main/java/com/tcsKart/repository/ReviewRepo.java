package com.tcsKart.repository;

import com.tcsKart.bean.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepo extends JpaRepository<Review,Integer> {

}
