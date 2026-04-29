package com.example.grocery.controller;

import com.example.grocery.model.GroceryItem;
import com.example.grocery.service.GroceryItemService;
import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class GroceryItemController {
    @Autowired
    private GroceryItemService service;

    @GetMapping
    public List<GroceryItem> getAll() {
        return service.getAll();
    }

    @PostMapping
    public GroceryItem create(@RequestBody GroceryItem item) {
        return service.save(item);
    }
}
