<% request.setAttribute("titulo", "Inicio"); %>
<%@ include file="encabezado.jspf" %>
<h1 class="h3 mb-4">Inicio</h1>
<div class="row g-3 mb-4">
    <div class="col-md-6">
        <div class="card shadow-sm"><div class="card-body">
            <div class="text-muted">Insumos registrados</div>
            <div class="display-6">${totalInsumos}</div>
            <a href="${pageContext.request.contextPath}/app/insumos">Ver insumos</a>
        </div></div>
    </div>
    <div class="col-md-6">
        <div class="card shadow-sm"><div class="card-body">
            <div class="text-muted">Productos registrados</div>
            <div class="display-6">${totalProductos}</div>
            <a href="${pageContext.request.contextPath}/app/produccion">Registrar producción</a>
        </div></div>
    </div>
</div>
<div class="card shadow-sm">
    <div class="card-header">Insumos en nivel mínimo o por debajo</div>
    <div class="card-body">
        <c:choose>
            <c:when test="${empty alertas}">
                <p class="mb-0 text-success">Todos los insumos están por encima de su nivel mínimo.</p>
            </c:when>
            <c:otherwise>
                <table class="table table-sm mb-0">
                    <thead><tr><th>Insumo</th><th>Existencia</th><th>Mínimo</th></tr></thead>
                    <tbody>
                    <c:forEach var="i" items="${alertas}">
                        <tr class="table-warning">
                            <td><c:out value="${i.nombre}"/></td>
                            <td><fmt:formatNumber value="${i.existencia}" maxFractionDigits="2"/> <c:out value="${i.unidad}"/></td>
                            <td><fmt:formatNumber value="${i.stockMinimo}" maxFractionDigits="2"/> <c:out value="${i.unidad}"/></td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</div>
<%@ include file="pie.jspf" %>
