package com.epam.rd.autocode.spring.project.service.impl;

import com.epam.rd.autocode.spring.project.dto.BookDTO;
import com.epam.rd.autocode.spring.project.exception.AlreadyExistException;
import com.epam.rd.autocode.spring.project.exception.NotFoundException;
import com.epam.rd.autocode.spring.project.model.Book;
import com.epam.rd.autocode.spring.project.repo.BookRepository;
import com.epam.rd.autocode.spring.project.service.BookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<BookDTO> getAllBooks() {
        log.info("Fetching all books");

        return bookRepository.findAll()
                .stream()
                .map(book -> modelMapper.map(book, BookDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public BookDTO getBookByName(String name) {
        log.info("Fetching book by name: {}", name);

        Book book = bookRepository.findByName(name)
                .orElseThrow(NotFoundException::new);

        return modelMapper.map(book, BookDTO.class);
    }

    @Override
    public BookDTO updateBookByName(String name, BookDTO bookDTO) {
        log.info("Updating book: {}", name);

        Book book = bookRepository.findByName(name)
                .orElseThrow(NotFoundException::new);

        modelMapper.map(bookDTO, book);
        bookRepository.save(book);

        return modelMapper.map(book, BookDTO.class);
    }

    @Override
    public void deleteBookByName(String name) {
        log.info("Deleting book: {}", name);

        Book book = bookRepository.findByName(name)
                .orElseThrow(NotFoundException::new);

        bookRepository.delete(book);
    }

    @Override
    public BookDTO addBook(BookDTO bookDTO) {
        log.info("Adding new book: {}", bookDTO.getName());

        if (bookRepository.findByName(bookDTO.getName()).isPresent()) {
            throw new AlreadyExistException();
        }

        Book book = modelMapper.map(bookDTO, Book.class);
        bookRepository.save(book);

        return modelMapper.map(book, BookDTO.class);
    }
}
