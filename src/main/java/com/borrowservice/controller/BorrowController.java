package com.borrowservice.controller;

import org.springframework.web.bind.annotation.*;

import com.borrowservice.entity.Borrow;
import com.borrowservice.service.BorrowService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.borrowservice.dto.BookResponse;
@RestController
@RequestMapping("/borrow")
public class BorrowController {

    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @GetMapping("/test")
    public String test() {
        return "Borrow service working";
    }
    @GetMapping("/test-feign/{bookId}")
    public BookResponse testFeign(@PathVariable Long bookId) {
        return borrowService.testFeign(bookId);
    }
    @PostMapping
    public Borrow borrowBook(@RequestBody Borrow borrow) {
        return borrowService.save(borrow);
    }
}