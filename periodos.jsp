<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<jsp:include page="menu.jsp" />

<html>
<head><title>Registrar Período</title></head>
<body>
<h2>Registrar Período de Atividade/Inatividade</h2>

<form action="periodo" method="post">
    <label>ID do Serviço:</label><input type="number" name="servicoId"/><br/>
    <label>Início:</label><input type="datetime-local" name="inicio"/><br/>
    <label>Fim:</label><input type="datetime-local" name="fim"/><br/>
    <label>Tipo:</label>
    <select name="tipo">
        <option value="ativo">Ativo</option>
        <option value="inativo">Inativo</option>
    </select><br/>
    <input type="submit" value="Registrar"/>
</form>

</body>
</html>
