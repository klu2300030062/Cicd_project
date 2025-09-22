package com.hemocell.controller;

import com.hemocell.entity.HostBloodDrive;
import com.hemocell.service.HostBloodDriveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class HostBloodDriveController {

    @Autowired
    private HostBloodDriveService hostBloodDriveService;

    @PostMapping("/create-host-blood-drive")
    public ResponseEntity<HostBloodDrive> createBloodDriveRequest(@Valid @RequestBody HostBloodDrive hostBloodDrive) {
        try {
            HostBloodDrive savedRequest = hostBloodDriveService.saveBloodDriveRequest(hostBloodDrive);
            return new ResponseEntity<>(savedRequest, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/host-blood-drive")
    public ResponseEntity<List<HostBloodDrive>> getAllBloodDriveRequests() {
        List<HostBloodDrive> requests = hostBloodDriveService.getAllBloodDriveRequests();
        return new ResponseEntity<>(requests, HttpStatus.OK);
    }

    @GetMapping("/host-blood-drive/{id}")
    public ResponseEntity<HostBloodDrive> getBloodDriveRequestById(@PathVariable Long id) {
        Optional<HostBloodDrive> request = hostBloodDriveService.getBloodDriveRequestById(id);
        if (request.isPresent()) {
            return new ResponseEntity<>(request.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/host-blood-drive/city/{city}")
    public ResponseEntity<List<HostBloodDrive>> getBloodDriveRequestsByCity(@PathVariable String city) {
        List<HostBloodDrive> requests = hostBloodDriveService.getBloodDriveRequestsByCity(city);
        return new ResponseEntity<>(requests, HttpStatus.OK);
    }

    @GetMapping("/host-blood-drive/search")
    public ResponseEntity<List<HostBloodDrive>> searchBloodDriveRequestsByInstitute(@RequestParam String institute) {
        List<HostBloodDrive> requests = hostBloodDriveService.getBloodDriveRequestsByInstitute(institute);
        return new ResponseEntity<>(requests, HttpStatus.OK);
    }

    @DeleteMapping("/host-blood-drive/{id}")
    public ResponseEntity<Void> deleteBloodDriveRequest(@PathVariable Long id) {
        if (hostBloodDriveService.existsById(id)) {
            hostBloodDriveService.deleteBloodDriveRequest(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
