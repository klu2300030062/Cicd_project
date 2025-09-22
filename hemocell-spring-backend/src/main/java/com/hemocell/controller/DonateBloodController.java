package com.hemocell.controller;

import com.hemocell.entity.DonateBlood;
import com.hemocell.service.DonateBloodService;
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
public class DonateBloodController {

    @Autowired
    private DonateBloodService donateBloodService;

    @PostMapping("/create-donate-blood")
    public ResponseEntity<DonateBlood> createDonation(@Valid @RequestBody DonateBlood donateBlood) {
        try {
            DonateBlood savedDonation = donateBloodService.saveDonation(donateBlood);
            return new ResponseEntity<>(savedDonation, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/donate-blood")
    public ResponseEntity<List<DonateBlood>> getAllDonations() {
        List<DonateBlood> donations = donateBloodService.getAllDonations();
        return new ResponseEntity<>(donations, HttpStatus.OK);
    }

    @GetMapping("/donate-blood/{id}")
    public ResponseEntity<DonateBlood> getDonationById(@PathVariable Long id) {
        Optional<DonateBlood> donation = donateBloodService.getDonationById(id);
        if (donation.isPresent()) {
            return new ResponseEntity<>(donation.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/donate-blood/blood-type/{bloodType}")
    public ResponseEntity<List<DonateBlood>> getDonationsByBloodType(@PathVariable String bloodType) {
        List<DonateBlood> donations = donateBloodService.getDonationsByBloodType(bloodType);
        return new ResponseEntity<>(donations, HttpStatus.OK);
    }

    @GetMapping("/donate-blood/search")
    public ResponseEntity<List<DonateBlood>> searchDonationsByName(@RequestParam String name) {
        List<DonateBlood> donations = donateBloodService.getDonationsByName(name);
        return new ResponseEntity<>(donations, HttpStatus.OK);
    }

    @DeleteMapping("/donate-blood/{id}")
    public ResponseEntity<Void> deleteDonation(@PathVariable Long id) {
        if (donateBloodService.existsById(id)) {
            donateBloodService.deleteDonation(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
