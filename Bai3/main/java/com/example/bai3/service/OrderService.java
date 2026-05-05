package com.example.bai3.service;

import com.example.bai3.model.Order;
import com.example.bai3.repository.OrderRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Page<Order> findByStatus(String status, Integer page, Integer perPage) throws RuntimeException {
        Pageable pageable;
        pageable = PageRequest.of(page, perPage);
        // Kiểm tra status
        if (status.equals("all")) {
            return orderRepository.findAll(pageable);
        }
        if (!status.equals("pending") && !status.equals("processing") && !status.equals("cancelled") && !status.equals("completed")) {
            return orderRepository.findAll(pageable);
        }
        return orderRepository.findByStatus(status, pageable);
    }
}
