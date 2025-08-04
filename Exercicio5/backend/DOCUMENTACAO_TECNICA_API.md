# 📘 Documentação Técnica da API de Veículos

## Visão Geral
Esta API gerencia um cadastro de veículos com funcionalidades CRUD, filtros e agrupamentos. A aplicação foi desenvolvida com Spring Boot e Kotlin, utilizando banco de dados em memória H2.

---

## 🧪 Endpoints da API

### 🔹 Criar Veículo
- **POST** `/veiculos`
- **Body JSON**:
```json
{
  "veiculo": "Prisma",
  "marca": "Chevrolet",
  "ano": 2018,
  "descricao": "Novo",
  "vendido": false
}
```
- **Respostas**:
  - `200 OK`: veículo criado com sucesso
  - `400 Bad Request`: marca inválida

---

### 🔹 Listar Todos os Veículos
- **GET** `/veiculos`
- **Resposta**: lista de todos os veículos cadastrados

---

### 🔹 Buscar Veículo por ID
- **GET** `/veiculos/{id}`
- **Resposta**: objeto do veículo ou erro 404 se não encontrado

---

### 🔹 Atualizar Veículo (Total)
- **PUT** `/veiculos/{id}`
- **Body JSON**: igual ao de criação
- **Respostas**:
  - `200 OK`: atualizado
  - `400/404`: erro de validação ou não encontrado

---

### 🔹 Atualizar Parcialmente (PATCH)
- **PATCH** `/veiculos/{id}`
- **Body JSON exemplo**:
```json
{ "vendido": true }
```
- **Resposta**: veículo com campos atualizados

---

### 🔹 Deletar Veículo
- **DELETE** `/veiculos/{id}`
- **Resposta**: `204 No Content` ou `404 Not Found`

---

## 🔍 Filtros e Agrupamentos

### 🚗 Listar Não Vendidos
- **GET** `/veiculos/nao-vendidos`

### 📊 Agrupar por Marca
- **GET** `/veiculos/por-marca`
- **Resposta**:
```json
{ "Chevrolet": 2, "Fiat": 1 }
```

### ⏳ Agrupar por Década
- **GET** `/veiculos/por-decada`
- **Resposta**:
```json
{ "2000s": 3, "2010s": 5 }
```

### 📅 Criados na Última Semana
- **GET** `/veiculos/ultima-semana`

---

## 🧪 Popular Banco com 10 Veículos de Teste
- **POST** `/veiculos/popular`
- **Resposta**:
```text
Banco populado com 10 veículos
```

---

## ✅ Regras de Validação
- Marcas permitidas: `"Toyota", "Ford", "Honda", "Chevrolet", "Volkswagen", "Fiat", "Hyundai", "Renault"`
- Veículos com marca inválida resultam em erro `400`

---

## 🧪 Testes Automatizados
- **Unitários (Service)**
  - Criação de veículo válido e inválido
- **Integração (Controller)**
  - Fluxo CRUD completo com `TestRestTemplate`
  - Filtros: por marca, década, recentes
- Testes são executados via:
```bash
./gradlew test
```

---

## 🚀 Tecnologias
- Kotlin + Spring Boot 3.x
- Banco: H2 (em memória)
- Testes: JUnit 5 + Mockito