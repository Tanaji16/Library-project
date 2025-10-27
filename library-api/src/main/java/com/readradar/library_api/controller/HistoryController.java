package com.readradar.library_api.controller;

import com.readradar.library_api.model.BorrowRecord;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://127.0.0.1:5500") 
public class HistoryController {

    @GetMapping("/{userId}/history")
    public List<BorrowRecord> getBorrowingHistory(@PathVariable Long userId) {
        // In a real app: This method would query the database using the userId.

        // Mock Data reflecting user activity
        return List.of(
            new BorrowRecord(
                1001L, "A Brief History of Time", "Stephen Hawking", 
                "2025-09-15", "2025-10-15", "Overdue"
            ),
            new BorrowRecord(
                1002L, "The Secret History", "Donna Tartt", 
                "2025-08-20", null, "Returned"
            ),
            new BorrowRecord(
                1003L, "Introduction to Algorithms", "Thomas Cormen", 
                "2025-10-01", "2025-11-01", "Borrowed"
            )
        );
    }

    @GetMapping("/{userId}/fines")
    public Double getUserFines(@PathVariable Long userId) {
        // Mock data for fines
        return 150.00; 
    }
}