package com.example.library2.mapper;

import com.example.library2.dto.BookDto;
import com.example.library2.entity.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookDto toDto(Book book);
    Book toEntity(BookDto dto);
}
