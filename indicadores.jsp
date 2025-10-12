<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<jsp:include page="menu.jsp" />

<html>
<head><title>Registrar Indicador</title></head>
<body>
<h2>Registrar Indicador de Disponibilidade</h2>

<form action="indicador" method="post">
    <label>ID do Serviço:</label><input type="number" name="servicoId"/><br/>
    <label>Tipo:</label>
    <select name="tipo">
        <option value="SLA">SLA</option>
        <option value="MTBF">MTBF</option>
        <option value="MTTR">MTTR</option>
    </select><br/>
    <label>Valor:</label><input type="text" name="valor"/><br/>
    <label>Meta:</label><input type="text" name="meta"/><br/>
    <label>Período Início:</label><input type="date" name="periodoInicio"/><br/>
    <label>Período Fim:</label><input type="date" name="periodoFim"/><br/>
    <input type="submit" value="Registrar"/>
</form>

</body>
</html>
