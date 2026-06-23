package com.borrowservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.borrowservice.client.BookClient;
import com.borrowservice.dto.BookResponse;
import com.borrowservice.entity.Borrow;
import com.borrowservice.repository.BorrowRepository;

@Service
public class BorrowService {

    private final BorrowRepository borrowRepository;
    private final BookClient bookClient;

    public BorrowService(BorrowRepository borrowRepository, BookClient bookClient) {
        this.borrowRepository = borrowRepository;
        this.bookClient = bookClient;
    }

    public Borrow save(Borrow borrow) {

        BookResponse book = bookClient.getBookById(borrow.getBookId());

        if (!book.isAvailable()) {
            System.out.println("Borrow failed: Book service down or book not available");
            return null;
        }

        return borrowRepository.save(borrow);
    }

    public List<Borrow> getAllBorrows() {
        return borrowRepository.findAll();
    }

    // ADD THIS METHOD HERE
    public BookResponse testFeign(Long bookId) {
        return bookClient.getBookById(bookId);
    }

}