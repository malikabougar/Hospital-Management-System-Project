package com.hospital.entities;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "rendez_vous")
public class RendezVous implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date date;
    
    @Column(length = 500)
    private String description;
    
    @Column(length = 50)
    private String statut; // PENDING, CONFIRMED, CANCELLED, COMPLETED
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "medecin_id", nullable = false)
    private Medecin medecin;

    // Constructeurs
    public RendezVous() {
        this.statut = "PENDING";
    }

    public RendezVous(Date date, String description, Patient patient, Medecin medecin) {
        this.date = date;
        this.description = description;
        this.patient = patient;
        this.medecin = medecin;
        this.statut = "PENDING";
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }

    @Override
    public String toString() {
        return "RendezVous{" +
                "id=" + id +
                ", date=" + date +
                ", description='" + description + '\'' +
                ", statut='" + statut + '\'' +
                ", patient=" + (patient != null ? patient.getNom() : "null") +
                ", medecin=" + (medecin != null ? medecin.getNom() : "null") +
                '}';
    }
}
