<% request.setAttribute("titulo", "Producción"); %>
<%@ include file="encabezado.jspf" %>
<h1 class="h3 mb-4">Producción</h1>

<c:if test="${not empty alertas}">
    <div class="alert alert-warning">
        Hay <strong>${alertas.size()}</strong> insumo(s) en nivel mínimo:
        <c:forEach var="i" items="${alertas}" varStatus="estado"><c:out value="${i.nombre}"/><c:if test="${not estado.last}">, </c:if></c:forEach>.
    </div>
</c:if>

<div class="card shadow-sm">
    <div class="card-header">Registrar producción y existencia de producto terminado</div>
    <div class="table-responsive">
        <table class="table align-middle mb-0">
            <thead><tr><th>Producto</th><th>Existencia</th><th>Piezas producidas</th></tr></thead>
            <tbody>
            <c:forEach var="p" items="${productos}">
                <tr>
                    <td><c:out value="${p.nombre}"/></td>
                    <td><strong>${p.existencia}</strong> pieza(s)</td>
                    <td>
                        <form method="post" action="${pageContext.request.contextPath}/app/produccion" class="d-flex gap-2">
                            <input type="hidden" name="productoId" value="${p.id}">
                            <input class="form-control form-control-sm" name="piezas" placeholder="Piezas" style="width: 110px" required>
                            <button class="btn btn-sm btn-dark" type="submit">Registrar</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty productos}">
                <tr><td colspan="3" class="text-center text-muted py-4">Primero crea un producto con su receta.</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>
</div>
<p class="text-muted mt-3">Al registrar producción se descuentan de inventario los insumos de la receta. Si falta alguno, no se descuenta nada.</p>
<%@ include file="pie.jspf" %>
