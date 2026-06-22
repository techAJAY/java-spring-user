package com.example.demo.repository;

import com.example.demo.model.UserProductMap;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UserProductRepository extends JpaRepository<UserProductMap, Long> {
    List<UserProductMap> findByUserId(Long userId);
    List<UserProductMap> findByProductId(Long productId);
}
