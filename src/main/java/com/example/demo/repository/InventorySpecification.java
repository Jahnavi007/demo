package com.example.demo.repository;

import com.example.demo.model.Inventory;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class InventorySpecification {

    public static Specification<Inventory> filter(
            String name, String category, String subcategory,
            String model, String seller, String location,
            BigDecimal minPrice, BigDecimal maxPrice, Integer minStock) {

        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (name != null && !name.isBlank())
                predicates.add(cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));

            if (category != null && !category.isBlank())
                predicates.add(cb.equal(cb.lower(root.get("category")), category.toLowerCase()));

            if (subcategory != null && !subcategory.isBlank())
                predicates.add(cb.equal(cb.lower(root.get("subcategory")), subcategory.toLowerCase()));

            if (model != null && !model.isBlank())
                predicates.add(cb.equal(cb.lower(root.get("model")), model.toLowerCase()));

            if (seller != null && !seller.isBlank())
                predicates.add(cb.equal(cb.lower(root.get("seller")), seller.toLowerCase()));

            if (location != null && !location.isBlank())
                predicates.add(cb.equal(cb.lower(root.get("location")), location.toLowerCase()));

            if (minPrice != null)
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), minPrice));

            if (maxPrice != null)
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), maxPrice));

            if (minStock != null)
                predicates.add(cb.greaterThanOrEqualTo(root.get("stock"), minStock));

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
