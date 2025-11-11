<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard Patient</title>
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
        .badge-pending {
            background-color: #ffc107;
        }
        .badge-confirmed {
            background-color: #28a745;
        }
        .badge-cancelled {
            background-color: #dc3545;
        }
        .badge-completed {
            background-color: #6c757d;
        }
    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark navbar-custom">
        <div class="container-fluid">
            <a class="navbar-brand" href="#">
                <i class="fas fa-hospital"></i> SGH - Patient
            </a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/patient/dashboard">
                            <i class="fas fa-home"></i> Accueil
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/patient/medecins">
                            <i class="fas fa-user-md"></i> Médecins
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/rendezvous/list">
                            <i class="fas fa-calendar-alt"></i> Mes Rendez-vous
                        </a>
                    </li>
                </ul>
                <ul class="navbar-nav">
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown" role="button" data-bs-toggle="dropdown">
                            <i class="fas fa-user"></i> ${sessionScope.user.nom}
                        </a>
                        <ul class="dropdown-menu">
                            <li><a class="dropdown-item" href="${pageContext.request.contextPath}/patient/profile">
                                <i class="fas fa-user-circle"></i> Mon Profil
                            </a></li>
                            <li><hr class="dropdown-divider"></li>
                            <li><a class="dropdown-item" href="${pageContext.request.contextPath}/logout">
                                <i class="fas fa-sign-out-alt"></i> Déconnexion
                            </a></li>
                        </ul>
                    </li>
                </ul>
            </div>
        </div>
    </nav>
    
    <div class="container mt-4">
        <div class="row mb-4">
            <div class="col-12">
                <h2><i class="fas fa-tachometer-alt"></i> Tableau de Bord</h2>
                <p class="text-muted">Bienvenue, ${sessionScope.user.nom}</p>
            </div>
        </div>
        
        <div class="row mb-4">
            <div class="col-md-4">
                <div class="card card-custom text-white bg-primary">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-calendar-check"></i> Rendez-vous</h5>
                        <h2 class="mb-0">${rendezVousList.size()}</h2>
                        <p class="mb-0">Total</p>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card card-custom text-white bg-success">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-check-circle"></i> Confirmés</h5>
                        <h2 class="mb-0">
                            <c:set var="confirmed" value="0"/>
                            <c:forEach items="${rendezVousList}" var="rdv">
                                <c:if test="${rdv.statut == 'CONFIRMED'}">
                                    <c:set var="confirmed" value="${confirmed + 1}"/>
                                </c:if>
                            </c:forEach>
                            ${confirmed}
                        </h2>
                        <p class="mb-0">Confirmés</p>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card card-custom text-white bg-warning">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-clock"></i> En attente</h5>
                        <h2 class="mb-0">
                            <c:set var="pending" value="0"/>
                            <c:forEach items="${rendezVousList}" var="rdv">
                                <c:if test="${rdv.statut == 'PENDING'}">
                                    <c:set var="pending" value="${pending + 1}"/>
                                </c:if>
                            </c:forEach>
                            ${pending}
                        </h2>
                        <p class="mb-0">En attente</p>
                    </div>
                </div>
            </div>
        </div>
        
        <div class="row">
            <div class="col-12">
                <div class="card card-custom">
                    <div class="card-header bg-white">
                        <div class="d-flex justify-content-between align-items-center">
                            <h5 class="mb-0"><i class="fas fa-calendar-alt"></i> Mes Rendez-vous</h5>
                            <a href="${pageContext.request.contextPath}/rendezvous/add" class="btn btn-primary btn-sm">
                                <i class="fas fa-plus"></i> Nouveau Rendez-vous
                            </a>
                        </div>
                    </div>
                    <div class="card-body">
                        <c:choose>
                            <c:when test="${empty rendezVousList}">
                                <div class="text-center py-5">
                                    <i class="fas fa-calendar-times fa-4x text-muted mb-3"></i>
                                    <p class="text-muted">Aucun rendez-vous pour le moment</p>
                                    <a href="${pageContext.request.contextPath}/rendezvous/add" class="btn btn-primary">
                                        Prendre un rendez-vous
                                    </a>
                                </div>
                            </c:when>
                            <c:otherwise>
                                <div class="table-responsive">
                                    <table class="table table-hover">
                                        <thead>
                                            <tr>
                                                <th>Date</th>
                                                <th>Médecin</th>
                                                <th>Spécialité</th>
                                                <th>Description</th>
                                                <th>Statut</th>
                                                <th>Actions</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach items="${rendezVousList}" var="rdv">
                                                <tr>
                                                    <td>
                                                        <fmt:formatDate value="${rdv.date}" pattern="dd/MM/yyyy HH:mm"/>
                                                    </td>
                                                    <td>${rdv.medecin.nom}</td>
                                                    <td>${rdv.medecin.specialite}</td>
                                                    <td>${rdv.description}</td>
                                                    <td>
                                                        <c:choose>
                                                            <c:when test="${rdv.statut == 'PENDING'}">
                                                                <span class="badge badge-pending">En attente</span>
                                                            </c:when>
                                                            <c:when test="${rdv.statut == 'CONFIRMED'}">
                                                                <span class="badge badge-confirmed">Confirmé</span>
                                                            </c:when>
                                                            <c:when test="${rdv.statut == 'CANCELLED'}">
                                                                <span class="badge badge-cancelled">Annulé</span>
                                                            </c:when>
                                                            <c:when test="${rdv.statut == 'COMPLETED'}">
                                                                <span class="badge badge-completed">Terminé</span>
                                                            </c:when>
                                                        </c:choose>
                                                    </td>
                                                    <td>
                                                        <div class="btn-group btn-group-sm">
                                                            <c:if test="${rdv.statut == 'PENDING' || rdv.statut == 'CONFIRMED'}">
                                                                <a href="${pageContext.request.contextPath}/rendezvous/edit?id=${rdv.id}" 
                                                                   class="btn btn-warning" title="Modifier">
                                                                    <i class="fas fa-edit"></i>
                                                                </a>
                                                                <a href="${pageContext.request.contextPath}/rendezvous/cancel?id=${rdv.id}" 
                                                                   class="btn btn-danger" 
                                                                   onclick="return confirm('Voulez-vous vraiment annuler ce rendez-vous?')" title="Annuler">
                                                                    <i class="fas fa-times"></i>
                                                                </a>
                                                            </c:if>
                                                        </div>
                                                    </td>
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
