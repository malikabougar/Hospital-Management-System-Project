<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Nouveau Rendez-vous</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <style>
        body {
            background: #f8f9fa;
        }
        .card-custom {
            border: none;
            border-radius: 10px;
            box-shadow: 0 4px 6px rgba(0,0,0,0.1);
        }
    </style>
</head>
<body>
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-8">
                <div class="card card-custom">
                    <div class="card-header bg-primary text-white">
                        <h4 class="mb-0"><i class="fas fa-calendar-plus"></i> Nouveau Rendez-vous</h4>
                    </div>
                    <div class="card-body">
                        <c:if test="${not empty error}">
                            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                                <i class="fas fa-exclamation-circle"></i> ${error}
                                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                            </div>
                        </c:if>
                        
                        <form action="${pageContext.request.contextPath}/rendezvous/add" method="post">
                            <div class="row">
                                <c:choose>
                                    <c:when test="${sessionScope.userType == 'patient'}">
                                        <div class="col-md-12 mb-3">
                                            <label for="medecinId" class="form-label">Médecin *</label>
                                            <select class="form-select" id="medecinId" name="medecinId" required>
                                                <option value="">Sélectionnez un médecin</option>
                                                <c:forEach items="${medecins}" var="medecin">
                                                    <option value="${medecin.id}">
                                                        Dr. ${medecin.nom} - ${medecin.specialite}
                                                    </option>
                                                </c:forEach>
                                            </select>
                                        </div>
                                    </c:when>
                                    <c:otherwise>
                                        <div class="col-md-12 mb-3">
                                            <label for="patientId" class="form-label">Patient *</label>
                                            <select class="form-select" id="patientId" name="patientId" required>
                                                <option value="">Sélectionnez un patient</option>
                                                <c:forEach items="${patients}" var="patient">
                                                    <option value="${patient.id}">
                                                        ${patient.nom} - ${patient.email}
                                                    </option>
                                                </c:forEach>
                                            </select>
                                        </div>
                                    </c:otherwise>
                                </c:choose>
                                
                                <div class="col-md-12 mb-3">
                                    <label for="date" class="form-label">Date et Heure *</label>
                                    <input type="datetime-local" class="form-control" id="date" name="date" required>
                                </div>
                                
                                <div class="col-md-12 mb-3">
                                    <label for="description" class="form-label">Description</label>
                                    <textarea class="form-control" id="description" name="description" 
                                              rows="4" placeholder="Motif de la consultation..."></textarea>
                                </div>
                            </div>
                            
                            <div class="d-flex justify-content-between">
                                <a href="${pageContext.request.contextPath}/rendezvous/list" class="btn btn-secondary">
                                    <i class="fas fa-arrow-left"></i> Retour
                                </a>
                                <button type="submit" class="btn btn-primary">
                                    <i class="fas fa-save"></i> Enregistrer
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
