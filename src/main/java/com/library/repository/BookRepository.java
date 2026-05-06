package com.library.repository;

import com.library.entity.BookRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<BookRecord, Long> {
}
