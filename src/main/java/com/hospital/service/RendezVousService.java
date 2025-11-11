package com.hospital.service;

import com.hospital.dao.RendezVousDAO;
import com.hospital.entities.RendezVous;

import java.util.List;

public class RendezVousService {
    
    private RendezVousDAO rendezVousDAO;
    
    public RendezVousService() {
        this.rendezVousDAO = new RendezVousDAO();
    }
    
    public void createRendezVous(RendezVous rendezVous) {
        rendezVousDAO.save(rendezVous);
    }
    
    public void updateRendezVous(RendezVous rendezVous) {
        rendezVousDAO.update(rendezVous);
    }
    
    public void deleteRendezVous(int id) {
        rendezVousDAO.delete(id);
    }
    
    public RendezVous getRendezVousById(int id) {
        return rendezVousDAO.getById(id);
    }
    
    public List<RendezVous> getAllRendezVous() {
        return rendezVousDAO.getAll();
    }
    
    public List<RendezVous> getRendezVousByPatient(int patientId) {
        return rendezVousDAO.getByPatientId(patientId);
    }
    
    public List<RendezVous> getRendezVousByMedecin(int medecinId) {
        return rendezVousDAO.getByMedecinId(medecinId);
    }
    
    public List<RendezVous> getRendezVousByStatut(String statut) {
        return rendezVousDAO.getByStatut(statut);
    }
    
    public void confirmRendezVous(int id) {
        RendezVous rdv = rendezVousDAO.getById(id);
        if (rdv != null) {
            rdv.setStatut("CONFIRMED");
            rendezVousDAO.update(rdv);
        }
    }
    
    public void cancelRendezVous(int id) {
        RendezVous rdv = rendezVousDAO.getById(id);
        if (rdv != null) {
            rdv.setStatut("CANCELLED");
            rendezVousDAO.update(rdv);
        }
    }
    
    public void completeRendezVous(int id) {
        RendezVous rdv = rendezVousDAO.getById(id);
        if (rdv != null) {
            rdv.setStatut("COMPLETED");
            rendezVousDAO.update(rdv);
        }
    }
}
