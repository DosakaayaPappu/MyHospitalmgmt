package com.sreeram;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.sreeram.dao.AppointmentsRepo;
import com.sreeram.dao.DoctorRepo;
import com.sreeram.dao.PatientRepo;
import com.sreeram.dto.AppointmentsDto;
import com.sreeram.entity.Appointments;
import com.sreeram.entity.Doctor;
import com.sreeram.entity.Patient;
import com.sreeram.exceptions.AppointmentIdAlreadyExists;
import com.sreeram.exceptions.AppointmentsIdNotFound;
import com.sreeram.exceptions.DoctorIDNotFound;
import com.sreeram.exceptions.PatientIdNotFoundException;
import com.sreeram.service.AppointmentsServiceImpl;
@ExtendWith(MockitoExtension.class)
class AppointmentsServiceImplTest {
    @Mock
    private AppointmentsRepo appointmentRepo;
    @Mock
    private PatientRepo patientRepo;
    @Mock
    private DoctorRepo doctorRepo;
    
    @InjectMocks
    private AppointmentsServiceImpl appointmentsService;
    
    private Appointments appointment;
    private AppointmentsDto appointmentsDto;
    private Patient patient;
    private Doctor doctor;
    
    @BeforeEach
    void setUp() {
        patient = new Patient();
        patient.setPatientId(1);
        patient.setPatientName("John Doe");
        patient.setPatientNumber("1234567890");
        
        doctor = new Doctor();
        doctor.setDoctorId(1);
        doctor.setDoctorName("Dr. Smith");
        doctor.setSpecialization("Cardiology");
        
        appointment = new Appointments();
        appointment.setAppointmentId(1);
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setDateTime(LocalDateTime.now());
        
        appointmentsDto = new AppointmentsDto();
        appointmentsDto.setAppointmentId(1);
        appointmentsDto.setPatientId(1);
        appointmentsDto.setDoctorId(1);
        appointmentsDto.setDatetime(LocalDateTime.now());
    }
    
    // getAllAppoints Tests
    @Test
    void testGetAllAppoints_Success() {
        when(appointmentRepo.findAll()).thenReturn(Arrays.asList(appointment));
        
        List<Appointments> result = appointmentsService.getAllAppoints();
        
        assertEquals(1, result.size());
        assertEquals(1, result.get(0).getAppointmentId());
        verify(appointmentRepo).findAll();
    }
    
    @Test
    void testGetAllAppoints_EmptyList() {
        when(appointmentRepo.findAll()).thenReturn(Arrays.asList());
        
        List<Appointments> result = appointmentsService.getAllAppoints();
        
        assertEquals(0, result.size());
        verify(appointmentRepo).findAll();
    }
    
    // createAppointments Tests
    @Test
    void testCreateAppointments_Success() {
        when(appointmentRepo.findById(1)).thenReturn(Optional.empty());
        when(patientRepo.findById(1)).thenReturn(Optional.of(patient));
        when(doctorRepo.findById(1)).thenReturn(Optional.of(doctor));
        when(appointmentRepo.save(any(Appointments.class))).thenReturn(appointment);
        
        Appointments result = appointmentsService.createAppointments(appointmentsDto);
        
        assertNotNull(result);
        assertEquals(1, result.getAppointmentId());
        verify(appointmentRepo).save(any(Appointments.class));
    }
    
    @Test
    void testCreateAppointments_AppointmentIdAlreadyExists() {
        when(appointmentRepo.findById(1)).thenReturn(Optional.of(appointment));
        
        assertThrows(AppointmentIdAlreadyExists.class, () -> {
            appointmentsService.createAppointments(appointmentsDto);
        });
        
        verify(appointmentRepo, never()).save(any(Appointments.class));
    }
    
    // updateAppointments Tests  
    @Test
    void testUpdateAppointments_Success() {
        when(appointmentRepo.findById(1)).thenReturn(Optional.of(appointment));
        when(patientRepo.findById(1)).thenReturn(Optional.of(patient));
        when(doctorRepo.findById(1)).thenReturn(Optional.of(doctor));
        when(appointmentRepo.save(any(Appointments.class))).thenReturn(appointment);
        
        Appointments result = appointmentsService.updateAppointments(1, appointmentsDto);
        
        assertNotNull(result);
        assertEquals(1, result.getAppointmentId());
        verify(appointmentRepo).save(any(Appointments.class));
    }
    
    @Test
    void testUpdateAppointments_AppointmentNotFound() {
        when(appointmentRepo.findById(1)).thenReturn(Optional.empty());
        
        assertThrows(AppointmentsIdNotFound.class, () -> {
            appointmentsService.updateAppointments(1, appointmentsDto);
        });
        
        verify(appointmentRepo, never()).save(any(Appointments.class));
    }
    
    // deleteById Tests
    @Test
    void testDeleteById_Success() {
        when(appointmentRepo.findById(1)).thenReturn(Optional.of(appointment));
        
        appointmentsService.deleteById(1);
        
        verify(appointmentRepo).deleteById(1);
    }
    
    @Test
    void testDeleteById_AppointmentNotFound() {
        when(appointmentRepo.findById(1)).thenReturn(Optional.empty());
        
        assertThrows(AppointmentsIdNotFound.class, () -> {
            appointmentsService.deleteById(1);
        });
        
        verify(appointmentRepo, never()).deleteById(1);
    }
    
    // findByAppointmentId Tests
    @Test
    void testFindByAppointmentId_Success() {
        when(appointmentRepo.findById(1)).thenReturn(Optional.of(appointment));
        
        Appointments result = appointmentsService.findByAppointmentId(1);
        
        assertNotNull(result);
        assertEquals(1, result.getAppointmentId());
        verify(appointmentRepo).findById(1);
    }
    
    @Test
    void testFindByAppointmentId_NotFound() {
        when(appointmentRepo.findById(1)).thenReturn(Optional.empty());
        
        assertThrows(AppointmentsIdNotFound.class, () -> {
            appointmentsService.findByAppointmentId(1);
        });
        
        verify(appointmentRepo).findById(1);
    }
}