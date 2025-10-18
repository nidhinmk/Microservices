package com.example.vaccinationcenter.repositories;

import com.example.vaccinationcenter.entity.VaccinationCenter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VaccinationRepo extends JpaRepository<VaccinationCenter, Long> {

}
