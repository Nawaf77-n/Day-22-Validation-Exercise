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

    @PutMapping("/update/status/{index}")
    public ResponseEntity<?> changeStatus(@PathVariable int index) {
        for (Project project : projects) {

            if (project.getId() == index) {

                project.setStatus(!project.isStatus());

                return ResponseEntity.status(200).body(new ApiResponse("Status updated"));
            }
        }
        return null;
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
