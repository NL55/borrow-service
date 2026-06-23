package com.borrowservice.fallback;

import org.springframework.stereotype.Component;

import com.borrowservice.client.BookClient;
import com.borrowservice.dto.BookResponse;

@Component
public class BookClientFallback implements BookClient {

    @Override
    public BookResponse getBookById(Long id) {

        BookResponse book = new BookResponse();

        book.setId(id);
        book.setTitle("Book Service is currently unavailable");
        book.setAvailable(false);

        return book;
    }
}