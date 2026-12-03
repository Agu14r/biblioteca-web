<%@ include file="_topo.jspf" %>

<div class="titulo-linha">
    <h1>Usuários</h1>
    <a class="botao primario" href="${ctx}/usuarios?acao=novo">+ Novo usuário</a>
</div>

<table>
    <thead>
    <tr><th>#</th><th>Tipo</th><th>Nome</th><th>E-mail</th><th>Cidade/UF</th><th>Prazo</th><th>Limite</th></tr>
    </thead>
    <tbody>
    <c:forEach var="u" items="${usuarios}">
        <tr>
            <td>${u.id}</td>
            <td><span class="tag">${u.tipo}</span></td>
            <td><c:out value="${u.nome}" /></td>
            <td><c:out value="${u.email}" /></td>
            <%-- composição: o endereço é acessado através do usuário --%>
            <td><c:out value="${u.endereco.cidade}" />/${u.endereco.uf}</td>
            <td>${u.prazoDias} dias</td>
            <td>${u.limiteEmprestimos} itens</td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<%@ include file="_rodape.jspf" %>
