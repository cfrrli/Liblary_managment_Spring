package com.example.liblary_menagment.controller;

import com.example.liblary_menagment.dto.BookDto;
import com.example.liblary_menagment.service.LiblaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/lib")
public class LiblaryController {
    private final LiblaryService borrowService;
    private final LiblaryService liblaryService;


    @PutMapping("/borrow/{bookId}")
    @PreAuthorize("#userId == authentication.principal.id")
    public BookDto borrow(@PathVariable Long bookId, @RequestParam(name = "userId") Long userId) {
        return borrowService.borrow(bookId, userId);
    }

    @PutMapping("/{bookId}/return")
    @PreAuthorize("#userId == authentication.principal.id")
    public BookDto returnBook(@PathVariable Long bookId, @RequestParam Long userId) throws Exception {
        return borrowService.returnBook(bookId, userId);
    }


    @GetMapping("/{id}")
    public List<BookDto> getUserBooks (@PathVariable Long id) {
return liblaryService.getUserBooks(id);
    }


}
