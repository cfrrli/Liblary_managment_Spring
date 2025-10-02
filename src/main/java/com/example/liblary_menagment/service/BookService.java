package com.example.liblary_menagment.service;

import com.example.liblary_menagment.dto.BookDto;
import com.example.liblary_menagment.entity.Book;
import com.example.liblary_menagment.exception.exceptions.BookAlreadyExistsException;
import com.example.liblary_menagment.exception.exceptions.BookNotFoundException;
import com.example.liblary_menagment.exception.exceptions.NoBooksFoundException;
import com.example.liblary_menagment.mapper.BookMapper;
import com.example.liblary_menagment.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;


    public List<BookDto> getAll() throws Exception {
        List<Book> books = bookRepository.findAll();

        if (books.isEmpty()) {
            throw new NoBooksFoundException("books not found");  //NoBooksFoundException
        } else {
            List<BookDto> bookDtoList = books.stream()
                    .map(bookMapper::bookToDto).toList();
            return bookDtoList;
        }

    }


    public BookDto getById(Long id) {
        var book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("wrong id"));  //BookNotFoundException
        BookDto bookDto = bookMapper.bookToDto(book);

        return bookDto;
    }

    public void addBook(BookDto bookDto) {
        if (bookRepository.existsByTitleAndAuthor( bookDto.getTitle(), bookDto.getAuthor())) {
            throw new BookAlreadyExistsException("book already exist"); // BookAlreadyExistsException
        }

        Book book = bookMapper.dtoToBook(bookDto);
        book.setBorrowed(false);
        bookRepository.save(book);
    }

    public void uptadeBook(BookDto dto, Long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new NoBooksFoundException("wrong id"));  // NoBooksFoundException
        if (dto.getAuthor() != null) {
            book.setAuthor(dto.getAuthor());
        }
        if (dto.getTitle() != null) {
            book.setTitle(dto.getTitle());
        }

        bookRepository.save(book);
    }

    public void deleteById(Long id)  {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
        } else {
            throw new NoBooksFoundException("wrong id");  // NoBooksFoundException
        }
    }


}
