package com.example.liblary_menagment.service;

import com.example.liblary_menagment.dto.BookDto;
import com.example.liblary_menagment.entity.Book;
import com.example.liblary_menagment.entity.User;
import com.example.liblary_menagment.exception.exceptions.*;
import com.example.liblary_menagment.mapper.BookMapper;
import com.example.liblary_menagment.repository.BookRepository;
import com.example.liblary_menagment.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class LiblaryService {
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final BookMapper bookMapper;


    public BookDto borrow(Long bookId, Long userId) {
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new BookNotFoundException("book not found"));
        User user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("user not found"));

        if (book.isBorrowed()) {
            throw new BookAlreadyBorrowedException("book already borrowed");  // BookAlreadyBorrowedException
        }

        book.setBorrowed(true);
        book.setUser(user);

        bookRepository.save(book);
        BookDto dto = bookMapper.bookToDto(book);

        System.out.println(user);

        return dto;
    }

    public BookDto returnBook(Long bookId, Long userId) {
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new BookNotFoundException("book not found"));

        if (!book.isBorrowed()) {
            throw new BookNotBorrowedException("book not borrowed"); //kitab goturulmeyib   BookNotBorrowedException
        } else if (!bookRepository.existsByIdAndUserId(bookId, userId)) {
            throw new BookNotOwnedByUserException("you are not own"); // kitab sende deyil   BookNotOwnedByUserException
        } else {
            book.setBorrowed(false);
            book.setUser(null);
            bookRepository.save(book);
            BookDto dto = bookMapper.bookToDto(book);
            return dto;
        }

    }


    public List<BookDto> getUserBooks(Long id) {
        List <Book> books = bookRepository.findAllByUserId(id);
        if (books.isEmpty()) {
            throw new NoBooksFoundException("books not found for id: " + id);  //NoBooksFoundException
        }

        List<BookDto> bookDtoList = books.stream().map(bookMapper::bookToDto).toList();
        return bookDtoList;
    }
}
