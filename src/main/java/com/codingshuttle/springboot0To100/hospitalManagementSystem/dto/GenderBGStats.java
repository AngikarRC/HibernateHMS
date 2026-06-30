package com.codingshuttle.springboot0To100.hospitalManagementSystem.dto;

import com.codingshuttle.springboot0To100.hospitalManagementSystem.entity.type.BloodGroupType;
import lombok.Data;

import java.time.LocalDate;

@Data
public class GenderBGStats {
    private final String gender;
    private final BloodGroupType bloodGroup;
    private final LocalDate birthDate;
}
