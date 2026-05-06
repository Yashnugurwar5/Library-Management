package com.library.service;

import com.library.entity.BookRecord;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LibraryService {

    @Autowired
    private BookRepository repository;

    public BookRecord borrowBook(BookRecord record) {
        record.setBorrowDate(LocalDateTime.now());
        record.setReturned(false);
        return repository.save(record);
    }

    public BookRecord returnBook(Long id) {
        BookRecord record = repository.findById(id).orElseThrow();
        record.setReturned(true);
        record.setReturnDate(LocalDateTime.now());
        return repository.save(record);
    }

    public List<BookRecord> getAvailableBooks() {
        return repository.findAll().stream()
                .filter(r -> !r.isReturned())
                .toList();
    }

    public List<BookRecord> getAllRecords() {
        return repository.findAll();
    }
}
