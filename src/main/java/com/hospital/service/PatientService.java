package com.hospital.service;

import com.hospital.dao.PatientDAO;
import com.hospital.entities.Patient;

import java.util.List;

public class PatientService {
    
    private PatientDAO patientDAO;
    
    public PatientService() {
        this.patientDAO = new PatientDAO();
    }
    
    public void registerPatient(Patient patient) {
        patientDAO.save(patient);
    }
    
    public void updatePatient(Patient patient) {
        patientDAO.update(patient);
    }
    
    public void deletePatient(int id) {
        patientDAO.delete(id);
    }
    
    public Patient getPatientById(int id) {
        return patientDAO.getById(id);
    }
    
    public List<Patient> getAllPatients() {
        return patientDAO.getAll();
    }
    
    public Patient authenticatePatient(String email, String password) {
        return patientDAO.authenticate(email, password);
    }
    
    public boolean isEmailAlreadyRegistered(String email) {
        return patientDAO.emailExists(email);
    }
}
