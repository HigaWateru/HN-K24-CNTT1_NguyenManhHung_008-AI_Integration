package org.example.hackathon_de08.controller;

import org.example.hackathon_de08.model.entity.Cake;
import org.example.hackathon_de08.repository.CakeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/cakes")
public class CakeController {

    private final CakeRepository cakeRepository;

    public CakeController(CakeRepository cakeRepository) {
        this.cakeRepository = cakeRepository;
    }

    @GetMapping
    public List<Cake> getAllCakes() {
        return cakeRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cake> getCakeById(@PathVariable Long id) {
        Cake cake = cakeRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Không tìm thấy sản phẩm"));
        return ResponseEntity.ok(cake);
    }
}
