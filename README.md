# Biblioteca Web

Sistema web em Java para controlar o acervo de uma biblioteca (livros, revistas e DVDs), os usuários (alunos e professores) e os empréstimos, com cálculo automático de multa por atraso.

Desenvolvido com **Servlets, JSP, JSTL e JavaBeans** (Jakarta EE 10), seguindo o padrão MVC (Model 2).

## Funcionalidades

- Cadastro, listagem e exclusão de itens do acervo (Livro, Revista, DVD)
- Cadastro e listagem de usuários (Aluno e Professor)
- Empréstimo com prazo e limite de itens que variam conforme o tipo de usuário
- Devolução com cálculo de multa, que varia conforme o tipo de item e o tipo de usuário
- Validação no servidor com mensagens de erro amigáveis e página de erro personalizada (404/500)

## Como executar

**Requisitos:** JDK 17+ e Maven 3.8+ (ou uma IDE com Maven embutido).

### Opção 1: sem instalar servidor (Jetty via Maven)
```bash
mvn jetty:run
```
Acesse: http://localhost:8080/biblioteca

### Opção 2: Tomcat 10.1+
```bash
mvn package
```
Copie `target/biblioteca.war` para a pasta `webapps/` do Tomcat e acesse http://localhost:8080/biblioteca

### Opção 3: IDE (Eclipse / IntelliJ / NetBeans)
Importe como projeto Maven e execute em um servidor **Tomcat 10.1 ou superior**. O Tomcat 9 não funciona, porque usa `javax.servlet` em vez de `jakarta.servlet`.

> Os dados ficam em memória: ao reiniciar o servidor, voltam os dados de exemplo.

## Estrutura do código

```
src/main/java/br/edu/biblioteca/
├── model/        Entidades e regras de domínio
│   ├── Emprestavel.java       (interface)
│   ├── ItemAcervo.java        (classe abstrata)  ← Livro, Revista, Dvd
│   ├── Usuario.java           (classe abstrata)  ← Aluno, Professor
│   ├── Endereco.java          (composição com Usuario)
│   ├── Emprestimo.java        (associação Usuario ↔ ItemAcervo)
│   └── Biblioteca.java        (agregação de itens, usuários e empréstimos)
├── exception/    BibliotecaException ← ValidacaoException, RegraNegocioException
├── repository/   BibliotecaRepositorio (dados em memória, Singleton)
├── service/      Regras de negócio e validação (ItemService, UsuarioService, EmprestimoService, Validador)
├── controller/   Servlets (camada web) + filtro de codificação UTF-8
└── bean/         ResumoBean (JavaBean usado com <jsp:useBean>)

src/main/webapp/
├── index.jsp                  Página inicial (usa o JavaBean)
├── css/estilo.css
└── WEB-INF/
    ├── web.xml                Páginas de erro e configuração das JSPs
    └── views/                 JSPs (inacessíveis diretamente pelo navegador)
```

## Conceitos de POO aplicados

| Conceito | Onde |
|---|---|
| Encapsulamento | Atributos `private` com getters/setters em todas as classes de `model` |
| Herança | `Livro`, `Revista`, `Dvd` → `ItemAcervo`; `Aluno`, `Professor` → `Usuario`; Servlets → `BaseServlet`; exceções → `BibliotecaException` |
| Classe abstrata | `ItemAcervo`, `Usuario`, `BaseServlet` |
| Interface | `Emprestavel` (implementada por `ItemAcervo`) |
| Polimorfismo | `calcularMulta()`, `getDetalhes()`, `getPrazoDias()`, `getLimiteEmprestimos()`, `aplicarDesconto()` |
| Associação | `Emprestimo` → `Usuario` e `ItemAcervo` |
| Agregação | `Biblioteca` contém listas de itens, usuários e empréstimos |
| Composição | `Usuario` cria e contém o seu `Endereco` |
| Tratamento de exceções | Exceções próprias checked + `try/catch` nos Servlets + `error-page` no `web.xml` |

## Regras de negócio

| | Prazo | Limite | Desconto na multa |
|---|---|---|---|
| Aluno | 7 dias | 2 itens | — |
| Professor | 15 dias | 5 itens | 50% |

| Item | Multa por atraso |
|---|---|
| Livro | R$ 1,00/dia |
| Revista | R$ 0,50/dia |
| DVD | R$ 5,00 fixo + R$ 2,00/dia |
