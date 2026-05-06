package com.library.controller;

import com.library.entity.BookRecord;
import com.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/library")
public class LibraryController {

    @Autowired
    private LibraryService service;

    @PostMapping("/borrow")
    public BookRecord borrow(@RequestBody BookRecord record) {
        return service.borrowBook(record);
    }

    @PutMapping("/return/{id}")
    public BookRecord returnBook(@PathVariable Long id) {
        return service.returnBook(id);
    }

    @GetMapping("/available")
    public List<BookRecord> availableBooks() {
        return service.getAvailableBooks();
    }

    @GetMapping("/all")
    public List<BookRecord> allRecords() {
        return service.getAllRecords();
    }
}
