package com.b3_ss15.repository;

import com.b3_ss15.model.dto.Order;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    Page<Order> findAllByUserIdAndStatus(Long userId, String status, Pageable pageable);
    Page<Order> findAllByUserId(Long userId, Pageable pageable);
}
