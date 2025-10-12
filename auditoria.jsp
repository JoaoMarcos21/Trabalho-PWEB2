<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<jsp:include page="menu.jsp" />

<html>
<head><title>Auditoria de Consultas</title></head>
<body>
<h2>Registrar Consulta de Auditoria</h2>

<form action="auditoria" method="post">
    <label>ID do Serviço:</label><input type="number" name="servicoId"/><br/>
    <label>Filtro Aplicado:</label><input type="text" name="filtro"/><br/>
    <label>Resultado da Consulta:</label><textarea name="resultado" rows="4" cols="40"></textarea><br/>
    <input type="submit" value="Registrar Auditoria"/>
</form>

</body>
</html>
