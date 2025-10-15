package com.example.library2.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ReservationDto {
    private Long id;
    private LocalDate date;
    private String status;
    private Long userId;
    private Long bookId;
}
