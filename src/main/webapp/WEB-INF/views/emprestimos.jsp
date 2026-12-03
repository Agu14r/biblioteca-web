<%@ include file="_topo.jspf" %>

<div class="titulo-linha">
    <h1>Empréstimos</h1>
    <a class="botao primario" href="${ctx}/emprestimos?acao=novo">+ Novo empréstimo</a>
</div>

<table>
    <thead>
    <tr><th>#</th><th>Item</th><th>Usuário</th><th>Emprestado em</th><th>Devolver até</th><th>Devolução / Multa</th></tr>
    </thead>
    <tbody>
    <c:forEach var="e" items="${emprestimos}">
        <tr class="${e.atrasado ? 'atrasado' : ''}">
            <td>${e.id}</td>
            <td><c:out value="${e.item.titulo}" /> <span class="tag">${e.item.tipo}</span></td>
            <td><c:out value="${e.usuario.nome}" /> <span class="tag">${e.usuario.tipo}</span></td>
            <td>${e.dataEmprestimoFormatada}</td>
            <td>
                ${e.dataPrevistaFormatada}
                <c:if test="${e.atrasado}"><span class="texto-erro">(atrasado)</span></c:if>
            </td>
            <td>
                <c:choose>
                    <c:when test="${e.ativo}">
                        <form method="post" action="${ctx}/emprestimos" class="inline">
                            <input type="hidden" name="acao" value="devolver">
                            <input type="hidden" name="id" value="${e.id}">
                            <input type="date" name="data" value="${hoje}">
                            <button class="botao pequeno" type="submit">Devolver</button>
                        </form>
                    </c:when>
                    <c:otherwise>
                        ${e.dataDevolucaoFormatada} &middot;
                        <fmt:setLocale value="pt_BR" />
                        <fmt:formatNumber value="${e.multa}" type="currency" />
                    </c:otherwise>
                </c:choose>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty emprestimos}">
        <tr><td colspan="6" class="vazio">Nenhum empréstimo registrado.</td></tr>
    </c:if>
    </tbody>
</table>

<p class="nota">Multas: Livro R$ 1,00/dia &middot; Revista R$ 0,50/dia &middot; DVD R$ 5,00 + R$ 2,00/dia &middot; Professores pagam 50%.</p>

<%@ include file="_rodape.jspf" %>
