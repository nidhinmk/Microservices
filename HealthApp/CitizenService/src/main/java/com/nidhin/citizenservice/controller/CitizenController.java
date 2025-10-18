package com.nidhin.citizenservice.controller;

import com.nidhin.citizenservice.entity.Citizen;
import com.nidhin.citizenservice.repositories.CitizenRepo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/citizen")
public class CitizenController {

    @Autowired
    private CitizenRepo citizenRepo;

    @RequestMapping(path = "/test")
    public ResponseEntity<String> test(){
        return new ResponseEntity<>("Hello!", HttpStatus.OK);
    }

    @RequestMapping(path = "/id/{id}")
    public ResponseEntity<List<Citizen>> getById(@PathVariable Long id){
        List<Citizen> citizenList = citizenRepo.findByVaccinationCenterId(id);
        return new ResponseEntity<>(citizenList, HttpStatus.OK);
    }

    @PostMapping(path = "/add")
    public ResponseEntity<Citizen> addCitizen(@RequestBody Citizen newCitizen){
        Citizen citizen = citizenRepo.save(newCitizen);
        return new ResponseEntity<>(citizen, HttpStatus.OK);
    }

}
