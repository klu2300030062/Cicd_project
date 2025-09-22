package com.hemocell.service;

import com.hemocell.entity.UserTracking;
import com.hemocell.repository.UserTrackingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserTrackingService {

    @Autowired
    private UserTrackingRepository userTrackingRepository;

    public UserTracking saveUserTracking(UserTracking userTracking) {
        return userTrackingRepository.save(userTracking);
    }

    public List<UserTracking> getAllUserTracking() {
        return userTrackingRepository.findAll();
    }

    public Optional<UserTracking> getUserTrackingById(Long id) {
        return userTrackingRepository.findById(id);
    }

    public List<UserTracking> getUserTrackingBySource(String source) {
        return userTrackingRepository.findBySource(source);
    }

    public List<UserTracking> getUserTrackingByDate(LocalDate date) {
        return userTrackingRepository.findByDate(date);
    }

    public List<UserTracking> getUserTrackingByEmail(String email) {
        return userTrackingRepository.findByEmail(email);
    }

    public List<UserTracking> getUserTrackingByName(String name) {
        return userTrackingRepository.findByNameContainingIgnoreCase(name);
    }

    public List<UserTracking> getUserTrackingByDateRange(LocalDate startDate, LocalDate endDate) {
        return userTrackingRepository.findByDateBetween(startDate, endDate);
    }

    public void deleteUserTracking(Long id) {
        userTrackingRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return userTrackingRepository.existsById(id);
    }
}
