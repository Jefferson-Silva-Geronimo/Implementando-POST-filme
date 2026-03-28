# Consumo de API com POST - Spring Boot

## Objetivo

Este projeto tem como objetivo demonstrar a criação de dados em uma API REST utilizando o método POST com Spring Boot.

A aplicação recebe dados de um filme via JSON, realiza validações e retorna respostas com status HTTP adequados, seguindo padrões utilizados no mercado.

---

## Tecnologias utilizadas

* Java
* Spring Boot
* Maven

---

## Endpoint

POST /filmes

---

## Exemplo de requisição

URL:
http://localhost:8080/filmes

Body (JSON):
{
"titulo": "Matrix",
"ano": 1999,
"genero": "Ficção Científica"
}

---

## Exemplo de resposta (201 Created)

{
"mensagem": "Filme adicionado com sucesso",
"filme": {
"titulo": "Matrix",
"ano": 1999,
"genero": "Ficção Científica"
}
}

---

## Exemplos de erro

### 400 Bad Request (título inválido)

{
"erro": "Título é obrigatório"
}

### 422 Unprocessable Entity (ano inválido)

{
"erro": "Ano deve estar entre 1888 e 2025"
}

### 409 Conflict (filme duplicado)

{
"erro": "Filme já existe na lista"
}

---

## Como testar no Postman

1. Selecionar método POST
2. URL: http://localhost:8080/filmes
3. Aba Body → raw → JSON
4. Enviar o JSON de exemplo

---

## Exemplo Real no Postman

![Resposta da API](./imagens/response2.png)

---

## Descrição técnica

A aplicação implementa o padrão de criação de recursos em APIs REST:

* Utiliza @RequestBody para receber JSON
* Realiza validações de entrada
* Retorna status HTTP semânticos (201, 400, 422, 409)
* Armazena dados em memória (simulando um banco de dados)

---

## Autor

Jefferson Silva Geronimo
