package com.example.library2.mapper;

import com.example.library2.dto.ReservationDto;
import com.example.library2.entity.Book;
import com.example.library2.entity.Reservation;
import com.example.library2.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-12T23:48:56+0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.14.3.jar, environment: Java 17.0.14 (Amazon.com Inc.)"
)
@Component
public class ReservationMapperImpl implements ReservationMapper {

    @Override
    public ReservationDto toDto(Reservation reservation) {
        if ( reservation == null ) {
            return null;
        }

        ReservationDto reservationDto = new ReservationDto();

        reservationDto.setUserId( reservationUserId( reservation ) );
        reservationDto.setBookId( reservationBookId( reservation ) );
        reservationDto.setId( reservation.getId() );
        reservationDto.setDate( reservation.getDate() );
        reservationDto.setStatus( reservation.getStatus() );

        return reservationDto;
    }

    @Override
    public Reservation toEntity(ReservationDto dto) {
        if ( dto == null ) {
            return null;
        }

        Reservation.ReservationBuilder reservation = Reservation.builder();

        reservation.user( reservationDtoToUser( dto ) );
        reservation.book( reservationDtoToBook( dto ) );
        reservation.id( dto.getId() );
        reservation.date( dto.getDate() );
        reservation.status( dto.getStatus() );

        return reservation.build();
    }

    private Long reservationUserId(Reservation reservation) {
        if ( reservation == null ) {
            return null;
        }
        User user = reservation.getUser();
        if ( user == null ) {
            return null;
        }
        Long id = user.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long reservationBookId(Reservation reservation) {
        if ( reservation == null ) {
            return null;
        }
        Book book = reservation.getBook();
        if ( book == null ) {
            return null;
        }
        Long id = book.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected User reservationDtoToUser(ReservationDto reservationDto) {
        if ( reservationDto == null ) {
            return null;
        }

        User.UserBuilder user = User.builder();

        user.id( reservationDto.getUserId() );

        return user.build();
    }

    protected Book reservationDtoToBook(ReservationDto reservationDto) {
        if ( reservationDto == null ) {
            return null;
        }

        Book.BookBuilder book = Book.builder();

        book.id( reservationDto.getBookId() );

        return book.build();
    }
}
