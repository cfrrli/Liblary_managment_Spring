package com.example.liblary_menagment.mapper;

import com.example.liblary_menagment.dto.BookDto;
import com.example.liblary_menagment.entity.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {

    BookDto bookToDto(Book book);

    Book dtoToBook(BookDto dto);


}
