package com.example.liblary_menagment.repository;

import com.example.liblary_menagment.dto.BookDto;
import com.example.liblary_menagment.entity.Book;
import jdk.dynalink.linker.LinkerServices;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    boolean existsById(Long id);

    boolean existsByIdAndUserId(Long id, Long userId);

    boolean existsByTitleAndAuthor(String title, String author);

    List<Book> findAllByUserId(Long userId);
}
