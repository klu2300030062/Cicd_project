package com.hemocell.service;

import com.hemocell.entity.NeedHelp;
import com.hemocell.repository.NeedHelpRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class NeedHelpService {

    @Autowired
    private NeedHelpRepository needHelpRepository;

    public NeedHelp saveHelpRequest(NeedHelp needHelp) {
        return needHelpRepository.save(needHelp);
    }

    public List<NeedHelp> getAllHelpRequests() {
        return needHelpRepository.findAll();
    }

    public Optional<NeedHelp> getHelpRequestById(Long id) {
        return needHelpRepository.findById(id);
    }

    public List<NeedHelp> getHelpRequestsByReason(String reason) {
        return needHelpRepository.findByReasonContainingIgnoreCase(reason);
    }

    public List<NeedHelp> getHelpRequestsByName(String name) {
        return needHelpRepository.findByNameContainingIgnoreCase(name);
    }

    public List<NeedHelp> getHelpRequestsByEmail(String email) {
        return needHelpRepository.findByEmail(email);
    }

    public void deleteHelpRequest(Long id) {
        needHelpRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return needHelpRepository.existsById(id);
    }
}
