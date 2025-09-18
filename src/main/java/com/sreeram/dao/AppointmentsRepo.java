package com.sreeram.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sreeram.entity.Appointments;

@Repository
public interface AppointmentsRepo extends JpaRepository<Appointments, Integer>{

}
