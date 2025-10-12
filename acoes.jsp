<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<jsp:include page="menu.jsp" />
<html>
<head><title>Registrar Ação Corretiva</title></head>
<body>
<h2>Registrar Ação Corretiva ou Preventiva</h2>

<form action="acao" method="post">
    <label>ID do Evento:</label><input type="number" name="eventoId"/><br/>
    <label>Tipo:</label><input type="text" name="tipo"/><br/>
    <label>Responsável:</label><input type="text" name="responsavel"/><br/>
    <label>Prazo:</label><input type="date" name="prazo"/><br/>
    <label>Status:</label><input type="text" name="status"/><br/>
    <input type="submit" value="Registrar"/>
</form>

</body>
</html>
