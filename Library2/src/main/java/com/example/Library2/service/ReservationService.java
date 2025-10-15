package com.example.library2.service;

import com.example.library2.dto.ReservationDto;
import com.example.library2.entity.Book;
import com.example.library2.entity.Reservation;
import com.example.library2.entity.User;
import com.example.library2.mapper.ReservationMapper;
import com.example.library2.repository.BookRepository;
import com.example.library2.repository.ReservationRepository;
import com.example.library2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public List<ReservationDto> getAll() {
        return reservationRepository.findAll().stream()
                .map(reservationMapper::toDto)
                .toList();
    }

    public ReservationDto getById(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found with id: " + id));
        return reservationMapper.toDto(reservation);
    }

    public ReservationDto create(ReservationDto dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + dto.getUserId()));

        Book book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + dto.getBookId()));

        Reservation reservation = reservationMapper.toEntity(dto);
        reservation.setUser(user);
        reservation.setBook(book);

        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    public ReservationDto update(Long id, ReservationDto dto) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found with id: " + id));

        reservation.setDate(dto.getDate());
        reservation.setStatus(dto.getStatus());

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + dto.getUserId()));

        Book book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + dto.getBookId()));

        reservation.setUser(user);
        reservation.setBook(book);

        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    public void delete(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new RuntimeException("Reservation not found with id: " + id);
        }
        reservationRepository.deleteById(id);
    }
}
