package com.example.demo;

import com.example.demo.model.Inventory;
import com.example.demo.repository.InventoryRepository;
import com.example.demo.service.InventoryService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock
    private InventoryRepository repo;

    @InjectMocks
    private InventoryService service;

    @Test
    void searchReturnsMatchingInventories() {
        Inventory item = new Inventory();
        item.setName("Samsung Galaxy S23");
        item.setCategory("Electronics");

        Pageable pageable = PageRequest.of(0, 10);
        Page<Inventory> mockPage = new PageImpl<>(List.of(item));

        when(repo.findAll(any(Specification.class), any(Pageable.class))).thenReturn(mockPage);

        Page<Inventory> result = service.search("Samsung", "Electronics", null,
                null, null, null, null, null, null, pageable);

        assertEquals(1, result.getTotalElements());
        assertEquals("Samsung Galaxy S23", result.getContent().get(0).getName());
    }

    @Test
    void searchWithNoParamsReturnsAll() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Inventory> mockPage = new PageImpl<>(List.of(new Inventory(), new Inventory()));

        when(repo.findAll(any(Specification.class), any(Pageable.class))).thenReturn(mockPage);

        Page<Inventory> result = service.search(null, null, null,
                null, null, null, null, null, null, pageable);

        assertEquals(2, result.getTotalElements());
    }

    @Test
    void searchWithPriceRangeFiltersCorrectly() {
        Inventory item = new Inventory();
        item.setPrice(new BigDecimal("29990"));

        Pageable pageable = PageRequest.of(0, 10);
        when(repo.findAll(any(Specification.class), any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(item)));

        Page<Inventory> result = service.search(null, null, null, null, null, null,
                new BigDecimal("10000"), new BigDecimal("50000"), null, pageable);

        assertEquals(1, result.getTotalElements());
        assertTrue(result.getContent().get(0).getPrice().compareTo(new BigDecimal("10000")) >= 0);
    }
}
