package com.example.demo.controller;

import com.example.demo.model.Inventory;
import com.example.demo.service.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/inventories")
@Validated
@Tag(name = "Inventory", description = "Inventory search operations")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {

        this.service = service;
    }

    @GetMapping("/search")
    @Operation(summary = "Search inventories", description = "All parameters are optional. Multiple filters are applied as AND conditions.")
    public ResponseEntity<Page<Inventory>> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String subcategory,
            @RequestParam(required = false) String model,
            @RequestParam(required = false) String seller,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Integer minStock,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        var pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<Inventory> result = service.search(name, category, subcategory,
                model, seller, location, minPrice, maxPrice, minStock, pageable);

        return ResponseEntity.ok(result);
    }
}
