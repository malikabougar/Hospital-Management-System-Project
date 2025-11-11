<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des Médecins</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <style>
        .navbar-custom {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        }
        .card-custom {
            border: none;
            border-radius: 10px;
            box-shadow: 0 4px 6px rgba(0,0,0,0.1);
            transition: transform 0.3s;
        }
        .card-custom:hover {
            transform: translateY(-5px);
        }
    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark navbar-custom">
        <div class="container-fluid">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/patient/dashboard">
                <i class="fas fa-hospital"></i> SGH - Patient
            </a>
            <div class="collapse navbar-collapse">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/patient/dashboard">
                            <i class="fas fa-home"></i> Accueil
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/logout">
                            <i class="fas fa-sign-out-alt"></i> Déconnexion
                        </a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>
    
    <div class="container mt-4">
        <h2 class="mb-4"><i class="fas fa-user-md"></i> Nos Médecins</h2>
        
        <div class="row">
            <c:forEach items="${medecins}" var="medecin">
                <div class="col-md-6 col-lg-4 mb-4">
                    <div class="card card-custom h-100">
                        <div class="card-body">
                            <div class="text-center mb-3">
                                <i class="fas fa-user-md fa-4x text-primary"></i>
                            </div>
                            <h5 class="card-title text-center">Dr. ${medecin.nom}</h5>
                            <p class="text-center text-muted mb-3">${medecin.specialite}</p>
                            <hr>
                            <p class="mb-2">
                                <i class="fas fa-envelope text-primary"></i> 
                                <small>${medecin.email}</small>
                            </p>
                            <p class="mb-3">
                                <i class="fas fa-phone text-primary"></i> 
                                <small>${medecin.telephone}</small>
                            </p>
                            <div class="text-center">
                                <a href="${pageContext.request.contextPath}/rendezvous/add" 
                                   class="btn btn-primary btn-sm w-100">
                                    <i class="fas fa-calendar-plus"></i> Prendre Rendez-vous
                                </a>
                            </div>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
