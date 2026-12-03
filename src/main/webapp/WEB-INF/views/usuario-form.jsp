<%@ include file="_topo.jspf" %>

<h1>Novo usuário</h1>

<form method="post" action="${ctx}/usuarios" class="formulario" novalidate>
    <label>Tipo
        <select name="tipo">
            <option value="ALUNO"     ${param.tipo == 'ALUNO'     ? 'selected' : ''}>Aluno (7 dias, até 2 itens)</option>
            <option value="PROFESSOR" ${param.tipo == 'PROFESSOR' ? 'selected' : ''}>Professor (15 dias, até 5 itens, 50% de desconto na multa)</option>
        </select>
    </label>

    <label>Nome
        <input type="text" name="nome" value="<c:out value='${param.nome}'/>">
    </label>

    <label>E-mail
        <input type="email" name="email" value="<c:out value='${param.email}'/>">
    </label>

    <label>Matrícula / SIAPE
        <input type="text" name="registro" value="<c:out value='${param.registro}'/>">
    </label>

    <div class="linha">
        <label>Cidade
            <input type="text" name="cidade" value="<c:out value='${param.cidade}'/>">
        </label>
        <label class="curto">UF
            <input type="text" name="uf" maxlength="2" value="<c:out value='${param.uf}'/>">
        </label>
    </div>

    <div class="acoes">
        <button class="botao primario" type="submit">Salvar</button>
        <a class="botao" href="${ctx}/usuarios">Cancelar</a>
    </div>
</form>

<%@ include file="_rodape.jspf" %>
