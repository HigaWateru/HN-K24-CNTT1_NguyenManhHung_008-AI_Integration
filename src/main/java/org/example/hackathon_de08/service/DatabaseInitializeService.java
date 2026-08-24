package org.example.hackathon_de08.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.hackathon_de08.model.entity.*;
import org.example.hackathon_de08.repository.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DatabaseInitializeService {

    private final CakeTypeRepository cakeTypeRepository;
    private final CakeRepository cakeRepository;
    private final CustomerRepository customerRepository;

    @PostConstruct
    public void initializeDatabase() {
        if (cakeTypeRepository.count() == 0) {
            System.out.println("Initializing generic data for De08...");
            CakeType c1 = cakeTypeRepository.save(new CakeType(null, "Type A", "Description A"));
            CakeType c2 = cakeTypeRepository.save(new CakeType(null, "Type B", "Description B"));
            
            cakeRepository.saveAll(List.of(
                new Cake(null, "Item 1", "Desc 1", new BigDecimal("100000"), 50, null, c1),
                new Cake(null, "Item 2", "Desc 2", new BigDecimal("200000"), 30, null, c2)
            ));
            
            customerRepository.saveAll(List.of(
                new Customer(null, "User A", "0901234567", "a@example.com", "Address A"),
                new Customer(null, "User B", "0912345678", "b@example.com", "Address B")
            ));
        }
        log.info("Database initialization complete.");
    }
}
