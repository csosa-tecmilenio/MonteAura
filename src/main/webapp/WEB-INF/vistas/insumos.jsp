<% request.setAttribute("titulo", "Insumos"); %>
<%@ include file="encabezado.jspf" %>
<h1 class="h3 mb-4">Insumos</h1>

<div class="card shadow-sm mb-4">
    <div class="card-header">Nuevo insumo</div>
    <div class="card-body">
        <form method="post" action="${pageContext.request.contextPath}/app/insumos" class="row g-3">
            <input type="hidden" name="accion" value="crear">
            <div class="col-md-4">
                <label class="form-label" for="nombre">Nombre</label>
                <input class="form-control" id="nombre" name="nombre" required>
            </div>
            <div class="col-md-3">
                <label class="form-label" for="categoria">Categoría</label>
                <select class="form-select" id="categoria" name="categoria">
                    <c:forEach var="c" items="${categorias}">
                        <option value="${c}"><c:out value="${c}"/></option>
                    </c:forEach>
                </select>
            </div>
            <div class="col-md-2">
                <label class="form-label" for="unidad">Unidad</label>
                <input class="form-control" id="unidad" name="unidad" placeholder="kg, pieza, ml" required>
            </div>
            <div class="col-md-2">
                <label class="form-label" for="stockMinimo">Stock mínimo</label>
                <input class="form-control" id="stockMinimo" name="stockMinimo" value="0" required>
            </div>
            <div class="col-md-1 d-flex align-items-end">
                <button class="btn btn-dark w-100" type="submit">Crear</button>
            </div>
        </form>
    </div>
</div>

<div class="card shadow-sm">
    <div class="card-header">Existencias</div>
    <div class="table-responsive">
        <table class="table align-middle mb-0">
            <thead>
                <tr>
                    <th>Insumo</th><th>Categoría</th><th>Existencia</th><th>Mínimo</th><th>Estado</th>
                    <th>Entrada / salida</th><th></th>
                </tr>
            </thead>
            <tbody>
            <c:forEach var="i" items="${insumos}">
                <tr class="${i.estaEnMinimo() ? 'table-warning' : ''}">
                    <td><c:out value="${i.nombre}"/></td>
                    <td><c:out value="${i.categoria}"/></td>
                    <td><fmt:formatNumber value="${i.existencia}" maxFractionDigits="2"/> <c:out value="${i.unidad}"/></td>
                    <td><fmt:formatNumber value="${i.stockMinimo}" maxFractionDigits="2"/> <c:out value="${i.unidad}"/></td>
                    <td>
                        <c:choose>
                            <c:when test="${i.estaEnMinimo()}"><span class="badge text-bg-warning">En mínimo</span></c:when>
                            <c:otherwise><span class="badge text-bg-success">Suficiente</span></c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <form method="post" action="${pageContext.request.contextPath}/app/insumos" class="d-flex gap-1">
                            <input type="hidden" name="id" value="${i.id}">
                            <input class="form-control form-control-sm" name="cantidad" placeholder="Cantidad" style="width: 100px" required>
                            <button class="btn btn-sm btn-success" name="accion" value="entrada" type="submit">Entrada</button>
                            <button class="btn btn-sm btn-secondary" name="accion" value="salida" type="submit">Salida</button>
                        </form>
                    </td>
                    <td>
                        <form method="post" action="${pageContext.request.contextPath}/app/insumos"
                              onsubmit="return confirm('¿Eliminar este insumo?');">
                            <input type="hidden" name="id" value="${i.id}">
                            <button class="btn btn-sm btn-outline-danger" name="accion" value="eliminar" type="submit">Eliminar</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty insumos}">
                <tr><td colspan="7" class="text-center text-muted py-4">Todavía no hay insumos registrados.</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>
</div>
<%@ include file="pie.jspf" %>
