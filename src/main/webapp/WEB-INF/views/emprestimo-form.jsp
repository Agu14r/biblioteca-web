<%@ include file="_topo.jspf" %>

<h1>Novo empréstimo</h1>

<form method="post" action="${ctx}/emprestimos" class="formulario" novalidate>
    <input type="hidden" name="acao" value="emprestar">

    <label>Usuário
        <select name="usuarioId">
            <option value="">-- selecione --</option>
            <c:forEach var="u" items="${usuarios}">
                <option value="${u.id}" ${param.usuarioId == u.id ? 'selected' : ''}>
                    <c:out value="${u.nome}" /> (${u.tipo})
                </option>
            </c:forEach>
        </select>
    </label>

    <label>Item disponível
        <select name="itemId">
            <option value="">-- selecione --</option>
            <c:forEach var="i" items="${itensDisponiveis}">
                <option value="${i.id}" ${param.itemId == i.id ? 'selected' : ''}>
                    ${i.tipo}: <c:out value="${i.titulo}" />
                </option>
            </c:forEach>
        </select>
    </label>

    <div class="acoes">
        <button class="botao primario" type="submit">Emprestar</button>
        <a class="botao" href="${ctx}/emprestimos">Cancelar</a>
    </div>
</form>

<%@ include file="_rodape.jspf" %>
