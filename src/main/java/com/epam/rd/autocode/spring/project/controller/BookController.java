package com.epam.rd.autocode.spring.project.controller;

import com.epam.rd.autocode.spring.project.dto.BookDTO;
import com.epam.rd.autocode.spring.project.service.BookService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<BookDTO> getAll() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{name}")
    public BookDTO getByName(@PathVariable String name) {
        return bookService.getBookByName(name);
    }

    @PostMapping
    public BookDTO add(@Valid @RequestBody BookDTO dto) {
        return bookService.addBook(dto);
    }

    @PutMapping("/{name}")
    public BookDTO update(@PathVariable String name,
                          @Valid @RequestBody BookDTO dto) {
        return bookService.updateBookByName(name, dto);
    }

    @DeleteMapping("/{name}")
    public void delete(@PathVariable String name) {
        bookService.deleteBookByName(name);
    }
}
