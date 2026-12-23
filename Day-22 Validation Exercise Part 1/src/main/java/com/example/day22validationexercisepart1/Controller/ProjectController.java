package com.example.day22validationexercisepart1.Controller;

import com.example.day22validationexercisepart1.API.ApiResponse;
import com.example.day22validationexercisepart1.Model.Project;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v2/project")
public class ProjectController {

    ArrayList<Project> projects = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getProjects() {

        return ResponseEntity.status(200).body(projects);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProject(@RequestBody @Valid Project project, Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(message);
        }

        if (!project.getStatus().equalsIgnoreCase("Not Started")) {

            return ResponseEntity.status(400).body(new ApiResponse("The status should be not started"));
        }

        projects.add(project);

        return ResponseEntity.status(200).body(new ApiResponse("Project added successfully"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateProject (@PathVariable int index, @RequestBody @Valid Project project, Errors errors) {

        if (errors.hasErrors()) {
           String message = errors.getFieldError().getDefaultMessage();

           return ResponseEntity.status(400).body(message);
        }

        projects.set(index, project);

        return ResponseEntity.status(200).body(new ApiResponse("Project updated successfully"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteProject (@PathVariable int index) {

        projects.remove(index);

        return ResponseEntity.status(200).body(new ApiResponse("Project deleted successfully"));
    }

    @PutMapping("/update/status/{index}/{status}") //fix it
    public ResponseEntity<?> changeStatus(@PathVariable int index, @PathVariable String status) {

        Project project = projects.get(index);

        if (status.equalsIgnoreCase("Completed")) {
            return ResponseEntity.status(400).body(new ApiResponse("Project is already completed"));
        }

        if (project.getStatus().equalsIgnoreCase("Not Started") && !status.equalsIgnoreCase("in progress")) {
            return ResponseEntity.status(400).body(new ApiResponse("Status is Not started, so you first should change it to in progress before completed (You entered: " + status + ")"));
        }

        if (project.getStatus().equalsIgnoreCase("in progress") && !status.equalsIgnoreCase("completed")) {
            return ResponseEntity.status(400).body(new ApiResponse("Status is in progress so you the next one should be completed (You entered: " + status + ")"));
        }

        project.setStatus(status);
        return ResponseEntity.status(200).body(new ApiResponse("Project updated successfully"));

    }

    @GetMapping("/get/title/{title}")
    public ResponseEntity<?> getProjectByTitle (@PathVariable String title) {

        ArrayList<Project> projects1 = new ArrayList<>();

        for (Project project : projects) {
            if (project.getTitle().equalsIgnoreCase(title)) {
                projects1.add(project);
                return ResponseEntity.status(200).body(projects1);
            }
        }

        return ResponseEntity.status(400).body(new ApiResponse("There is no project with given title"));

    }

    @GetMapping("/get/company/{companyName}")
    public ResponseEntity<?> displayProjectByCompanyName (@PathVariable String companyName) {

        ArrayList<Project> projectsCompaniesName = new ArrayList<>();

        for (Project project : projects) {
            if (project.getCompanyName().equalsIgnoreCase(companyName)) {
                projectsCompaniesName.add(project);
            }
        }
        return ResponseEntity.status(200).body(projectsCompaniesName);
    }
}
