package com.example.vaccinationcenter.controller;

import com.example.vaccinationcenter.entity.VaccinationCenter;
import com.example.vaccinationcenter.model.Citizen;
import com.example.vaccinationcenter.model.ModelResponse;
import com.example.vaccinationcenter.repositories.VaccinationRepo;
import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/vaccination")
public class VaccinationController {

    @Autowired
    private VaccinationRepo vaccinationRepo;

    @Autowired
    private RestTemplate restTemplate;

    @PostMapping(path = "/add")
    public ResponseEntity<VaccinationCenter> addVaccincationCenter(@RequestBody VaccinationCenter newCenter){
        VaccinationCenter vaccinationCenter = vaccinationRepo.save(newCenter);
        return new ResponseEntity<>(vaccinationCenter, HttpStatus.OK);
    }

    @GetMapping(path="/id/{id}")
    public ResponseEntity<ModelResponse> getAllDataById(@PathVariable Long id) {
        ModelResponse modelResponse = new ModelResponse();
        //Get vaccination center details
        VaccinationCenter vaccinationCenter = vaccinationRepo.findById(id).get();
        modelResponse.setVaccinationCenter(vaccinationCenter);

        //Get all citizens registered to vaccination center.
        List<Citizen> citizenList = restTemplate.getForObject("http://CITIZENSERVICE/citizen/id/"+id, List.class);
        modelResponse.setCitizens(citizenList);

        return new ResponseEntity<ModelResponse>(modelResponse, HttpStatus.OK);
    }
}
