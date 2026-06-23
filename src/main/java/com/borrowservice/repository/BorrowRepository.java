package com.borrowservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.borrowservice.entity.Borrow;

public interface BorrowRepository extends JpaRepository<Borrow, Long> {

}