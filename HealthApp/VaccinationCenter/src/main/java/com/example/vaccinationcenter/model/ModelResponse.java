package com.example.vaccinationcenter.model;

import com.example.vaccinationcenter.entity.VaccinationCenter;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ModelResponse {

    private VaccinationCenter vaccinationCenter;

    private List<Citizen> citizens;
}
