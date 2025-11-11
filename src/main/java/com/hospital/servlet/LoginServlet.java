package com.hospital.servlet;

import com.hospital.entities.Medecin;
import com.hospital.entities.Patient;
import com.hospital.service.MedecinService;
import com.hospital.service.PatientService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    private PatientService patientService;
    private MedecinService medecinService;
    
    @Override
    public void init() throws ServletException {
        patientService = new PatientService();
        medecinService = new MedecinService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String userType = request.getParameter("userType");
        
        HttpSession session = request.getSession();
        
        if (userType == null || email == null || password == null) {
            request.setAttribute("error", "Tous les champs sont obligatoires");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            return;
        }
        
        if (userType.equals("medecin")) {
            Medecin medecin = medecinService.authenticateMedecin(email, password);
            if (medecin != null) {
                session.setAttribute("user", medecin);
                session.setAttribute("userType", "medecin");
                response.sendRedirect(request.getContextPath() + "/medecin/dashboard");
            } else {
                request.setAttribute("error", "Email ou mot de passe incorrect");
                request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            }
        } else if (userType.equals("patient")) {
            Patient patient = patientService.authenticatePatient(email, password);
            if (patient != null) {
                session.setAttribute("user", patient);
                session.setAttribute("userType", "patient");
                response.sendRedirect(request.getContextPath() + "/patient/dashboard");
            } else {
                request.setAttribute("error", "Email ou mot de passe incorrect");
                request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            }
        } else {
            request.setAttribute("error", "Type d'utilisateur invalide");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
    }
}
