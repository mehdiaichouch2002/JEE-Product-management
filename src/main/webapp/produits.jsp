<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%-- COUCHE WEB — vue unique : recherche + formulaire + tableau (CRUD). --%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Gestion des produits</title>
    <%-- Bootstrap servi localement depuis le dossier css/ --%>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<c:set var="ctx" value="${pageContext.request.contextPath}"/>

<div class="container my-5">
    <div class="card shadow-sm">
        <div class="card-header bg-primary text-white fs-5">
            Recherche des produits
        </div>

        <div class="card-body">

            <%-- 1) Recherche par mot-clé : GET /chercher.do --%>
            <form action="${ctx}/chercher.do" method="get" class="row g-2 align-items-center mb-4">
                <div class="col-auto">
                    <label for="motCle" class="col-form-label">Mot Clé</label>
                </div>
                <div class="col-auto">
                    <input type="text" id="motCle" name="motCle" value="${model.motCle}"
                           class="form-control" placeholder="ex: Imprimante">
                </div>
                <div class="col-auto">
                    <button type="submit" class="btn btn-primary">Chercher</button>
                </div>
            </form>

            <%-- 2) Formulaire Ajout / Modification : POST /saveProduit.do
                    Si model.produit.id existe -> modification, sinon -> ajout. --%>
            <form action="${ctx}/saveProduit.do" method="post" class="row g-2 align-items-end mb-4">
                <input type="hidden" name="id" value="${model.produit.id}">
                <div class="col-md-5">
                    <label class="form-label">Désignation</label>
                    <input type="text" name="designation" class="form-control"
                           value="${model.produit.designation}" required>
                </div>
                <div class="col-md-3">
                    <label class="form-label">Prix</label>
                    <input type="number" step="any" name="prix" class="form-control"
                           value="${model.produit.prix}" required>
                </div>
                <div class="col-md-2">
                    <label class="form-label">Quantité</label>
                    <input type="number" name="quantite" class="form-control"
                           value="${model.produit.quantite}" required>
                </div>
                <div class="col-md-2">
                    <button type="submit" class="btn btn-success w-100">
                        <c:choose>
                            <c:when test="${not empty model.produit.id}">Modifier</c:when>
                            <c:otherwise>Ajouter</c:otherwise>
                        </c:choose>
                    </button>
                </div>
            </form>

            <%-- 3) Tableau des produits + actions Editer / Supprimer --%>
            <table class="table table-striped align-middle">
                <thead>
                    <tr>
                        <th>ID</th><th>Désignation</th><th>Prix</th>
                        <th>Quantité</th><th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="p" items="${model.produits}">
                        <tr>
                            <td>${p.id}</td>
                            <td>${p.designation}</td>
                            <td><fmt:formatNumber value="${p.prix}" minFractionDigits="1"/></td>
                            <td>${p.quantite}</td>
                            <td>
                                <a href="${ctx}/editer.do?id=${p.id}"
                                   class="btn btn-sm btn-warning">Editer</a>
                                <a href="${ctx}/supprimer.do?id=${p.id}"
                                   class="btn btn-sm btn-danger"
                                   onclick="return confirm('Supprimer ce produit ?');">Supprimer</a>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty model.produits}">
                        <tr><td colspan="5" class="text-center text-muted">Aucun produit trouvé.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

</body>
</html>
