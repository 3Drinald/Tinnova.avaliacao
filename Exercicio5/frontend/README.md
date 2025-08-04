# Frontend - Sistema de Gerenciamento de Veículos 🚗

Este é o frontend do projeto desenvolvido em React + TypeScript para consumo da API de veículos. Ele permite criar, editar, deletar e visualizar veículos, além de visualizar resumos com filtros personalizados.

---

## 📦 Tecnologias

- [React](https://reactjs.org/)
- [TypeScript](https://www.typescriptlang.org/)
- [Axios](https://axios-http.com/)
- [Vite](https://vitejs.dev/) (opcional se estiver usando como bundler)
- CSS básico ou frameworks (ex: Tailwind, caso esteja no projeto)

---

## 🚀 Funcionalidades

- Listagem de veículos
- Cadastro de novo veículo
- Edição de veículo
- Marcar como vendido
- Deleção de veículo
- Visualização de resumo:
  - Quantidade por marca
  - Quantidade por década
  - Criados na última semana
  - Não vendidos
- Botão para **popular o banco com 10 veículos de exemplo** (útil para testes rápidos)

---

## 🔧 Como executar

### 1. Instalar dependências

```bash
npm install
# ou
yarn install
```

### 2. Iniciar o servidor de desenvolvimento

```bash
npm start
# ou
yarn start
```

Acesse [http://localhost:3000](http://localhost:3000) no navegador.

> ⚠️ **Certifique-se de que o backend está rodando em `http://localhost:8080`**, ou atualize a URL base em `api.ts`.

---

## 📁 Estrutura de arquivos

```
src/
│
├── api.ts                 # Configuração do Axios com URL da API
├── veiculo.ts             # Interface do modelo de dados
├── App.tsx                # Componente principal
├── FormularioVeiculo.tsx  # Formulário de criação/edição
├── DashboardResumo.tsx    # Resumo com filtros
├── index.tsx              # Entry point do React
├── react-app-env.d.ts     # Arquivo de ambiente do TypeScript
```

---

## 📌 Notas

- O botão "Popular Banco" consome o endpoint `POST /veiculos/popular` da API para cadastrar 10 veículos automaticamente.
- O layout é básico, focado em funcionalidade, mas pode ser facilmente estilizado com CSS ou frameworks como Tailwind ou MUI.
- Os dados criados no modo H2 em memória do backend **são apagados a cada reinício do servidor**.

---

## 📃 Licença

Este projeto foi desenvolvido como exercício técnico. Livre para uso e modificação.
