package com.example.demo.service;

import com.example.demo.model.Inventory;
import com.example.demo.repository.InventoryRepository;
import com.example.demo.repository.InventorySpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class InventoryService {

    private final InventoryRepository repo;

    public InventoryService(InventoryRepository repo) {
        this.repo = repo;
    }

    public Page<Inventory> search(String name, String category, String subcategory,
                                   String model, String seller, String location,
                                   BigDecimal minPrice, BigDecimal maxPrice,
                                   Integer minStock, Pageable pageable) {

        var spec = InventorySpecification.filter(
                name, category, subcategory, model, seller, location, minPrice, maxPrice, minStock);

        return repo.findAll(spec, pageable);
    }
}
