package com.hemocell.controller;

import com.hemocell.entity.NeedHelp;
import com.hemocell.service.NeedHelpService;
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
public class NeedHelpController {

    @Autowired
    private NeedHelpService needHelpService;

    @PostMapping("/create-need-help")
    public ResponseEntity<NeedHelp> createHelpRequest(@Valid @RequestBody NeedHelp needHelp) {
        try {
            NeedHelp savedRequest = needHelpService.saveHelpRequest(needHelp);
            return new ResponseEntity<>(savedRequest, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/need-help")
    public ResponseEntity<List<NeedHelp>> getAllHelpRequests() {
        List<NeedHelp> requests = needHelpService.getAllHelpRequests();
        return new ResponseEntity<>(requests, HttpStatus.OK);
    }

    @GetMapping("/need-help/{id}")
    public ResponseEntity<NeedHelp> getHelpRequestById(@PathVariable Long id) {
        Optional<NeedHelp> request = needHelpService.getHelpRequestById(id);
        if (request.isPresent()) {
            return new ResponseEntity<>(request.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/need-help/search")
    public ResponseEntity<List<NeedHelp>> searchHelpRequestsByReason(@RequestParam String reason) {
        List<NeedHelp> requests = needHelpService.getHelpRequestsByReason(reason);
        return new ResponseEntity<>(requests, HttpStatus.OK);
    }

    @DeleteMapping("/need-help/{id}")
    public ResponseEntity<Void> deleteHelpRequest(@PathVariable Long id) {
        if (needHelpService.existsById(id)) {
            needHelpService.deleteHelpRequest(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
