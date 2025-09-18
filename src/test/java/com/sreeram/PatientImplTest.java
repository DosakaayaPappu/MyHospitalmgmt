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

import com.sreeram.dao.PatientRepo;
import com.sreeram.dto.PatientDto;
import com.sreeram.entity.Patient;
import com.sreeram.exceptions.PatientAlreadyExists;
import com.sreeram.exceptions.PatientIdNotFoundException;
import com.sreeram.service.PatientImpl;
@ExtendWith(MockitoExtension.class)
class PatientImplTest {
    @Mock
    private PatientRepo patientRepo;
    
    @InjectMocks
    private PatientImpl patientService;
    
    private Patient patient;
    private PatientDto patientDto;
    
    @BeforeEach
    void setUp() {
        patient = new Patient();
        patient.setPatientId(1);
        patient.setPatientName("John Doe");
        patient.setPatientNumber("1234567890");
        
        patientDto = new PatientDto();
        patientDto.setPatientId(1);
        patientDto.setPatientName("John Doe");
        patientDto.setPatientNumber("1234567890");
    }
    
    @Test
    void testGetAllPatientDetails_Success() {
        when(patientRepo.findAll()).thenReturn(Arrays.asList(patient));
        
        List<Patient> result = patientService.getAllPatientDetails();
        
        assertEquals(1, result.size());
        assertEquals("John Doe", result.get(0).getPatientName());
        verify(patientRepo).findAll();
    }
    
    @Test
    void testGetAllPatientDetails_EmptyList() {
        when(patientRepo.findAll()).thenReturn(Arrays.asList());
        
        List<Patient> result = patientService.getAllPatientDetails();
        
        assertEquals(0, result.size());
        verify(patientRepo).findAll();
    }
    
    @Test
    void testCreateNewRecords_Success() {
        when(patientRepo.findById(1)).thenReturn(Optional.empty());
        when(patientRepo.save(any(Patient.class))).thenReturn(patient);
        
        Patient result = patientService.createNewRecords(1, patient);
        
        assertNotNull(result);
        assertEquals("John Doe", result.getPatientName());
        verify(patientRepo).save(any(Patient.class));
    }
    
    @Test
    void testCreateNewRecords_PatientAlreadyExists() {
        when(patientRepo.findById(1)).thenReturn(Optional.of(patient));
        
        assertThrows(PatientAlreadyExists.class, () -> {
            patientService.createNewRecords(1, patient);
        });
        
        verify(patientRepo, never()).save(any(Patient.class));
    }
    
    @Test
    void testUpdateExistingRecord_Success() {
        when(patientRepo.findById(1)).thenReturn(Optional.of(patient));
        when(patientRepo.save(any(Patient.class))).thenReturn(patient);
        
        Patient result = patientService.updateExistingRecord(1, patientDto);
        
        assertNotNull(result);
        assertEquals("John Doe", result.getPatientName());
        verify(patientRepo).save(any(Patient.class));
    }
    
    @Test
    void testUpdateExistingRecord_PatientNotFound() {
        when(patientRepo.findById(1)).thenReturn(Optional.empty());
        
        assertThrows(PatientIdNotFoundException.class, () -> {
            patientService.updateExistingRecord(1, patientDto);
        });
        
        verify(patientRepo, never()).save(any(Patient.class));
    }
    
    @Test
    void testDeletePatientRecords_Success() {
        when(patientRepo.findById(1)).thenReturn(Optional.of(patient));
        
        patientService.deletePatientRecords(1);
        
        verify(patientRepo).deleteById(1);
    }
    
    @Test
    void testDeletePatientRecords_PatientNotFound() {
        when(patientRepo.findById(1)).thenReturn(Optional.empty());
        
        assertThrows(PatientIdNotFoundException.class, () -> {
            patientService.deletePatientRecords(1);
        });
        
        verify(patientRepo, never()).deleteById(1);
    }
    
    @Test
    void testFindByIds_Success() {
        when(patientRepo.findById(1)).thenReturn(Optional.of(patient));
        
        Patient result = patientService.findByIds(1);
        
        assertNotNull(result);
        assertEquals(1, result.getPatientId());
        assertEquals("John Doe", result.getPatientName());
        verify(patientRepo).findById(1);
    }
    
    @Test
    void testFindByIds_PatientNotFound() {
        when(patientRepo.findById(1)).thenReturn(Optional.empty());
        
        assertThrows(PatientIdNotFoundException.class, () -> {
            patientService.findByIds(1);
        });
        
        verify(patientRepo).findById(1);
    }
}