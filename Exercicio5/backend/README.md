# 🚗 Veículos API - Tinnova

API RESTful desenvolvida em **Kotlin** com **Spring Boot**, para o gerenciamento completo de veículos. 
Inclui funcionalidades como CRUD completo, filtros, agrupamentos e testes automatizados.

---

## 🔧 Tecnologias Utilizadas

- **Kotlin**
- **Spring Boot 3**
- **Spring Data JPA**
- **H2 Database** (banco em memória para testes)
- **JUnit 5 e Mockito** (testes unitários e de integração)
- **Gradle**
- **TestRestTemplate** (para testes de endpoints)
- **Postman** (para testes manuais)

---

## 🚀 Como Executar o Projeto

```bash
# Entrar na pasta
cd backend

# Rodar o projeto
./gradlew bootRun
```

A API estará disponível em: [http://localhost:8080/veiculos](http://localhost:8080/veiculos)

---

## 🧪 Como Popular com Dados de Teste

Você pode utilizar o endpoint especial para popular a base com 10 veículos:

```
POST /veiculos/popular
```

Resposta esperada:
```
Banco populado com 10 veículos
```

---

## ✅ Endpoints Disponíveis

| Método | Rota                          | Descrição                                       |
|--------|-------------------------------|--------------------------------------------------|
| GET    | `/veiculos`                   | Lista todos os veículos                         |
| GET    | `/veiculos/{id}`              | Retorna veículo por ID                          |
| POST   | `/veiculos`                   | Cria um novo veículo                            |
| PUT    | `/veiculos/{id}`              | Atualiza todos os campos de um veículo          |
| PATCH  | `/veiculos/{id}`              | Atualiza apenas o campo `vendido`               |
| DELETE | `/veiculos/{id}`              | Deleta um veículo                               |
| GET    | `/veiculos/nao-vendidos`      | Lista veículos que ainda não foram vendidos     |
| GET    | `/veiculos/por-marca`         | Agrupa veículos por marca                       |
| GET    | `/veiculos/por-decada`        | Agrupa veículos por década                      |
| GET    | `/veiculos/ultima-semana`     | Lista veículos criados nos últimos 7 dias       |
| POST   | `/veiculos/popular`           | Popula a base com 10 veículos de exemplo        |

---

## 🧪 Testes Automatizados

Este projeto conta com testes **unitários** e **de integração** para garantir a qualidade da aplicação.

Para executar os testes:

```bash
./gradlew test
```

> Os testes abrangem os principais fluxos da API, incluindo criação, atualização, busca, filtros e deleção de veículos.

---

## 📄 Exemplo de JSON para Criação de Veículo

```json
{
  "veiculo": "Civic",
  "marca": "Honda",
  "ano": 2015,
  "descricao": "Automático",
  "vendido": false
}
```

---

## 👨‍💻 Autor

**Paulo**  
Desenvolvedor Kotlin e Spring Boot  
Contato: [rinaldpaulo@gmail.com]

---

## 📝 Licença

Este projeto está licenciado sob os termos da licença MIT.
