package com.hemocell.service;

import com.hemocell.entity.HostBloodDrive;
import com.hemocell.repository.HostBloodDriveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class HostBloodDriveService {

    @Autowired
    private HostBloodDriveRepository hostBloodDriveRepository;

    public HostBloodDrive saveBloodDriveRequest(HostBloodDrive hostBloodDrive) {
        return hostBloodDriveRepository.save(hostBloodDrive);
    }

    public List<HostBloodDrive> getAllBloodDriveRequests() {
        return hostBloodDriveRepository.findAll();
    }

    public Optional<HostBloodDrive> getBloodDriveRequestById(Long id) {
        return hostBloodDriveRepository.findById(id);
    }

    public List<HostBloodDrive> getBloodDriveRequestsByCity(String city) {
        return hostBloodDriveRepository.findByCity(city);
    }

    public List<HostBloodDrive> getBloodDriveRequestsByInstitute(String institute) {
        return hostBloodDriveRepository.findByInstituteContainingIgnoreCase(institute);
    }

    public List<HostBloodDrive> getBloodDriveRequestsByName(String name) {
        return hostBloodDriveRepository.findByNameContainingIgnoreCase(name);
    }

    public List<HostBloodDrive> getBloodDriveRequestsByEmail(String email) {
        return hostBloodDriveRepository.findByEmail(email);
    }

    public void deleteBloodDriveRequest(Long id) {
        hostBloodDriveRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return hostBloodDriveRepository.existsById(id);
    }
}
