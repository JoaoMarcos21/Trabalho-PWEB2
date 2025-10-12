<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<html>
<head>
    <style>
        nav {
            background-color: #333;
            padding: 10px;
        }
        nav a {
            color: white;
            margin-right: 15px;
            text-decoration: none;
            font-weight: bold;
        }
        nav a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
<nav>
    <a href="servico?acao=listar">Serviços</a>
    <a href="jsp/periodos.jsp">Períodos</a>
    <a href="jsp/indicadores.jsp">Indicadores</a>
    <a href="jsp/eventos.jsp">Eventos</a>
    <a href="jsp/acoes.jsp">Ações</a>
    <a href="jsp/auditoria.jsp">Auditoria</a>
    <a href="dashboard">Dashboard</a>
</nav>
</body>
</html>
