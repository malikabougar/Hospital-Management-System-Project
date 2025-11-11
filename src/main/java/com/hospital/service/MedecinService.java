package com.hospital.service;

import com.hospital.dao.MedecinDAO;
import com.hospital.entities.Medecin;

import java.util.List;

public class MedecinService {
    
    private MedecinDAO medecinDAO;
    
    public MedecinService() {
        this.medecinDAO = new MedecinDAO();
    }
    
    public void saveMedecin(Medecin medecin) {
        medecinDAO.save(medecin);
    }
    
    public void updateMedecin(Medecin medecin) {
        medecinDAO.update(medecin);
    }
    
    public void deleteMedecin(int id) {
        medecinDAO.delete(id);
    }
    
    public Medecin getMedecinById(int id) {
        return medecinDAO.getById(id);
    }
    
    public List<Medecin> getAllMedecins() {
        return medecinDAO.getAll();
    }
    
    public Medecin authenticateMedecin(String email, String password) {
        return medecinDAO.authenticate(email, password);
    }
    
    public List<Medecin> getMedecinsBySpecialite(String specialite) {
        return medecinDAO.getBySpecialite(specialite);
    }
}
