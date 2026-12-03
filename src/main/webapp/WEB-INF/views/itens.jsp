<%@ include file="_topo.jspf" %>

<div class="titulo-linha">
    <h1>Acervo</h1>
    <a class="botao primario" href="${ctx}/itens?acao=novo">+ Novo item</a>
</div>

<table>
    <thead>
    <tr><th>#</th><th>Tipo</th><th>Título</th><th>Ano</th><th>Detalhes</th><th>Situação</th></tr>
    </thead>
    <tbody>
    <c:forEach var="item" items="${itens}">
        <tr>
            <td>${item.id}</td>
            <%-- getTipo() e getDetalhes() são abstratos: cada subclasse responde de um jeito --%>
            <td><span class="tag">${item.tipo}</span></td>
            <td><c:out value="${item.titulo}" /></td>
            <td>${item.ano}</td>
            <td><c:out value="${item.detalhes}" /></td>
            <td>
                <c:choose>
                    <c:when test="${item.disponivel}"><span class="ok">Disponível</span></c:when>
                    <c:otherwise><span class="texto-erro">Emprestado</span></c:otherwise>
                </c:choose>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty itens}">
        <tr><td colspan="6" class="vazio">Nenhum item cadastrado.</td></tr>
    </c:if>
    </tbody>
</table>

<%@ include file="_rodape.jspf" %>
