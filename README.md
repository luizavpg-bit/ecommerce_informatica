<table>
<tr>

<td width="35%" align="center">

<img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/spring/spring-original-wordmark.svg" width="180"/>

</td>

<td width="65%">

# ✨ E-commerce de Informática: API RESTful com Spring Boot

<img src="https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring&logoColor=white">
<img src="https://img.shields.io/badge/Spring_Security-6DB33F?style=for-the-badge&logo=spring&logoColor=white">
<img src="https://img.shields.io/badge/JWT-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white">
<img src="https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white">
<img src="https://img.shields.io/badge/Java_17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white">

Repositório referente à resolução da Atividade Prática **Dev. Full Stack Jr. — Programação Orientada a Objetos, Exceções e Arrow Functions/Lambda**, proposta pela Generation Brasil: uma API REST para gerenciar um Sistema de E-commerce de Informática.

</td>

</tr>
</table>

---

## 🌸 Sobre o projeto

A atividade consiste em desenvolver uma API REST para o gerenciamento de um **E-commerce de Informática**, contemplando dois recursos principais — **Cliente** e **Pedido** — relacionados entre si por meio de uma associação do tipo **Um para Muitos (1:N)**.

```
Cliente (1) ───── (N) Pedido
```

---

## 🌸 Habilidades trabalhadas

- Construção de API RESTful com **Spring Boot 3**
- Mapeamento Objeto-Relacional (ORM) com **Spring Data JPA** e **Hibernate**
- Persistência e manipulação de dados relacionais com **MySQL**
- Validação de Dados de Entrada (**Bean Validation / Jakarta Validation**)
- Mapeamento de Relacionamento **1:N** e **N:1** entre entidades (**@OneToMany** e **@ManyToOne**)
- Autenticação e Autorização com **Spring Security** e **Token JWT**
- Testes Unitários com **JUnit 5**, **Mockito** e banco de dados **H2**
- Testes e validação de requisições HTTP (`GET`, `POST`, `PUT`, `DELETE`) via **Insomnia**
- Deploy em nuvem com **Docker**, **Render** e **Neon (PostgreSQL)**
- Versionamento com **Git/GitHub**

---

## 🌸 Estrutura do projeto

```text
com.generation.ecommerce_informatica
 ├── EcommerceInformaticaApplication.java
 ├── controller
 │    ├── ClienteController.java
 │    ├── PedidoController.java
 │    └── UsuarioController.java
 ├── model
 │    ├── Cliente.java
 │    ├── Pedido.java
 │    ├── Usuario.java
 │    └── UsuarioLogin.java
 ├── repository
 │    ├── ClienteRepository.java
 │    ├── PedidoRepository.java
 │    └── UsuarioRepository.java
 ├── security
 │    ├── JwtAuthFilter.java
 │    ├── JwtService.java
 │    ├── SecurityConfig.java
 │    ├── UserDetailsImpl.java
 │    └── UserDetailsServiceImpl.java
 └── service
      ├── ClienteService.java
      ├── PedidoService.java
      └── UsuarioService.java
```

---

## 🌸 Endpoints da API

### 👤 Clientes (`/clientes`)

- `GET /clientes` — Listar todos os clientes
- `GET /clientes/{id}` — Buscar cliente por ID
- `POST /clientes` — Criar novo cliente
- `PUT /clientes` — Atualizar cliente existente
- `DELETE /clientes/{id}` — Deletar cliente por ID

### 📦 Pedidos (`/pedidos`)

- `GET /pedidos` — Listar todos os pedidos
- `GET /pedidos/{id}` — Buscar pedido por ID
- `GET /pedidos/pesquisa?cliente=Maria` — Pesquisa personalizada: busca pedidos pelo nome do cliente
- `POST /pedidos` — Criar novo pedido vinculado a um cliente existente
- `PUT /pedidos` — Atualizar pedido existente (valida existência do pedido e do cliente)
- `DELETE /pedidos/{id}` — Deletar pedido por ID

### 🔐 Usuários (`/usuarios`) — Autenticação

- `POST /usuarios/cadastrar` — Cadastrar novo usuário (rota pública)
- `POST /usuarios/logar` — Autenticar usuário e gerar o Token JWT (rota pública)
- `GET /usuarios/all` — Listar todos os usuários (protegida por Token JWT)
- `GET /usuarios/{id}` — Buscar usuário por ID (protegida por Token JWT)
- `PUT /usuarios/atualizar` — Atualizar usuário (protegida por Token JWT)

