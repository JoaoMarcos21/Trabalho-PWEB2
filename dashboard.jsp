<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="menu.jsp" />

<html>
<head>
    <title>Dashboard de Disponibilidade</title>
    <style>
        table { border-collapse: collapse; width: 100%; margin-bottom: 20px; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        h2 { margin-top: 40px; }
    </style>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>
    <h1>Dashboard de Gestão da Disponibilidade</h1>

    <h2>Serviços Monitorados</h2>
    <table>
        <tr>
            <th>ID</th><th>Nome</th><th>Tipo</th><th>Status</th><th>Responsável</th>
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

    <h2>Indicadores de Disponibilidade</h2>
    <table>
        <tr>
            <th>Serviço</th><th>Tipo</th><th>Valor</th><th>Meta</th><th>Período</th>
        </tr>
        <c:forEach var="indicador" items="${indicadores}">
            <tr>
                <td>${indicador.servicoId}</td>
                <td>${indicador.tipo}</td>
                <td>${indicador.valor}</td>
                <td>${indicador.meta}</td>
                <td>${indicador.periodoInicio} a ${indicador.periodoFim}</td>
            </tr>
        </c:forEach>
    </table>

    <h2>Eventos de Indisponibilidade</h2>
    <table>
        <tr>
            <th>Serviço</th><th>Causa</th><th>Impacto</th><th>Duração</th><th>Status</th><th>Data</th>
        </tr>
        <c:forEach var="evento" items="${eventos}">
            <tr>
                <td>${evento.servicoId}</td>
                <td>${evento.causa}</td>
                <td>${evento.impacto}</td>
                <td>${evento.duracao} min</td>
                <td>${evento.status}</td>
                <td>${evento.dataOcorrencia}</td>
            </tr>
        </c:forEach>
    </table>

    <h2>Ações Corretivas/Preventivas</h2>
    <table>
        <tr>
            <th>Evento</th><th>Tipo</th><th>Responsável</th><th>Prazo</th><th>Status</th>
        </tr>
        <c:forEach var="acao" items="${acoes}">
            <tr>
                <td>${acao.eventoId}</td>
                <td>${acao.tipo}</td>
                <td>${acao.responsavel}</td>
                <td>${acao.prazo}</td>
                <td>${acao.status}</td>
            </tr>
        </c:forEach>
    </table>
    <h2>Indicadores SLA por Serviço</h2>
<canvas id="slaChart" width="600" height="300"></canvas>

<script>
    const slaData = {
        labels: [
            <c:forEach var="indicador" items="${indicadores}">
                <c:if test="${indicador.tipo == 'SLA'}">
                    '${indicador.servicoId}',
                </c:if>
            </c:forEach>
        ],
        datasets: [{
            label: 'SLA (%)',
            data: [
                <c:forEach var="indicador" items="${indicadores}">
                    <c:if test="${indicador.tipo == 'SLA'}">
                        ${indicador.valor},
                    </c:if>
                </c:forEach>
            ],
            backgroundColor: 'rgba(54, 162, 235, 0.6)'
        }]
    };

    const slaConfig = {
        type: 'bar',
        data: slaData,
        options: {
            scales: {
                y: { beginAtZero: true, max: 100 }
            }
        }
    };

    new Chart(document.getElementById('slaChart'), slaConfig);
</script>
    
</body>
</html>
