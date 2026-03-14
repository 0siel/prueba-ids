package com.example.demo.controller;

import com.example.demo.model.Stock;
import com.example.demo.service.StockService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock")
public class StockController {


    private final StockService service;


    public StockController(StockService service) {
        this.service = service;
    }

    // Endpoint para ver todo el stock
    @GetMapping
    public ResponseEntity<List<Stock>> getAll() {
        return ResponseEntity.ok(service.getAllStock());
    }

    // Endpoint para compras (Restock)
    @PostMapping("/{productId}/purchase")
    public ResponseEntity<Stock> purchase(@PathVariable String productId, @RequestParam Integer quantity) {
        return ResponseEntity.ok(service.processPurchase(productId, quantity));
    }


    @PostMapping("/{productId}/sale")
    public ResponseEntity<Stock> sale(@PathVariable String productId, @RequestParam Integer quantity) {
        try {
            return ResponseEntity.ok(service.processSale(productId, quantity));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // Endpoint para crear productos nuevos
    @PostMapping
    public ResponseEntity<Stock> createProduct(@RequestBody Stock stock) {
        try {
            Stock createdStock = service.createProduct(stock);
            return new ResponseEntity<>(createdStock, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            System.err.println("Error al crear producto: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }
}