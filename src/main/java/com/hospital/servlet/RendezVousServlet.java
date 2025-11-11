package com.hospital.servlet;

import com.hospital.entities.Medecin;
import com.hospital.entities.Patient;
import com.hospital.entities.RendezVous;
import com.hospital.service.MedecinService;
import com.hospital.service.PatientService;
import com.hospital.service.RendezVousService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/rendezvous/*")
public class RendezVousServlet extends HttpServlet {
    
    private RendezVousService rendezVousService;
    private PatientService patientService;
    private MedecinService medecinService;
    
    @Override
    public void init() throws ServletException {
        rendezVousService = new RendezVousService();
        patientService = new PatientService();
        medecinService = new MedecinService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        HttpSession session = request.getSession();
        
        Object user = session.getAttribute("user");
        String userType = (String) session.getAttribute("userType");
        
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        if (pathInfo == null || pathInfo.equals("/")) {
            response.sendRedirect(request.getContextPath() + "/rendezvous/list");
            return;
        }
        
        switch (pathInfo) {
            case "/list":
                showRendezVousList(request, response, user, userType);
                break;
            case "/add":
                showAddForm(request, response, userType);
                break;
            case "/edit":
                showEditForm(request, response);
                break;
            case "/delete":
                deleteRendezVous(request, response);
                break;
            case "/confirm":
                confirmRendezVous(request, response);
                break;
            case "/cancel":
                cancelRendezVous(request, response);
                break;
            case "/complete":
                completeRendezVous(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/rendezvous/list");
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        HttpSession session = request.getSession();
        
        Object user = session.getAttribute("user");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        if (pathInfo == null) {
            response.sendRedirect(request.getContextPath() + "/rendezvous/list");
            return;
        }
        
        switch (pathInfo) {
            case "/add":
                addRendezVous(request, response, session);
                break;
            case "/update":
                updateRendezVous(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/rendezvous/list");
                break;
        }
    }
    
    private void showRendezVousList(HttpServletRequest request, HttpServletResponse response, 
                                     Object user, String userType) 
            throws ServletException, IOException {
        
        List<RendezVous> rendezVousList;
        
        if ("patient".equals(userType)) {
            Patient patient = (Patient) user;
            rendezVousList = rendezVousService.getRendezVousByPatient(patient.getId());
        } else {
            Medecin medecin = (Medecin) user;
            rendezVousList = rendezVousService.getRendezVousByMedecin(medecin.getId());
        }
        
        request.setAttribute("rendezVousList", rendezVousList);
        request.getRequestDispatcher("/WEB-INF/views/rendezvous.jsp")
            .forward(request, response);
    }
    
    private void showAddForm(HttpServletRequest request, HttpServletResponse response, String userType) 
            throws ServletException, IOException {
        
        if ("patient".equals(userType)) {
            // Pour les patients, afficher la liste des médecins
            List<Medecin> medecins = medecinService.getAllMedecins();
            request.setAttribute("medecins", medecins);
        } else {
            // Pour les médecins, afficher la liste des patients
            List<Patient> patients = patientService.getAllPatients();
            request.setAttribute("patients", patients);
        }
        
        request.getRequestDispatcher("/WEB-INF/views/addRendezVous.jsp")
            .forward(request, response);
    }
    
    private void showEditForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam != null) {
            int id = Integer.parseInt(idParam);
            RendezVous rendezVous = rendezVousService.getRendezVousById(id);
            request.setAttribute("rendezVous", rendezVous);
        }
        
        request.getRequestDispatcher("/WEB-INF/views/editRendezVous.jsp")
            .forward(request, response);
    }
    
    private void addRendezVous(HttpServletRequest request, HttpServletResponse response, 
                                HttpSession session) 
            throws ServletException, IOException {
        
        String userType = (String) session.getAttribute("userType");
        Object user = session.getAttribute("user");
        
        String dateStr = request.getParameter("date");
        String description = request.getParameter("description");
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
            Date date = sdf.parse(dateStr);
            
            Patient patient;
            Medecin medecin;
            
            if ("patient".equals(userType)) {
                patient = (Patient) user;
                int medecinId = Integer.parseInt(request.getParameter("medecinId"));
                medecin = medecinService.getMedecinById(medecinId);
            } else {
                medecin = (Medecin) user;
                int patientId = Integer.parseInt(request.getParameter("patientId"));
                patient = patientService.getPatientById(patientId);
            }
            
            if (patient == null || medecin == null) {
                request.setAttribute("error", "Patient ou médecin invalide");
                showAddForm(request, response, userType);
                return;
            }
            
            RendezVous rendezVous = new RendezVous(date, description, patient, medecin);
            rendezVousService.createRendezVous(rendezVous);
            
            if ("patient".equals(userType)) {
                response.sendRedirect(request.getContextPath() + "/patient/dashboard");
            } else {
                response.sendRedirect(request.getContextPath() + "/medecin/dashboard");
            }
            
        } catch (ParseException e) {
            request.setAttribute("error", "Format de date invalide");
            showAddForm(request, response, userType);
        }
    }
    
    private void updateRendezVous(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        String dateStr = request.getParameter("date");
        String description = request.getParameter("description");
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
            Date date = sdf.parse(dateStr);
            
            RendezVous rendezVous = rendezVousService.getRendezVousById(id);
            if (rendezVous != null) {
                rendezVous.setDate(date);
                rendezVous.setDescription(description);
                rendezVousService.updateRendezVous(rendezVous);
            }
            
            response.sendRedirect(request.getContextPath() + "/rendezvous/list");
            
        } catch (ParseException e) {
            request.setAttribute("error", "Format de date invalide");
            showEditForm(request, response);
        }
    }
    
    private void deleteRendezVous(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam != null) {
            int id = Integer.parseInt(idParam);
            rendezVousService.deleteRendezVous(id);
        }
        
        response.sendRedirect(request.getContextPath() + "/rendezvous/list");
    }
    
    private void confirmRendezVous(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam != null) {
            int id = Integer.parseInt(idParam);
            rendezVousService.confirmRendezVous(id);
        }
        
        response.sendRedirect(request.getContextPath() + "/rendezvous/list");
    }
    
    private void cancelRendezVous(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam != null) {
            int id = Integer.parseInt(idParam);
            rendezVousService.cancelRendezVous(id);
        }
        
        response.sendRedirect(request.getContextPath() + "/rendezvous/list");
    }
    
    private void completeRendezVous(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam != null) {
            int id = Integer.parseInt(idParam);
            rendezVousService.completeRendezVous(id);
        }
        
        response.sendRedirect(request.getContextPath() + "/rendezvous/list");
    }
}
