package com.example.grocery.service;

import com.example.grocery.exception.ResourceNotFoundException;
import com.example.grocery.model.Order;
import com.example.grocery.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository repo;

    public List<Order> getAll() {
        return repo.findAll();
    }

    public Order getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
    }

    public Order save(Order order) {
        return repo.save(order);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }


}
