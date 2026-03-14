package com.example.demo.service;

import com.example.demo.model.Stock;
import com.example.demo.repository.StockRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StockService {

    private final StockRepository repository;

    // Inyección por constructor (Excelente práctica)
    public StockService(StockRepository repository){
        this.repository = repository;
    }

    // Nuevo: Para que el GET del controlador funcione
    public List<Stock> getAllStock() {
        return repository.findAll();
    }

    @Transactional
    public Stock processPurchase(String productId, Integer quantity) {
        Stock stock = repository.findByProductId(productId)
                .orElseThrow(() -> new RuntimeException("Product ID " + productId + " not found."));

        stock.setQuantity(stock.getQuantity() + quantity);
        return repository.save(stock);
    }

    @Transactional
    public Stock processSale(String productId, Integer quantity) {
        Stock stock = repository.findByProductId(productId)
                .orElseThrow(() -> new RuntimeException("Product ID " + productId + " not found."));

        if (stock.getQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock! Available: " + stock.getQuantity());
        }

        stock.setQuantity(stock.getQuantity() - quantity);
        return repository.save(stock);
    }

    public Stock createProduct(Stock stock) {
        if (repository.findByProductId(stock.getProductId()).isPresent()) {
            throw new RuntimeException("Product ID already exists");
        }
        return repository.save(stock);
    }
}