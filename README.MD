
# Bella Agenda

Sistema de gerenciamento de agendamentos para um salão de manicure, desenvolvido em Java com banco de dados MySQL.

## Objetivo do projeto

O Bella Agenda tem como objetivo facilitar o gerenciamento de clientes, serviços e agendamentos, permitindo organizar os atendimentos de maneira simples por meio de um sistema executado no terminal.

## Funcionalidades

### Clientes
- Cadastrar clientes.
- Listar clientes.
- Atualizar telefone dos clientes.
- Excluir clientes.
- Consultar endereço automaticamente pelo CEP.

### Serviços
- Cadastrar serviços.
- Listar serviços.
- Atualizar preços.
- Excluir serviços.

### Agendamentos
- Cadastrar agendamentos.
- Listar agendamentos.
- Relacionar clientes aos serviços cadastrados.

## Tecnologias utilizadas

- Java 21
- Maven
- MySQL 8
- JDBC
- Gson
- dotenv-java
- API ViaCEP

## Estrutura do projeto

```text
BellaAgenda/
├── src/
│   └── main/
│       └── java/
│           └── br/edu/poo/m0020/
│               ├── api/
│               ├── dao/
│               ├── model/
│               ├── Conexao.java
│               └── Main.java
├── .env.example
├── .gitignore
├── banco_de_dados.sql
├── pom.xml
└── README.md
```

## Pré-requisitos

Para executar o projeto, é necessário ter instalado:

- JDK 21 ou superior compatível.
- Apache Maven.
- MySQL Server 8.

## Configuração do banco de dados

1. Abra o MySQL Workbench.
2. Conecte-se ao servidor MySQL.
3. Abra o arquivo `banco_de_dados.sql`.
4. Execute todo o script.

O script criará automaticamente o banco de dados `bella_agenda` e as seguintes tabelas:

- `clientes`
- `servicos`
- `agendamentos`

## Configuração das variáveis de ambiente

O projeto utiliza variáveis de ambiente para armazenar os dados de conexão com o banco de dados.

1. Copie o arquivo `.env.example`.
2. Crie uma cópia chamada `.env`, na pasta principal do projeto.
3. Abra o arquivo `.env`.
4. Configure os dados de conexão com seu MySQL:

```properties
DB_URL=jdbc:mysql://localhost:3306/bella_agenda
DB_USER=root
DB_PASSWORD=sua_senha_do_mysql
```

Substitua `sua_senha_do_mysql` pela senha configurada no seu servidor MySQL.

**Importante:** o arquivo `.env` não deve ser enviado ao GitHub, pois contém informações privadas de conexão.

## Como executar o projeto

Abra o terminal na pasta principal do projeto e execute:

### 1. Compilar o projeto

```bash
mvn clean compile
```

### 2. Executar o sistema

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.8.0:java -Dexec.mainClass=br.edu.poo.m0020.Main
```

Após a execução, o menu principal do Bella Agenda será exibido no terminal.

## API externa

O projeto utiliza a API ViaCEP para consultar informações de endereço a partir do CEP informado no cadastro de clientes.

Documentação: https://viacep.com.br/

## Banco de dados

O sistema utiliza o MySQL para armazenar os dados de clientes, serviços e agendamentos.

Os agendamentos possuem relacionamento com as tabelas de clientes e serviços por meio de chaves estrangeiras.

## Desenvolvedora

**Maria Beatriz Silva Santos**

Projeto acadêmico desenvolvido para a disciplina de Programação Orientada a Objetos.
