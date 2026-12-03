# Evidências dos testes

Execução: 2026-12-03T18:25:48.787Z
API: http://localhost:8080

Resultado: 10/10 testes aprovados.

## 1. GET /livros

Status HTTP: 200 — Aprovado

Resposta:
```json
{
  "livros": [
    {
      "id": 1,
      "titulo": "Harry Potter e a Pedra Filosofal",
      "autor": "J. K. Rowling",
      "ano": 1997,
      "genero": "Fantasia"
    },
    {
      "id": 2,
      "titulo": "O Hobbit",
      "autor": "J. R. R. Tolkien",
      "ano": 1937,
      "genero": "Fantasia"
    },
    {
      "id": 3,
      "titulo": "Dom Casmurro",
      "autor": "Machado de Assis",
      "ano": 1899,
      "genero": "Romance"
    }
  ],
  "quantidade": 3
}
```

## 2. POST /livros

Status HTTP: 201 — Aprovado

Requisição:
```json
{
  "titulo": "A Sociedade do Anel",
  "autor": "J. R. R. Tolkien",
  "ano": 1954,
  "genero": "Fantasia"
}
```

Resposta:
```json
{
  "id": 4,
  "titulo": "A Sociedade do Anel",
  "autor": "J. R. R. Tolkien",
  "ano": 1954,
  "genero": "Fantasia"
}
```

## 3. GET /livros

Status HTTP: 200 — Aprovado

Resposta:
```json
{
  "livros": [
    {
      "id": 1,
      "titulo": "Harry Potter e a Pedra Filosofal",
      "autor": "J. K. Rowling",
      "ano": 1997,
      "genero": "Fantasia"
    },
    {
      "id": 2,
      "titulo": "O Hobbit",
      "autor": "J. R. R. Tolkien",
      "ano": 1937,
      "genero": "Fantasia"
    },
    {
      "id": 3,
      "titulo": "Dom Casmurro",
      "autor": "Machado de Assis",
      "ano": 1899,
      "genero": "Romance"
    },
    {
      "id": 4,
      "titulo": "A Sociedade do Anel",
      "autor": "J. R. R. Tolkien",
      "ano": 1954,
      "genero": "Fantasia"
    }
  ],
  "quantidade": 4
}
```

## 4. PUT /livros/2

Status HTTP: 200 — Aprovado

Requisição:
```json
{
  "titulo": "O Hobbit — Edição revisada",
  "autor": "J. R. R. Tolkien",
  "ano": 1937,
  "genero": "Fantasia"
}
```

Resposta:
```json
{
  "id": 2,
  "titulo": "O Hobbit — Edição revisada",
  "autor": "J. R. R. Tolkien",
  "ano": 1937,
  "genero": "Fantasia"
}
```

## 5. GET /livros

Status HTTP: 200 — Aprovado

Resposta:
```json
{
  "livros": [
    {
      "id": 1,
      "titulo": "Harry Potter e a Pedra Filosofal",
      "autor": "J. K. Rowling",
      "ano": 1997,
      "genero": "Fantasia"
    },
    {
      "id": 2,
      "titulo": "O Hobbit — Edição revisada",
      "autor": "J. R. R. Tolkien",
      "ano": 1937,
      "genero": "Fantasia"
    },
    {
      "id": 3,
      "titulo": "Dom Casmurro",
      "autor": "Machado de Assis",
      "ano": 1899,
      "genero": "Romance"
    },
    {
      "id": 4,
      "titulo": "A Sociedade do Anel",
      "autor": "J. R. R. Tolkien",
      "ano": 1954,
      "genero": "Fantasia"
    }
  ],
  "quantidade": 4
}
```

## 6. DELETE /livros/3

Status HTTP: 204 — Aprovado

Resposta:
```json
(sem conteúdo)
```

## 7. GET /livros

Status HTTP: 200 — Aprovado

Resposta:
```json
{
  "livros": [
    {
      "id": 1,
      "titulo": "Harry Potter e a Pedra Filosofal",
      "autor": "J. K. Rowling",
      "ano": 1997,
      "genero": "Fantasia"
    },
    {
      "id": 2,
      "titulo": "O Hobbit — Edição revisada",
      "autor": "J. R. R. Tolkien",
      "ano": 1937,
      "genero": "Fantasia"
    },
    {
      "id": 4,
      "titulo": "A Sociedade do Anel",
      "autor": "J. R. R. Tolkien",
      "ano": 1954,
      "genero": "Fantasia"
    }
  ],
  "quantidade": 3
}
```

## 8. PUT /livros/9999

Status HTTP: 404 — Aprovado

Requisição:
```json
{
  "titulo": "A Sociedade do Anel",
  "autor": "J. R. R. Tolkien",
  "ano": 1954,
  "genero": "Fantasia"
}
```

Resposta:
```json
{
  "mensagem": "Livro não encontrado."
}
```

## 9. DELETE /livros/9999

Status HTTP: 404 — Aprovado

Resposta:
```json
{
  "mensagem": "Livro não encontrado."
}
```

## 10. POST /livros

Status HTTP: 400 — Aprovado

Requisição:
```json
{
  "autor": "J. R. R. Tolkien",
  "ano": 1954,
  "genero": "Fantasia"
}
```

Resposta:
```json
{
  "mensagem": "O campo titulo deve ser um texto não vazio de até 1000 caracteres."
}
```
