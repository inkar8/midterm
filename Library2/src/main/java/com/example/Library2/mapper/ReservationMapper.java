package com.example.library2.mapper;

import com.example.library2.dto.ReservationDto;
import com.example.library2.entity.Reservation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReservationMapper {
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "book.id", target = "bookId")
    ReservationDto toDto(Reservation reservation);

    @Mapping(source = "userId", target = "user.id")
    @Mapping(source = "bookId", target = "book.id")
    Reservation toEntity(ReservationDto dto);
}
