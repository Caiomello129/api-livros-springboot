# API de livros - Spring Boot

API REST para consultar, cadastrar, atualizar e excluir livros em um banco H2.

## Tecnologias e requisitos

- Java JDK 25
- Spring Boot 3.5.16, Maven Wrapper (Maven 3.9.11 na configuração incluída)
- Spring Web, Spring Data JPA e H2 Database

O projeto foi organizado para as opções Maven, Java, Jar e as dependências acima no Spring Initializr. O script `preparar-initializr.ps1` baixa o projeto base oficial e copia os arquivos do Maven Wrapper para esta pasta. Execute-o uma vez no Windows antes da primeira execução, se a versão estiver disponível no Initializr:

```powershell
powershell -ExecutionPolicy Bypass -File .\preparar-initializr.ps1
```

Se a versão não estiver disponível no Initializr, selecione uma versão 3.5.x estável compatível com Java 25 em https://start.spring.io, usando as mesmas dependências, e copie `mvnw`, `mvnw.cmd` e `.mvn` para este projeto. Ajuste a versão no pom.xml e neste README, se necessário. A configuração de wrapper incluída também permite baixar o Maven diretamente do Maven Central.

## Execução

Windows (CMD):

```bat
mvnw.cmd spring-boot:run
```

PowerShell: ` .\mvnw.cmd spring-boot:run` (sem o espaço inicial).

Linux/macOS:

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

A API estará em http://localhost:8080. Na primeira execução, é preciso conexão com a internet para baixar o Maven e as dependências.

## Banco de dados

O H2 é configurado em `src/main/resources/application.properties`, em modo arquivo, com URL `jdbc:h2:file:./data/livros`, usuário `sa` e senha vazia para uso local. O JPA cria a tabela e mantém os dados nas reinicializações. O componente `DadosIniciais` prepara os três livros e registra a carga em uma tabela auxiliar para não reinseri-los.

## Organização

- `ApiLivrosApplication`: classe principal.
- `model/Livro`: entidade JPA.
- `repository/LivroRepository`: operações de persistência.
- `controller/LivroController`: rotas e validação.
- `controller/TratamentoErros`: respostas de erro.
- `config/DadosIniciais`: carga inicial.

## Rotas

| Método | Rota | Resposta de sucesso |
| --- | --- | --- |
| GET | /livros | 200, quantidade e lista |
| POST | /livros | 201, livro cadastrado |
| PUT | /livros/{id} | 200, livro atualizado |
| DELETE | /livros/{id} | 204, sem corpo |

Dados inválidos retornam 400, livros inexistentes em PUT e DELETE retornam 404 e falhas de banco retornam 500.

## Exemplos

GET /livros, após a primeira execução:

```json
{"quantidade":3,"livros":[{"id":1,"titulo":"Harry Potter e a Pedra Filosofal","autor":"J. K. Rowling","ano":1997,"genero":"Fantasia"},{"id":2,"titulo":"O Hobbit","autor":"J. R. R. Tolkien","ano":1937,"genero":"Fantasia"},{"id":3,"titulo":"Dom Casmurro","autor":"Machado de Assis","ano":1899,"genero":"Romance"}]}
```

POST /livros, com Content-Type: application/json:

```json
{"titulo":"A Sociedade do Anel","autor":"J. R. R. Tolkien","ano":1954,"genero":"Fantasia"}
```

Resposta esperada (201, ID ilustrativo):

```json
{"id":4,"titulo":"A Sociedade do Anel","autor":"J. R. R. Tolkien","ano":1954,"genero":"Fantasia"}
```

PUT /livros/2:

```json
{"titulo":"O Hobbit — Edição revisada","autor":"J. R. R. Tolkien","ano":1937,"genero":"Fantasia"}
```

Resposta esperada (200):

```json
{"id":2,"titulo":"O Hobbit — Edição revisada","autor":"J. R. R. Tolkien","ano":1937,"genero":"Fantasia"}
```

DELETE /livros/3 retorna 204. PUT ou DELETE com ID inexistente retorna 404, por exemplo:

```json
{"mensagem":"Livro não encontrado."}
```

## Testes

Com o servidor iniciado e o banco novo, abra outro terminal na pasta do projeto e execute:

```bash
node scripts/testar.js
```

O script usa Node.js 22 ou superior e executa os dez testes solicitados. O arquivo `docs/testes.md` registra os resultados HTTP reais. Também é possível testar as mesmas rotas no Postman ou Thunder Client.

O teste modifica o banco. Para repetir desde o início, pare a API, apague a pasta `data` (somente se puder descartar os dados locais) e inicie novamente. Depois dos testes, reinicie sem apagar o banco e consulte GET /livros para verificar que as alterações permanecem e que os livros iniciais não são duplicados.
