# Sistema de Empréstimo de Equipamentos

API desenvolvida com Spring Boot para controle de empréstimo de equipamentos.

## Tecnologias

- Java 21
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven
- Docker
- Render

---

## Como executar

Clone o repositório:

```bash
git clone https://github.com/palomajsilvaa/emprestimo.git
```

Entre na pasta:

```bash
cd emprestimo
```

Execute:

```bash
.\mvnw spring-boot:run
```

A aplicação ficará disponível em:

```text
http://localhost:8080
```

---

## Link do GitHub

```text
https://github.com/palomajsilvaa/emprestimo
```

---

## Link do Render

```text
https://emprestimo-wrtn.onrender.com
```

---

## Rotas

### Equipamentos

#### Listar equipamentos

```http
GET /equipamentos
```

#### Buscar equipamento

```http
GET /equipamentos/{id}
```

#### Cadastrar equipamento

```http
POST /equipamentos
```

#### Atualizar equipamento

```http
PUT /equipamentos/{id}
```

#### Remover equipamento

```http
DELETE /equipamentos/{id}
```

---

### Colaboradores

#### Listar colaboradores

```http
GET /colaboradores
```

#### Buscar colaborador

```http
GET /colaboradores/{id}
```

#### Cadastrar colaborador

```http
POST /colaboradores
```

#### Histórico de empréstimos

```http
GET /colaboradores/{id}/emprestimos
```

---

### Empréstimos

#### Listar empréstimos

```http
GET /emprestimos
```

#### Listar empréstimos atrasados

```http
GET /emprestimos?atrasados=true
```

#### Buscar empréstimo

```http
GET /emprestimos/{id}
```

#### Realizar empréstimo

```http
POST /emprestimos?equipamentoId=1&colaboradorId=1
```

#### Devolver equipamento

```http
PUT /emprestimos/{id}/devolucao
```

---

## Regras implementadas

- R1 - Patrimônio único
- R2 - Equipamento nasce disponível
- R3 - E-mail único
- R4 - Equipamento indisponível não pode ser emprestado
- R5 - Empréstimo cria datas e bloqueia equipamento
- R6 - Não permite devolver duas vezes
- R7 - Devolução libera equipamento
- R8 - Empréstimos atrasados
- R9 - Equipamento com histórico não pode ser removido
- R10 - Colaborador com empréstimo atrasado não pode pegar novo equipamento

---

## Testes

### EquipamentoTest

- Emprestar equipamento disponível
- Emprestar equipamento indisponível
- Devolver equipamento

### EmprestimoTest

- Criar empréstimo
- Devolver empréstimo
- Devolver duas vezes
- Verificar atraso
- Verificar não atraso
- Verificar devolvido não atrasado
- Verificar prazo no dia

---

## Bônus realizados

Nenhum.