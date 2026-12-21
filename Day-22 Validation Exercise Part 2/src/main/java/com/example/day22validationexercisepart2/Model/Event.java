package com.example.day22validationexercisepart2.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Event {

    @NotNull
    @Min(3)
    private int id;
    @NotEmpty(message = "description shouldn't be empty")
    @Size(min = 16)
    private String description;
    @NotNull
    @Positive
    @Min(26)
    private int capacity;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime startDate;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime endDate;
}
