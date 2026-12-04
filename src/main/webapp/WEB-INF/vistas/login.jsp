<% request.setAttribute("titulo", "Iniciar sesión"); %>
<%@ include file="encabezado.jspf" %>
<div class="row justify-content-center mt-5">
    <div class="col-md-5 col-lg-4">
        <div class="card shadow-sm">
            <div class="card-body p-4">
                <h1 class="h4 mb-1">Monte Aura</h1>
                <p class="text-muted">Control de insumos y producción</p>
                <c:if test="${not empty error}">
                    <div class="alert alert-danger"><c:out value="${error}"/></div>
                </c:if>
                <c:if test="${not empty aviso}">
                    <div class="alert alert-success"><c:out value="${aviso}"/></div>
                </c:if>
                <form method="post" action="${pageContext.request.contextPath}/login">
                    <div class="mb-3">
                        <label class="form-label" for="usuario">Usuario</label>
                        <input class="form-control" id="usuario" name="usuario" required autofocus>
                    </div>
                    <div class="mb-3">
                        <label class="form-label" for="clave">Contraseña</label>
                        <input class="form-control" id="clave" name="clave" type="password" required>
                    </div>
                    <button class="btn btn-dark w-100" type="submit">Entrar</button>
                </form>
            </div>
        </div>
    </div>
</div>
<%@ include file="pie.jspf" %>
