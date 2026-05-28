package com.pabitra.entity;

import jakarta.persistence.*;

@Entity
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String specialization;
    private int maxPatientsPerDay;

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public int getMaxPatientsPerDay() { return maxPatientsPerDay; }
    public void setMaxPatientsPerDay(int maxPatientsPerDay) { this.maxPatientsPerDay = maxPatientsPerDay; }
}