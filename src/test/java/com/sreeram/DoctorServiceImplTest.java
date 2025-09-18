package com.sreeram;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.sreeram.dao.DoctorRepo;
import com.sreeram.dto.DoctorDto;
import com.sreeram.entity.Doctor;
import com.sreeram.exceptions.DoctorIDNotFound;
import com.sreeram.exceptions.DoctorIdAlreadyExists;
import com.sreeram.service.DoctorServiceImpl;
@ExtendWith(MockitoExtension.class)
class DoctorServiceImplTest {
    @Mock
    private DoctorRepo doctorRepo;
    
    @InjectMocks
    private DoctorServiceImpl doctorService;
    
    private Doctor doctor;
    private DoctorDto doctorDto;
    
    @BeforeEach
    void setUp() {
        doctor = new Doctor();
        doctor.setDoctorId(1);
        doctor.setDoctorName("Dr. Smith");
        doctor.setSpecialization("Cardiology");
        
        doctorDto = new DoctorDto();
        doctorDto.setDoctorId(1);
        doctorDto.setDoctorName("Dr. Smith");
        doctorDto.setSpecialization("Cardiology");
    }
    
    @Test
    void testGetAllDoctors_Success() {
        when(doctorRepo.findAll()).thenReturn(Arrays.asList(doctor));
        
        List<Doctor> result = doctorService.getAllDoctors();
        
        assertEquals(1, result.size());
        assertEquals("Dr. Smith", result.get(0).getDoctorName());
        verify(doctorRepo).findAll();
    }
    
    @Test
    void testGetAllDoctors_EmptyList() {
        when(doctorRepo.findAll()).thenReturn(Arrays.asList());
        
        List<Doctor> result = doctorService.getAllDoctors();
        
        assertEquals(0, result.size());
        verify(doctorRepo).findAll();
    }
    
    @Test
    void testCreateNewDoctor_Success() {
        when(doctorRepo.findById(1)).thenReturn(Optional.empty());
        when(doctorRepo.save(any(Doctor.class))).thenReturn(doctor);
        
        Doctor result = doctorService.createNewDoctor(1, doctorDto);
        
        assertNotNull(result);
        assertEquals("Dr. Smith", result.getDoctorName());
        verify(doctorRepo).save(any(Doctor.class));
    }
    
    @Test
    void testCreateNewDoctor_DoctorIdAlreadyExists() {
        when(doctorRepo.findById(1)).thenReturn(Optional.of(doctor));
        
        assertThrows(DoctorIdAlreadyExists.class, () -> {
            doctorService.createNewDoctor(1, doctorDto);
        });
        
        verify(doctorRepo, never()).save(any(Doctor.class));
    }
    
    @Test
    void testUpdateNewDoctor_Success() {
        when(doctorRepo.findById(1)).thenReturn(Optional.of(doctor));
        when(doctorRepo.save(any(Doctor.class))).thenReturn(doctor);
        
        Doctor result = doctorService.updateNewDoctor(1, doctorDto);
        
        assertNotNull(result);
        assertEquals("Dr. Smith", result.getDoctorName());
        verify(doctorRepo).save(any(Doctor.class));
    }
    
    @Test
    void testUpdateNewDoctor_DoctorNotFound() {
        when(doctorRepo.findById(1)).thenReturn(Optional.empty());
        
        assertThrows(DoctorIDNotFound.class, () -> {
            doctorService.updateNewDoctor(1, doctorDto);
        });
        
        verify(doctorRepo, never()).save(any(Doctor.class));
    }
    
    @Test
    void testDeleteDoctor_Success() {
        when(doctorRepo.findById(1)).thenReturn(Optional.of(doctor));
        
        doctorService.deleteDoctor(1);
        
        verify(doctorRepo).deleteById(1);
    }
    
    @Test
    void testDeleteDoctor_DoctorNotFound() {
        when(doctorRepo.findById(1)).thenReturn(Optional.empty());
        
        assertThrows(DoctorIDNotFound.class, () -> {
            doctorService.deleteDoctor(1);
        });
        
        verify(doctorRepo, never()).deleteById(1);
    }
    
    @Test
    void testFindByIds_Success() {
        when(doctorRepo.findById(1)).thenReturn(Optional.of(doctor));
        
        Doctor result = doctorService.findByIds(1);
        
        assertNotNull(result);
        assertEquals(1, result.getDoctorId());
        assertEquals("Dr. Smith", result.getDoctorName());
        verify(doctorRepo).findById(1);
    }
    
    @Test
    void testFindByIds_DoctorNotFound() {
        when(doctorRepo.findById(1)).thenReturn(Optional.empty());
        
        assertThrows(DoctorIDNotFound.class, () -> {
            doctorService.findByIds(1);
        });
        
        verify(doctorRepo).findById(1);
    }
}