<%@ include file="/WEB-INF/views/_topo.jspf" %>

<h1>Biblioteca Web</h1>
<p class="sub">Controle de acervo, usuários e empréstimos.</p>

<section class="acoes">
    <a class="botao" href="${ctx}/itens">Acervo</a>
    <a class="botao" href="${ctx}/usuarios">Usuários</a>
    <a class="botao primario" href="${ctx}/emprestimos">Empréstimos</a>
</section>

<%@ include file="/WEB-INF/views/_rodape.jspf" %>
