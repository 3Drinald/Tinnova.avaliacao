
# 📘 Documentação Técnica do Frontend - Veículos

## Visão Geral
Este frontend é uma aplicação React TypeScript que consome a API de veículos. Permite visualizar, criar, editar e excluir veículos, além de exibir um resumo estatístico com agrupamentos e filtros.

---

## 🖥️ Funcionalidades Principais
- Cadastrar e editar veículos via formulário
- Excluir veículos com confirmação
- Visualizar lista de veículos
- Visualizar resumo com:
  - Quantidade por marca
  - Quantidade por década
  - Não vendidos
  - Criados na última semana
- Botão para popular o banco com 10 veículos de exemplo

---

## 📂 Estrutura de Pastas

```
frontend/
├── src/
│   ├── components/
│   │   ├── DashboardResumo.tsx
│   │   └── FormularioVeiculo.tsx
│   ├── services/
│   │   └── api.ts
│   ├── types/
│   │   └── veiculo.ts
│   ├── App.tsx
│   ├── index.tsx
│   └── ...
├── public/
├── package.json
└── tsconfig.json
```

---

## 🔗 Integração com API
- Base URL: `http://localhost:8080/veiculos`
- Integração feita via `axios` (configurado em `services/api.ts`)
- Chamadas usadas:
  - `GET /veiculos`
  - `POST /veiculos`
  - `PUT /veiculos/{id}`
  - `DELETE /veiculos/{id}`
  - `PATCH /veiculos/{id}`
  - `GET /veiculos/por-marca`
  - `GET /veiculos/por-decada`
  - `GET /veiculos/nao-vendidos`
  - `GET /veiculos/ultima-semana`
  - `POST /veiculos/popular`

---

## 📦 Dependências Principais
- React 19
- TypeScript
- Axios
- @testing-library/react

---


## 🚀 Inicialização
```bash
npm install
npm start
```

---

## 📌 Observações
- Certifique-se de que a API está rodando em `http://localhost:8080/veiculos`
- O botão “Popular Banco” pode ser usado para inserir veículos de exemplo rapidamente.
