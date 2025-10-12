<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="menu.jsp" />

<html>
<head>
    <title>Serviços Monitorados</title>
</head>
<body>
<h2>Lista de Serviços</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Nome</th>
        <th>Tipo</th>
        <th>Status</th>
        <th>Responsável</th>
    </tr>
    <c:forEach var="servico" items="${servicos}">
        <tr>
            <td>${servico.id}</td>
            <td>${servico.nome}</td>
            <td>${servico.tipo}</td>
            <td>${servico.status}</td>
            <td>${servico.responsavel}</td>
        </tr>
    </c:forEach>
</table>

<h3>Cadastrar Novo Serviço</h3>
<form action="servico" method="post">
    <label>Nome:</label><input type="text" name="nome"/><br/>
    <label>Tipo:</label><input type="text" name="tipo"/><br/>
    <label>Status:</label><input type="text" name="status"/><br/>
    <label>Responsável:</label><input type="text" name="responsavel"/><br/>
    <input type="submit" value="Cadastrar"/>
</form>

</body>
</html>