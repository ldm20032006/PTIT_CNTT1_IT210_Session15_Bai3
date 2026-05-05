package com.example.bai3.controller;

import com.example.bai3.model.Order;
import com.example.bai3.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/orders")
    public String listOrders(
            Model model,
            @RequestParam(value = "status", defaultValue = "all") String status,
            @RequestParam(value = "page", defaultValue = "1") Integer page
    ) {
        // Kiểm tra tra số trang
        if (page <= 0) {
            return "redirect:/orders?page=1&status=" + status;
        }
        Page<Order> orders = orderService.findByStatus(status, page - 1, 2);
        model.addAttribute("orders", orders.getContent());
        model.addAttribute("totalPages", orders.getTotalPages());
        if (page > orders.getTotalPages()) {
            return "redirect:/orders?page=1&status=" + status;
        }
        model.addAttribute("currentPage", page);
        model.addAttribute("status", status);
        return "orders";
    }
}
