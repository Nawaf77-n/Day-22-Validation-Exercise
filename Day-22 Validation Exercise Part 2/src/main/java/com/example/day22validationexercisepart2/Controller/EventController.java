package com.example.day22validationexercisepart2.Controller;

import com.example.day22validationexercisepart2.API.ApiResponse;
import com.example.day22validationexercisepart2.Model.Event;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v2/event")
public class EventController {



    ArrayList<Event> events = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getEvents () {
        return ResponseEntity.status(200).body(events);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEvent (@RequestBody Event event, Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(message);
        }
        events.add(event);

        return ResponseEntity.status(200).body(new ApiResponse("Event added successfully"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateEvent (@PathVariable int index, @RequestBody Event event, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(message);
        }
        events.set(index, event);

        return ResponseEntity.status(200).body(new ApiResponse("Event updated Successfully"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteEvent (@PathVariable int index) {
        events.remove(index);

        return ResponseEntity.status(200).body(new ApiResponse("Event deleted Successfully"));
    }

    @PutMapping("/update/capacity/{index}")
    public ResponseEntity<?> changeCapacity (@PathVariable int index, @RequestBody int capacity, Errors errors) { //**

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(message);
        }

        for (Event event1 : events) {
            if (event1.getId() == index) {
                event1.setCapacity(capacity);
            }

            return ResponseEntity.status(200).body(new ApiResponse("Capacity successfully updated"));
        }
        return null;
    }

    @GetMapping("get/{id}")
    public ResponseEntity<?> getEventsById (@PathVariable int id, Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(message);
        }

        for (Event event : events) {
            if (event.getId() == id) {
                return ResponseEntity.status(200).body(event);
            }
        }
        return null;
    }

}
