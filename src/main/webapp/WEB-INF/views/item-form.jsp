<%@ include file="_topo.jspf" %>

<h1>Novo item</h1>

<%-- novalidate: a validação é feita no servidor (ItemService/Validador) --%>
<form method="post" action="${ctx}/itens" class="formulario" novalidate>
    <label>Tipo
        <select name="tipo" id="tipo">
            <option value="LIVRO"   ${param.tipo == 'LIVRO'   ? 'selected' : ''}>Livro</option>
            <option value="REVISTA" ${param.tipo == 'REVISTA' ? 'selected' : ''}>Revista</option>
            <option value="DVD"     ${param.tipo == 'DVD'     ? 'selected' : ''}>DVD</option>
        </select>
    </label>

    <label>Título
        <input type="text" name="titulo" value="<c:out value='${param.titulo}'/>">
    </label>

    <label>Ano de publicação
        <input type="text" name="ano" value="<c:out value='${param.ano}'/>" placeholder="ex.: 2020">
    </label>

    <label data-tipo="LIVRO">Autor
        <input type="text" name="autor" value="<c:out value='${param.autor}'/>">
    </label>

    <label data-tipo="REVISTA">Número da edição
        <input type="text" name="edicao" value="<c:out value='${param.edicao}'/>">
    </label>

    <label data-tipo="DVD">Duração (minutos)
        <input type="text" name="duracao" value="<c:out value='${param.duracao}'/>">
    </label>

    <div class="acoes">
        <button class="botao primario" type="submit">Salvar</button>
        <a class="botao" href="${ctx}/itens">Cancelar</a>
    </div>
</form>

<script>
    // mostra só o campo específico do tipo escolhido
    const tipo = document.getElementById('tipo');
    function atualizar() {
        document.querySelectorAll('[data-tipo]').forEach(function (el) {
            el.style.display = el.dataset.tipo === tipo.value ? '' : 'none';
        });
    }
    tipo.addEventListener('change', atualizar);
    atualizar();
</script>

<%@ include file="_rodape.jspf" %>
