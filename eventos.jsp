<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<jsp:include page="menu.jsp" />

<html>
<head><title>Registrar Evento</title></head>
<body>
<h2>Registrar Evento de Indisponibilidade</h2>

<form action="evento" method="post">
    <label>ID do Serviço:</label><input type="number" name="servicoId"/><br/>
    <label>Causa:</label><input type="text" name="causa"/><br/>
    <label>Impacto:</label><input type="text" name="impacto"/><br/>
    <label>Duração (minutos):</label><input type="number" name="duracao"/><br/>
    <label>Status:</label><input type="text" name="status"/><br/>
    <label>Data da Ocorrência:</label><input type="datetime-local" name="dataOcorrencia"/><br/>
    <input type="submit" value="Registrar"/>
</form>

</body>
</html>