---

## 🌸 Requisitos do Projeto

- A entidade **Cliente** possui os atributos `id`, `nome`, `email` e o relacionamento com a entidade **Pedido**.
- A entidade **Pedido** possui os atributos `id`, `produto`, `descricao`, `valor`, `data` e o relacionamento **N:1** com a entidade **Cliente**.
- CRUD completo implementado para **Cliente** e **Pedido**.
- Endpoint de pesquisa personalizada obrigatório: busca de pedidos pelo nome do cliente.

---

## 🛢️ Configuração do Banco de Dados (Ambiente Local)

1. Certifique-se de ter o **MySQL** instalado e em execução na sua máquina.
2. Verifique o arquivo `src/main/resources/application-dev.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/db_ecommerce_informatica?createDatabaseIfNotExist=true&serverTimezone=America/Sao_Paulo&useSSL=false
spring.datasource.username=root
spring.datasource.password=root
```

3. No arquivo `application.properties`, mantenha a linha `spring.profiles.active=dev` para rodar localmente.

O Spring Data JPA criará a base de dados `db_ecommerce_informatica` e as tabelas `tb_clientes`, `tb_pedidos` e `tb_usuarios` automaticamente ao iniciar a aplicação.

---

## 🌸 Como executar

1. **Clonar o repositório:**

```bash
git clone https://github.com/seu-usuario/ecommerce_informatica.git
```

2. **Aceder à pasta do projeto:**

```bash
cd ecommerce_informatica
```

3. **Configurar o banco de dados** seguindo os passos da seção [Configuração do Banco de Dados](#-configuração-do-banco-de-dados-ambiente-local) acima.

4. **Executar o projeto:**

```bash
mvn spring-boot:run
```

5. **Aceder e testar a API:** A aplicação estará em execução em `http://localhost:8080`. Antes de testar os recursos **Cliente** e **Pedido**, cadastre um usuário em `/usuarios/cadastrar` e efetue login em `/usuarios/logar` para obter o Token JWT. Insira o token no cabeçalho `Authorization` (formato `Bearer <token>`) do Insomnia para acessar os demais endpoints.

---

## 🌸 Testes Unitários

O projeto conta com testes automatizados utilizando **JUnit 5**, **Mockito** e banco de dados **H2** (em memória, exclusivo para os testes).

### Estrutura dos testes

```text
src/test/java/com/generation/ecommerce_informatica
 ├── repository
 │    └── PedidoRepositoryTest.java
 └── controller
      ├── ClienteControllerTest.java
      └── PedidoControllerTest.java
```

### O que é testado

- **`PedidoRepositoryTest`** — `@DataJpaTest`: valida a pesquisa personalizada de pedidos pelo nome do cliente, utilizando um banco H2 em memória.
- **`ClienteControllerTest`** — `@WebMvcTest`: valida os retornos HTTP (`200 OK`, `404 Not Found`) do endpoint `/clientes`, com o service "mockado".
- **`PedidoControllerTest`** — `@WebMvcTest`: valida o retorno `200 OK` ao listar pedidos e ao pesquisar por nome do cliente.

### Como executar os testes

```bash
mvn test
```

---

## 🔐 Segurança

A API utiliza **Spring Security** com autenticação baseada em **Token JWT**. Os endpoints de `/clientes` e `/pedidos` são protegidos e exigem um token válido no cabeçalho `Authorization`. Apenas os endpoints `/usuarios/cadastrar` e `/usuarios/logar` são públicos.

---

## ☁️ Deploy

O deploy da aplicação é feito no **Render**, utilizando **Docker** (via `Dockerfile` na raiz do projeto) e banco de dados **PostgreSQL** hospedado no **Neon**. O perfil de produção é ativado através da propriedade `spring.profiles.active=prod` e das variáveis de ambiente `POSTGRESHOST`, `POSTGRESPORT`, `POSTGRESDATABASE`, `POSTGRESUSER` e `POSTGRESPASSWORD`, configuradas diretamente no painel do Render.

---

## 🌸 Tecnologias utilizadas

- Java 17
- Spring Boot 3
- Spring Data JPA
- Spring Security + JWT
- Jakarta Validation
- MySQL / PostgreSQL
- H2 Database (testes)
- Docker
- Maven

---

## 👤 Desenvolvido por:

**Luiza Paolinelli**
