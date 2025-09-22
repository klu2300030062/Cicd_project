package com.hemocell.controller;

import com.hemocell.entity.UserTracking;
import com.hemocell.service.UserTrackingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class UserTrackingController {

    @Autowired
    private UserTrackingService userTrackingService;

    @PostMapping("/insert-new-users")
    public ResponseEntity<UserTracking> createUserTracking(@Valid @RequestBody UserTracking userTracking) {
        try {
            UserTracking savedTracking = userTrackingService.saveUserTracking(userTracking);
            return new ResponseEntity<>(savedTracking, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/user-tracking")
    public ResponseEntity<List<UserTracking>> getAllUserTracking() {
        List<UserTracking> tracking = userTrackingService.getAllUserTracking();
        return new ResponseEntity<>(tracking, HttpStatus.OK);
    }

    @GetMapping("/user-tracking/{id}")
    public ResponseEntity<UserTracking> getUserTrackingById(@PathVariable Long id) {
        Optional<UserTracking> tracking = userTrackingService.getUserTrackingById(id);
        if (tracking.isPresent()) {
            return new ResponseEntity<>(tracking.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/user-tracking/source/{source}")
    public ResponseEntity<List<UserTracking>> getUserTrackingBySource(@PathVariable String source) {
        List<UserTracking> tracking = userTrackingService.getUserTrackingBySource(source);
        return new ResponseEntity<>(tracking, HttpStatus.OK);
    }

    @GetMapping("/user-tracking/date/{date}")
    public ResponseEntity<List<UserTracking>> getUserTrackingByDate(@PathVariable String date) {
        try {
            LocalDate localDate = LocalDate.parse(date);
            List<UserTracking> tracking = userTrackingService.getUserTrackingByDate(localDate);
            return new ResponseEntity<>(tracking, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/user-tracking/date-range")
    public ResponseEntity<List<UserTracking>> getUserTrackingByDateRange(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        try {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            List<UserTracking> tracking = userTrackingService.getUserTrackingByDateRange(start, end);
            return new ResponseEntity<>(tracking, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/user-tracking/{id}")
    public ResponseEntity<Void> deleteUserTracking(@PathVariable Long id) {
        if (userTrackingService.existsById(id)) {
            userTrackingService.deleteUserTracking(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
