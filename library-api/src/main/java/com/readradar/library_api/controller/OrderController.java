package com.readradar.library_api.controller;

import com.readradar.library_api.model.OrderRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://127.0.0.1:5500") 
public class OrderController {

    @PostMapping
    public ResponseEntity<Map<String, String>> placeOrder(@RequestBody OrderRequest request) {
        
        // Input Validation (Basic check)
        if (request.getCart() == null || request.getCart().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Cart is empty."));
        }
        
        // The backend logic is currently simulated.
        
        // Success Response (Matches the expected frontend response format)
        return ResponseEntity.ok(
            Map.of(
                "orderId", "RR" + System.currentTimeMillis() % 100000,
                "status", "DELIVERED",
                "message", "Order placed and fulfilled successfully!"
            )
        );
    }
}