package com.borrowservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.borrowservice.dto.BookResponse;
import com.borrowservice.fallback.BookClientFallback;

@FeignClient(
    name = "BOOK-SERVICE",
    fallback = BookClientFallback.class
)
public interface BookClient { 

    @GetMapping("/books/{id}")
    BookResponse getBookById(@PathVariable("id") Long id);
}