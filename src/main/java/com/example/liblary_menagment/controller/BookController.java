package com.example.liblary_menagment.controller;

import com.example.liblary_menagment.dto.BookDto;
import com.example.liblary_menagment.validation.OnCreate;
import com.example.liblary_menagment.validation.OnUptade;
import com.example.liblary_menagment.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/book")
@Validated
public class BookController {
    private final BookService bookService;

    @GetMapping
    public List<BookDto> getAll() throws Exception {
        return bookService.getAll();
    }

    @GetMapping("/{id}")
    public BookDto getById(@PathVariable Long id) {
        return bookService.getById(id);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public void addBook(@RequestBody @Validated(OnCreate.class) BookDto bookDto) {
        bookService.addBook(bookDto);
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void uptadeBook(@RequestBody @Validated(OnUptade.class) BookDto dto, @PathVariable Long id) {
        bookService.uptadeBook(dto, id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteById(@PathVariable Long id) throws Exception {
        bookService.deleteById(id);
    }
}
