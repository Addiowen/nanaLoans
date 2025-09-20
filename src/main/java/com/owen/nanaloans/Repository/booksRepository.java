package com.owen.nanaloans.Repository;

import com.owen.nanaloans.Entity.books;
import org.springframework.data.jpa.repository.JpaRepository;

public interface booksRepository extends JpaRepository<books, Long> {
}
