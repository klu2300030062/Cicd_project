package com.hemocell.controller;

import com.hemocell.entity.NeedBlood;
import com.hemocell.service.NeedBloodService;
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
public class NeedBloodController {

    @Autowired
    private NeedBloodService needBloodService;

    @PostMapping("/create-need-blood")
    public ResponseEntity<NeedBlood> createBloodRequest(@Valid @RequestBody NeedBlood needBlood) {
        try {
            NeedBlood savedRequest = needBloodService.saveBloodRequest(needBlood);
            return new ResponseEntity<>(savedRequest, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/need-blood")
    public ResponseEntity<List<NeedBlood>> getAllBloodRequests() {
        List<NeedBlood> requests = needBloodService.getAllBloodRequests();
        return new ResponseEntity<>(requests, HttpStatus.OK);
    }

    @GetMapping("/need-blood/{id}")
    public ResponseEntity<NeedBlood> getBloodRequestById(@PathVariable Long id) {
        Optional<NeedBlood> request = needBloodService.getBloodRequestById(id);
        if (request.isPresent()) {
            return new ResponseEntity<>(request.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/need-blood/blood-type/{bloodType}")
    public ResponseEntity<List<NeedBlood>> getBloodRequestsByBloodType(@PathVariable String bloodType) {
        List<NeedBlood> requests = needBloodService.getBloodRequestsByBloodType(bloodType);
        return new ResponseEntity<>(requests, HttpStatus.OK);
    }

    @GetMapping("/need-blood/search")
    public ResponseEntity<List<NeedBlood>> searchBloodRequestsByName(@RequestParam String name) {
        List<NeedBlood> requests = needBloodService.getBloodRequestsByName(name);
        return new ResponseEntity<>(requests, HttpStatus.OK);
    }

    @DeleteMapping("/need-blood/{id}")
    public ResponseEntity<Void> deleteBloodRequest(@PathVariable Long id) {
        if (needBloodService.existsById(id)) {
            needBloodService.deleteBloodRequest(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
