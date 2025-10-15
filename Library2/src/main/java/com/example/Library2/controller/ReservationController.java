package com.example.library2.controller;

import com.example.library2.dto.ReservationDto;
import com.example.library2.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService reservationService;

    @GetMapping
    public List<ReservationDto> getAll() {
        return reservationService.getAll();
    }

    @PostMapping
    public ReservationDto create(@RequestBody ReservationDto dto) {
        return reservationService.create(dto);
    }
    @PutMapping("/{id}")
    public ReservationDto update(@PathVariable Long id, @RequestBody ReservationDto dto) {
        return reservationService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        reservationService.delete(id);
        return "Reservation deleted successfully";
    }
}
