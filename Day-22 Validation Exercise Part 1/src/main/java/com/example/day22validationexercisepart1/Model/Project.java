package com.example.day22validationexercisepart1.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Project {

    @NotNull
    @Min(3)
    private int id;
    @NotEmpty(message = "Title shouldn't be empty")
    @Size(min = 9, message = "Should be more than 8")
    private String title;
    @NotEmpty(message = "description shouldn't be empty")
    @Size(min = 16, message = "Should be more than 15")
    private String description;
    @NotNull
    @Pattern(regexp = "^(Not started|in progress|Completed)")  //^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@#$%^&+=]).{8,}$
    private boolean status;
    @NotEmpty(message = "Company name shouldn't be empty")
    @Size(min = 7, message = "Should be more than 6")
    private String companyName;
}
