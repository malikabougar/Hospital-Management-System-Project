<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mes Rendez-vous</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <style>
        .navbar-custom.medecin {
            background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
        }
        .navbar-custom.patient {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        }
        .card-custom {
            border: none;
            border-radius: 10px;
            box-shadow: 0 4px 6px rgba(0,0,0,0.1);
        }
        .badge-pending { background-color: #ffc107; }
        .badge-confirmed { background-color: #28a745; }
        .badge-cancelled { background-color: #dc3545; }
        .badge-completed { background-color: #6c757d; }
    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark navbar-custom ${sessionScope.userType}">
        <div class="container-fluid">
            <a class="navbar-brand" href="#">
                <i class="fas fa-hospital"></i> SGH - 
                <c:choose>
                    <c:when test="${sessionScope.userType == 'medecin'}">Médecin</c:when>
                    <c:otherwise>Patient</c:otherwise>
                </c:choose>
            </a>
            <div class="collapse navbar-collapse">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/${sessionScope.userType}/dashboard">
                            <i class="fas fa-home"></i> Accueil
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/rendezvous/list">
                            <i class="fas fa-calendar-alt"></i> Rendez-vous
                        </a>
                    </li>
                </ul>
                <ul class="navbar-nav">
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
        <div class="card card-custom">
            <div class="card-header bg-white">
                <div class="d-flex justify-content-between align-items-center">
                    <h4 class="mb-0"><i class="fas fa-calendar-alt"></i> Mes Rendez-vous</h4>
                    <a href="${pageContext.request.contextPath}/rendezvous/add" class="btn btn-primary">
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
                                Créer un rendez-vous
                            </a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="table-responsive">
                            <table class="table table-hover">
                                <thead class="table-light">
                                    <tr>
                                        <th>Date</th>
                                        <c:choose>
                                            <c:when test="${sessionScope.userType == 'medecin'}">
                                                <th>Patient</th>
                                            </c:when>
                                            <c:otherwise>
                                                <th>Médecin</th>
                                                <th>Spécialité</th>
                                            </c:otherwise>
                                        </c:choose>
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
                                            <c:choose>
                                                <c:when test="${sessionScope.userType == 'medecin'}">
                                                    <td><i class="fas fa-user"></i> ${rdv.patient.nom}</td>
                                                </c:when>
                                                <c:otherwise>
                                                    <td><i class="fas fa-user-md"></i> ${rdv.medecin.nom}</td>
                                                    <td>${rdv.medecin.specialite}</td>
                                                </c:otherwise>
                                            </c:choose>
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
                                                    <c:if test="${sessionScope.userType == 'medecin' && rdv.statut == 'PENDING'}">
                                                        <a href="${pageContext.request.contextPath}/rendezvous/confirm?id=${rdv.id}" 
                                                           class="btn btn-success" title="Confirmer">
                                                            <i class="fas fa-check"></i>
                                                        </a>
                                                    </c:if>
                                                    <c:if test="${sessionScope.userType == 'medecin' && rdv.statut == 'CONFIRMED'}">
                                                        <a href="${pageContext.request.contextPath}/rendezvous/complete?id=${rdv.id}" 
                                                           class="btn btn-info" title="Terminer">
                                                            <i class="fas fa-check-double"></i>
                                                        </a>
                                                    </c:if>
                                                    <c:if test="${rdv.statut != 'COMPLETED' && rdv.statut != 'CANCELLED'}">
                                                        <a href="${pageContext.request.contextPath}/rendezvous/edit?id=${rdv.id}" 
                                                           class="btn btn-warning" title="Modifier">
                                                            <i class="fas fa-edit"></i>
                                                        </a>
                                                    </c:if>
                                                    <a href="${pageContext.request.contextPath}/rendezvous/delete?id=${rdv.id}" 
                                                       class="btn btn-danger" 
                                                       onclick="return confirm('Voulez-vous vraiment supprimer ce rendez-vous?')" title="Supprimer">
                                                        <i class="fas fa-trash"></i>
                                                    </a>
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
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
