package com.hemocell.service;

import com.hemocell.entity.DonateBlood;
import com.hemocell.repository.DonateBloodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DonateBloodService {

    @Autowired
    private DonateBloodRepository donateBloodRepository;

    public DonateBlood saveDonation(DonateBlood donateBlood) {
        return donateBloodRepository.save(donateBlood);
    }

    public List<DonateBlood> getAllDonations() {
        return donateBloodRepository.findAll();
    }

    public Optional<DonateBlood> getDonationById(Long id) {
        return donateBloodRepository.findById(id);
    }

    public List<DonateBlood> getDonationsByBloodType(String bloodType) {
        return donateBloodRepository.findByBloodType(bloodType);
    }

    public List<DonateBlood> getDonationsByName(String name) {
        return donateBloodRepository.findByNameContainingIgnoreCase(name);
    }

    public List<DonateBlood> getDonationsByEmail(String email) {
        return donateBloodRepository.findByEmail(email);
    }

    public void deleteDonation(Long id) {
        donateBloodRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return donateBloodRepository.existsById(id);
    }
}
