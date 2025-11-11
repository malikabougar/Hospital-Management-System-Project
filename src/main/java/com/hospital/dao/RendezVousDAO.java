package com.hospital.dao;

import com.hospital.entities.RendezVous;
import com.hospital.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class RendezVousDAO {
    
    // Créer un nouveau rendez-vous
    public void save(RendezVous rendezVous) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(rendezVous);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
    
    // Mettre à jour un rendez-vous
    public void update(RendezVous rendezVous) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(rendezVous);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
    
    // Supprimer un rendez-vous
    public void delete(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            RendezVous rendezVous = session.get(RendezVous.class, id);
            if (rendezVous != null) {
                session.delete(rendezVous);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
    
    // Récupérer un rendez-vous par ID
    public RendezVous getById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(RendezVous.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Récupérer tous les rendez-vous
    public List<RendezVous> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM RendezVous", RendezVous.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Récupérer les rendez-vous d'un patient
    public List<RendezVous> getByPatientId(int patientId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<RendezVous> query = session.createQuery(
                "FROM RendezVous WHERE patient.id = :patientId ORDER BY date DESC", 
                RendezVous.class
            );
            query.setParameter("patientId", patientId);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Récupérer les rendez-vous d'un médecin
    public List<RendezVous> getByMedecinId(int medecinId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<RendezVous> query = session.createQuery(
                "FROM RendezVous WHERE medecin.id = :medecinId ORDER BY date DESC", 
                RendezVous.class
            );
            query.setParameter("medecinId", medecinId);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Récupérer les rendez-vous par statut
    public List<RendezVous> getByStatut(String statut) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<RendezVous> query = session.createQuery(
                "FROM RendezVous WHERE statut = :statut ORDER BY date DESC", 
                RendezVous.class
            );
            query.setParameter("statut", statut);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
