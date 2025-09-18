package com.sreeram.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sreeram.entity.Patient;

@Repository
public interface PatientRepo extends JpaRepository<Patient, Integer>{

}
