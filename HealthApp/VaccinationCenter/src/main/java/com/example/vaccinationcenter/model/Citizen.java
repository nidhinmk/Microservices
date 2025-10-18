package com.example.vaccinationcenter.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Citizen {

    private Long id;

    private String firstName;

    private Long vaccinationCenterId;

}
