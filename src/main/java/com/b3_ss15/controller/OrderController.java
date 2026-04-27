package com.b3_ss15.controller;

import com.b3_ss15.model.dto.Order;
import com.b3_ss15.service.OrderService;
import org.hibernate.query.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/history")
    public String viewHistory(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "ALL") String status,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction,
            Model model) {

        Long userId = 1L;

        try {
            Page<Order> orderPage = orderService.getOrderHistory(userId, status, page, sortBy, direction);

            model.addAttribute("orderPage", orderPage);
            model.addAttribute("currentStatus", status);
            model.addAttribute("currentSort", sortBy);
            model.addAttribute("currentDir", direction);

            return "order-history";
        } catch (Exception e) {
            return "redirect:/orders/history?page=0";
        }
    }
}