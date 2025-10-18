package com.nidhin.citizenservice.repositories;

import com.nidhin.citizenservice.entity.Citizen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CitizenRepo extends JpaRepository<Citizen,Long> {

    public List<Citizen> findByVaccinationCenterId(Long vaccinationCenterId);
}
