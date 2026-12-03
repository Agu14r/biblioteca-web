<%@ page isErrorPage="true" %>
<%@ include file="_topo.jspf" %>

<h1>Ops! Algo deu errado.</h1>
<c:choose>
    <c:when test="${requestScope['jakarta.servlet.error.status_code'] == 404}">
        <p>A página que você procurou não existe.</p>
    </c:when>
    <c:otherwise>
        <p>Ocorreu um erro inesperado ao processar sua requisição. Tente novamente.</p>
    </c:otherwise>
</c:choose>
<p><a class="botao" href="${ctx}/">Voltar ao início</a></p>

<%@ include file="_rodape.jspf" %>
