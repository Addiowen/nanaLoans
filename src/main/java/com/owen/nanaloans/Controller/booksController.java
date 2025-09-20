package com.owen.nanaloans.Controller;

import com.owen.nanaloans.Entity.books;
import com.owen.nanaloans.Repository.booksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/")
public class booksController {

    @Autowired
    private booksRepository booksRepository;

    @PostMapping("create")
    public books addBook(@RequestBody books book) {
        return booksRepository.save(book);
    }

    @GetMapping("books")
    public List<books> getBooks() {
      return booksRepository.findAll();
    }
}
