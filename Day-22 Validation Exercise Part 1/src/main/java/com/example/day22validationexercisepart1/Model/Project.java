package com.example.day22validationexercisepart1.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Project {

    @NotEmpty(message = "ID shouldn't be empty")
    @Size(min = 3, message = "ID should be more than 2 characters")
    private String id;
    @NotEmpty(message = "Title shouldn't be empty")
    @Size(min = 9, message = "Should be more than 8")
    private String title;
    @NotEmpty(message = "description shouldn't be empty")
    @Size(min = 16, message = "Should be more than 15")
    private String description;
    @NotEmpty(message = "Status shouldn't be empty")
    @Pattern(regexp = "^(Not started|in progress|Completed)", message = "Status must between \"Not started\", \"in progress\" or \"completed\"")  //^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@#$%^&+=]).{8,}$
    private String status; //edit method
    @NotEmpty(message = "Company name shouldn't be empty")
    @Size(min = 7, message = "Should be more than 6")
    private String companyName;
}
