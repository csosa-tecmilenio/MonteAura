<% request.setAttribute("titulo", "Productos"); %>
<%@ include file="encabezado.jspf" %>
<h1 class="h3 mb-4">Productos y recetas</h1>

<div class="card shadow-sm mb-4">
    <div class="card-header">Nuevo producto</div>
    <div class="card-body">
        <c:choose>
        <c:when test="${empty insumos}">
            <p class="mb-0 text-muted">Primero registra insumos en la pantalla de Insumos para poder armar una receta.</p>
        </c:when>
        <c:otherwise>
        <form method="post" action="${pageContext.request.contextPath}/app/productos">
            <div class="mb-3">
                <label class="form-label" for="nombre">Nombre del producto</label>
                <input class="form-control" id="nombre" name="nombre" value="<c:out value="${param.nombre}"/>" required>
            </div>
            <p class="mb-2">Cantidad de cada insumo por pieza (deja en blanco los que no use):</p>
            <div class="row g-2 mb-3">
                <c:forEach var="i" items="${insumos}">
                    <c:set var="campo" value="cantidad_${i.id}"/>
                    <div class="col-md-6">
                        <div class="input-group">
                            <span class="input-group-text" style="min-width: 60%"><c:out value="${i.nombre}"/></span>
                            <input class="form-control" name="${campo}" value="<c:out value="${param[campo]}"/>" placeholder="no lo usa">
                            <span class="input-group-text"><c:out value="${i.unidad}"/></span>
                        </div>
                    </div>
                </c:forEach>
            </div>
            <button class="btn btn-dark" type="submit">Crear producto</button>
        </form>
        </c:otherwise>
        </c:choose>
    </div>
</div>

<div class="card shadow-sm">
    <div class="card-header">Productos registrados</div>
    <div class="table-responsive">
        <table class="table align-middle mb-0">
            <thead><tr><th>Producto</th><th>Receta por pieza</th><th>Existencia</th></tr></thead>
            <tbody>
            <c:forEach var="p" items="${productos}">
                <tr>
                    <td><c:out value="${p.nombre}"/></td>
                    <td>
                        <c:forEach var="ing" items="${p.ingredientes}">
                            <div><c:out value="${ing}"/></div>
                        </c:forEach>
                    </td>
                    <td>${p.existencia} pieza(s)</td>
                </tr>
            </c:forEach>
            <c:if test="${empty productos}">
                <tr><td colspan="3" class="text-center text-muted py-4">Todavía no hay productos registrados.</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>
</div>
<%@ include file="pie.jspf" %>
