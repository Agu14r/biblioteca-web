<%@ include file="/WEB-INF/views/_topo.jspf" %>

<%-- JavaBean criado e lido direto na JSP, sem Servlet no meio --%>
<jsp:useBean id="resumo" class="br.edu.biblioteca.bean.ResumoBean" scope="request" />

<h1><jsp:getProperty name="resumo" property="nomeBiblioteca" /></h1>
<p class="sub">Controle de acervo, usuários e empréstimos.</p>

<section class="cards">
    <a class="card" href="${ctx}/itens">
        <span class="numero"><jsp:getProperty name="resumo" property="totalItens" /></span>
        <span>itens no acervo</span>
        <small>${resumo.itensDisponiveis} disponíveis</small>
    </a>
    <a class="card" href="${ctx}/usuarios">
        <span class="numero"><jsp:getProperty name="resumo" property="totalUsuarios" /></span>
        <span>usuários</span>
        <small>alunos e professores</small>
    </a>
    <a class="card" href="${ctx}/emprestimos">
        <span class="numero"><jsp:getProperty name="resumo" property="emprestimosAtivos" /></span>
        <span>empréstimos ativos</span>
        <small class="${resumo.emprestimosAtrasados > 0 ? 'texto-erro' : ''}">${resumo.emprestimosAtrasados} em atraso</small>
    </a>
</section>

<section class="acoes">
    <a class="botao" href="${ctx}/itens?acao=novo">+ Novo item</a>
    <a class="botao" href="${ctx}/usuarios?acao=novo">+ Novo usuário</a>
    <a class="botao primario" href="${ctx}/emprestimos?acao=novo">+ Novo empréstimo</a>
</section>

<%@ include file="/WEB-INF/views/_rodape.jspf" %>
