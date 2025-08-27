package com.hcltech.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hcltech.entity.Patient;

@Repository
public interface PatientRepo extends JpaRepository<Patient, Integer>{

}
