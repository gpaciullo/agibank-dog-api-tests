# Testes Automatizados - Dog API (Agibank)

## Objetivo

Este projeto tem como objetivo validar a integração com a Dog API, garantindo que os endpoints respondam corretamente e que os dados retornados estejam de acordo com o esperado.

---

## Cenários Automatizados

### 1. Listagem de todas as raças

* Valida retorno HTTP 200
* Verifica se o status da resposta é "success"
* Garante que o objeto de raças não está vazio
* Valida presença de raças conhecidas (ex: hound, bulldog, retriever)

---

### 2. Listagem de imagens por raça

* Valida retorno HTTP 200
* Verifica se o status da resposta é "success"
* Garante que a lista de imagens não está vazia
* Valida que todas as URLs retornadas são válidas

---

### 3. Imagem aleatória

* Valida retorno HTTP 200
* Verifica se o status da resposta é "success"
* Garante que a URL retornada é válida

---

### 4. Busca por raça inválida

* Valida que a API responde de forma consistente
* Garante que não ocorre falha inesperada na execução

---

##️ Tecnologias Utilizadas

* Java 17
* Maven
* JUnit 5
* Rest Assured

---

## ️Como Executar

```bash
mvn clean test
```

---

## Relatório de Testes

Após a execução, os resultados podem ser encontrados em:

```bash
target/surefire-reports
```

---

## Estratégia de Testes

Os testes foram desenvolvidos com foco em:

* Validação de contratos da API
* Estrutura dos dados retornados
* Consistência das respostas
* Cenários positivos e negativos
* Legibilidade e manutenibilidade do código

---

## Considerações

A solução prioriza:

* simplicidade
* clareza
* estabilidade
* fácil execução em qualquer ambiente (Windows, Linux ou MacOS)
