package com.hemocell.service;

import com.hemocell.entity.NeedBlood;
import com.hemocell.repository.NeedBloodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class NeedBloodService {

    @Autowired
    private NeedBloodRepository needBloodRepository;

    public NeedBlood saveBloodRequest(NeedBlood needBlood) {
        return needBloodRepository.save(needBlood);
    }

    public List<NeedBlood> getAllBloodRequests() {
        return needBloodRepository.findAll();
    }

    public Optional<NeedBlood> getBloodRequestById(Long id) {
        return needBloodRepository.findById(id);
    }

    public List<NeedBlood> getBloodRequestsByBloodType(String bloodType) {
        return needBloodRepository.findByBloodType(bloodType);
    }

    public List<NeedBlood> getBloodRequestsByName(String name) {
        return needBloodRepository.findByNameContainingIgnoreCase(name);
    }

    public List<NeedBlood> getBloodRequestsByEmail(String email) {
        return needBloodRepository.findByEmail(email);
    }

    public void deleteBloodRequest(Long id) {
        needBloodRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return needBloodRepository.existsById(id);
    }
}
