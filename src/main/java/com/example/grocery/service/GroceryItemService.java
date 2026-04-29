package com.example.grocery.service;

import com.example.grocery.model.GroceryItem;
import com.example.grocery.repository.GroceryItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroceryItemService {
    @Autowired
    private GroceryItemRepository repo;

    public List<GroceryItem> getAll() {
        return repo.findAll();
    }

    public GroceryItem save(GroceryItem item) {
        return repo.save(item);
    }

}
