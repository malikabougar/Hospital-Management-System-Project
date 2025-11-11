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

@WebServlet("/medecin/*")
public class MedecinServlet extends HttpServlet {
    
    private MedecinService medecinService;
    private PatientService patientService;
    private RendezVousService rendezVousService;
    
    @Override
    public void init() throws ServletException {
        medecinService = new MedecinService();
        patientService = new PatientService();
        rendezVousService = new RendezVousService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        HttpSession session = request.getSession();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            response.sendRedirect(request.getContextPath() + "/medecin/dashboard");
            return;
        }
        
        Medecin medecin = (Medecin) session.getAttribute("user");
        if (medecin == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        switch (pathInfo) {
            case "/dashboard":
                showDashboard(request, response, medecin);
                break;
            case "/patients":
                showPatients(request, response);
                break;
            case "/patients/add":
                showAddPatientForm(request, response);
                break;
            case "/patients/edit":
                showEditPatientForm(request, response);
                break;
            case "/patients/delete":
                deletePatient(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/medecin/dashboard");
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        HttpSession session = request.getSession();
        
        Medecin medecin = (Medecin) session.getAttribute("user");
        if (medecin == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        if (pathInfo == null) {
            response.sendRedirect(request.getContextPath() + "/medecin/dashboard");
            return;
        }
        
        switch (pathInfo) {
            case "/patients/add":
                addPatient(request, response);
                break;
            case "/patients/update":
                updatePatient(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/medecin/dashboard");
                break;
        }
    }
    
    private void showDashboard(HttpServletRequest request, HttpServletResponse response, Medecin medecin) 
            throws ServletException, IOException {
        
        // Récupérer les rendez-vous du médecin
        request.setAttribute("rendezVousList", 
            rendezVousService.getRendezVousByMedecin(medecin.getId()));
        
        // Récupérer tous les patients
        request.setAttribute("patientsList", patientService.getAllPatients());
        
        request.getRequestDispatcher("/WEB-INF/views/dashboardMedecin.jsp")
            .forward(request, response);
    }
    
    private void showPatients(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        List<Patient> patients = patientService.getAllPatients();
        request.setAttribute("patients", patients);
        
        request.getRequestDispatcher("/WEB-INF/views/patients.jsp")
            .forward(request, response);
    }
    
    private void showAddPatientForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/addPatient.jsp")
            .forward(request, response);
    }
    
    private void showEditPatientForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam != null) {
            int id = Integer.parseInt(idParam);
            Patient patient = patientService.getPatientById(id);
            request.setAttribute("patient", patient);
        }
        
        request.getRequestDispatcher("/WEB-INF/views/editPatient.jsp")
            .forward(request, response);
    }
    
    private void addPatient(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String nom = request.getParameter("nom");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String adresse = request.getParameter("adresse");
        String telephone = request.getParameter("telephone");
        
        if (nom == null || email == null || password == null || 
            nom.isEmpty() || email.isEmpty() || password.isEmpty()) {
            request.setAttribute("error", "Tous les champs obligatoires doivent être remplis");
            request.getRequestDispatcher("/WEB-INF/views/addPatient.jsp")
                .forward(request, response);
            return;
        }
        
        if (patientService.isEmailAlreadyRegistered(email)) {
            request.setAttribute("error", "Cet email est déjà utilisé");
            request.getRequestDispatcher("/WEB-INF/views/addPatient.jsp")
                .forward(request, response);
            return;
        }
        
        Patient patient = new Patient(nom, email, password, adresse, telephone);
        patientService.registerPatient(patient);
        
        response.sendRedirect(request.getContextPath() + "/medecin/patients");
    }
    
    private void updatePatient(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        String nom = request.getParameter("nom");
        String email = request.getParameter("email");
        String adresse = request.getParameter("adresse");
        String telephone = request.getParameter("telephone");
        String password = request.getParameter("password");
        
        Patient patient = patientService.getPatientById(id);
        if (patient != null) {
            patient.setNom(nom);
            patient.setEmail(email);
            patient.setAdresse(adresse);
            patient.setTelephone(telephone);
            
            if (password != null && !password.isEmpty()) {
                patient.setPassword(password);
            }
            
            patientService.updatePatient(patient);
        }
        
        response.sendRedirect(request.getContextPath() + "/medecin/patients");
    }
    
    private void deletePatient(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam != null) {
            int id = Integer.parseInt(idParam);
            patientService.deletePatient(id);
        }
        
        response.sendRedirect(request.getContextPath() + "/medecin/patients");
    }
}
