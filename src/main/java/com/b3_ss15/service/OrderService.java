package com.b3_ss15.service;

import com.b3_ss15.model.dto.Order;
import com.b3_ss15.repository.OrderRepository;
import org.hibernate.query.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public Page<Order> getOrderHistory(Long userId, String status, int page, String sortBy, String direction) {
        if (page < 0) page = 0;
        Sort sort;
        try {
            Sort.Direction dir = direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
            sort = Sort.by(dir, sortBy);
        } catch (Exception e) {
            sort = Sort.by(Sort.Direction.DESC, "createdAt");
        }

        Pageable pageable = PageRequest.of(page, 10, sort);
        Page<Order> orderPage;

        if (status == null || status.equalsIgnoreCase("ALL")) {
            orderPage = orderRepository.findAllByUserId(userId, pageable);
        } else {
            orderPage = orderRepository.findAllByUserIdAndStatus(userId, status, pageable);
        }

        // --- XỬ LÝ BẪY 1 (Tiếp): Số trang quá lớn ---
        if (page >= orderPage.getTotalPages() && orderPage.getTotalPages() > 0) {
            pageable = PageRequest.of(orderPage.getTotalPages() - 1, 10, sort);
            orderPage = (status == null || status.equalsIgnoreCase("ALL"))
                    ? orderRepository.findAllByUserId(userId, pageable)
                    : orderRepository.findAllByUserIdAndStatus(userId, status, pageable);
        }

        return orderPage;
    }
}
