# 📝 Lista de tarefas - Spring Boot + H2 + HTML/JS/CSS

[![Java](https://img.shields.io/badge/Java-17-blue)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-green)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/License-MIT-yellow)](https://opensource.org/licenses/MIT)

Repositório: [https://github.com/BrunoFelicianoAlves/projeto-tarefas.git](https://github.com/BrunoFelicianoAlves/projeto-tarefas.git)

---

## 📌 Descrição do Projeto
Esta é uma aplicação **Lista de tarefas** desenvolvida em **Java com Spring Boot**, permitindo que usuários adicionem, visualizem, concluam e deletem tarefas. O sistema utiliza **banco de dados H2** para armazenamento e uma interface web simples com **HTML, CSS e JavaScript**.

Funcionalidades:
- Adicionar tarefas com título e descrição.
- Listar todas as tarefas.
- Concluir/desmarcar tarefas com linha riscada e cor verde.
- Deletar tarefas.
- Interface responsiva e funcional via navegador.

---

## 🛠 Tecnologias Utilizadas
- **Java 17**
- **Spring Boot** (Web, JPA)
- **H2 Database** (em memória)
- **HTML5 / CSS3 / JavaScript**
- **Thymeleaf** (para renderização HTML)
- **Maven** (build e dependências)

---

## 🚀 Executando o Projeto

### Pré-requisitos
- Java 17
- Maven
- IDE (opcional: Eclipse, IntelliJ, VS Code)

### Passos
1. Clone o repositório:

```bash
git clone https://github.com/BrunoFelicianoAlves/projeto-tarefas.git
cd projeto-tarefas

---

Build e execução usando Maven:

Acesse a aplicação no navegador:

Adicionar tarefas: http://localhost:8080/add-task
Visualizar tarefas: http://localhost:8080/view-tasks

⚙️ Observações

O banco H2 é em memória, então todos os dados serão apagados quando a aplicação for parada.
Para persistência, é possível configurar H2 em modo arquivo ou outro banco relacional.

Tarefas concluídas são exibidas com linha riscada e cor verde.

A interface suporta textos de até 255 caracteres, evitando quebrar o layout dos botões.

🔹 Estrutura das Tarefas (JSON)

Exemplo de requisição/response da API REST:

{
  "id": 1,
  "title": "Comprar mantimentos",
  "description": "Comprar leite, pão e frutas",
  "completed": false
}

Campos:

id → identificador único da tarefa
title → título da tarefa
description → descrição detalhada
completed → status de conclusão (true ou false)

📌 Endpoints da API

GET /tasks → lista todas as tarefas
GET /tasks/{id} → retorna uma tarefa específica
POST /tasks → cria uma nova tarefa
PUT /tasks/{id} → atualiza uma tarefa (title, description ou completed)
DELETE /tasks/{id} → remove uma tarefa
