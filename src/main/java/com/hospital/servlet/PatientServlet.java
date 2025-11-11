package com.hospital.servlet;

import com.hospital.entities.Medecin;
import com.hospital.entities.Patient;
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
import java.util.List;

@WebServlet("/patient/*")
public class PatientServlet extends HttpServlet {
    
    private PatientService patientService;
    private MedecinService medecinService;
    private RendezVousService rendezVousService;
    
    @Override
    public void init() throws ServletException {
        patientService = new PatientService();
        medecinService = new MedecinService();
        rendezVousService = new RendezVousService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        HttpSession session = request.getSession();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            response.sendRedirect(request.getContextPath() + "/patient/dashboard");
            return;
        }
        
        switch (pathInfo) {
            case "/dashboard":
                showDashboard(request, response, session);
                break;
            case "/register":
                showRegisterForm(request, response);
                break;
            case "/profile":
                showProfile(request, response, session);
                break;
            case "/edit":
                showEditForm(request, response, session);
                break;
            case "/medecins":
                showMedecins(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/patient/dashboard");
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null) {
            response.sendRedirect(request.getContextPath() + "/patient/dashboard");
            return;
        }
        
        switch (pathInfo) {
            case "/register":
                registerPatient(request, response);
                break;
            case "/update":
                updatePatient(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/patient/dashboard");
                break;
        }
    }
    
    private void showDashboard(HttpServletRequest request, HttpServletResponse response, HttpSession session) 
            throws ServletException, IOException {
        
        Patient patient = (Patient) session.getAttribute("user");
        if (patient == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        // Récupérer les rendez-vous du patient
        request.setAttribute("rendezVousList", 
            rendezVousService.getRendezVousByPatient(patient.getId()));
        
        request.getRequestDispatcher("/WEB-INF/views/dashboardPatient.jsp")
            .forward(request, response);
    }
    
    private void showRegisterForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/registerPatient.jsp")
            .forward(request, response);
    }
    
    private void showProfile(HttpServletRequest request, HttpServletResponse response, HttpSession session) 
            throws ServletException, IOException {
        
        Patient patient = (Patient) session.getAttribute("user");
        if (patient == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        request.getRequestDispatcher("/WEB-INF/views/patientProfile.jsp")
            .forward(request, response);
    }
    
    private void showEditForm(HttpServletRequest request, HttpServletResponse response, HttpSession session) 
            throws ServletException, IOException {
        
        Patient patient = (Patient) session.getAttribute("user");
        if (patient == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        request.getRequestDispatcher("/WEB-INF/views/editPatient.jsp")
            .forward(request, response);
    }
    
    private void showMedecins(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        List<Medecin> medecins = medecinService.getAllMedecins();
        request.setAttribute("medecins", medecins);
        
        request.getRequestDispatcher("/WEB-INF/views/medecinsList.jsp")
            .forward(request, response);
    }
    
    private void registerPatient(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String nom = request.getParameter("nom");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String adresse = request.getParameter("adresse");
        String telephone = request.getParameter("telephone");
        
        // Validation
        if (nom == null || email == null || password == null || 
            nom.isEmpty() || email.isEmpty() || password.isEmpty()) {
            request.setAttribute("error", "Tous les champs obligatoires doivent être remplis");
            request.getRequestDispatcher("/WEB-INF/views/registerPatient.jsp")
                .forward(request, response);
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Les mots de passe ne correspondent pas");
            request.getRequestDispatcher("/WEB-INF/views/registerPatient.jsp")
                .forward(request, response);
            return;
        }
        
        if (patientService.isEmailAlreadyRegistered(email)) {
            request.setAttribute("error", "Cet email est déjà utilisé");
            request.getRequestDispatcher("/WEB-INF/views/registerPatient.jsp")
                .forward(request, response);
            return;
        }
        
        Patient patient = new Patient(nom, email, password, adresse, telephone);
        patientService.registerPatient(patient);
        
        request.setAttribute("success", "Inscription réussie! Vous pouvez maintenant vous connecter.");
        request.getRequestDispatcher("/WEB-INF/views/login.jsp")
            .forward(request, response);
    }
    
    private void updatePatient(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Patient patient = (Patient) session.getAttribute("user");
        
        if (patient == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String nom = request.getParameter("nom");
        String adresse = request.getParameter("adresse");
        String telephone = request.getParameter("telephone");
        String password = request.getParameter("password");
        
        patient.setNom(nom);
        patient.setAdresse(adresse);
        patient.setTelephone(telephone);
        
        if (password != null && !password.isEmpty()) {
            patient.setPassword(password);
        }
        
        patientService.updatePatient(patient);
        session.setAttribute("user", patient);
        
        request.setAttribute("success", "Profil mis à jour avec succès");
        request.getRequestDispatcher("/WEB-INF/views/patientProfile.jsp")
            .forward(request, response);
    }
}
