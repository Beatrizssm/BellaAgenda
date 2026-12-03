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

Para encerrar o sistema, selecione a opção `0` no menu principal.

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
├── .mvn/
│   └── wrapper/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── br/edu/poo/m0020/
│   │           ├── api/
│   │           ├── dao/
│   │           ├── model/
│   │           ├── Conexao.java
│   │           └── Main.java
│   └── test/
├── .env.example
├── .gitignore
├── banco_de_dados.sql
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Pré-requisitos

Para executar o projeto, é necessário ter instalado:

- JDK 21.
- MySQL Server 8 ou superior.
- Git.
- MySQL Workbench (recomendado).
- Conexão com a internet na primeira execução do Maven Wrapper.

O Maven Wrapper já está incluído no projeto, portanto não é necessário instalar o Maven separadamente.

## Dependências do projeto

As dependências são gerenciadas pelo Maven por meio do arquivo `pom.xml`.

Principais dependências utilizadas:

- **MySQL Connector/J:** permite a conexão entre Java e MySQL.
- **dotenv-java:** permite carregar as configurações do arquivo `.env`.
- **Gson:** auxilia no processamento das respostas JSON da API ViaCEP.
- **Exec Maven Plugin:** permite executar a aplicação pelo Maven.

## Como obter o projeto

Abra o terminal e execute:

```bash
git clone https://github.com/Beatrizssm/BellaAgenda.git
cd BellaAgenda
```

## Configuração do banco de dados

1. Abra o MySQL Workbench ou outro cliente MySQL.
2. Conecte-se ao servidor MySQL.
3. Abra o arquivo `banco_de_dados.sql`.
4. Execute todo o script.

O script criará automaticamente o banco de dados `bella_agenda` e as seguintes tabelas:

- `clientes`
- `servicos`
- `agendamentos`

Após executar o script, verifique se o banco de dados `bella_agenda` foi criado corretamente no MySQL Workbench.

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

O projeto utiliza Maven Wrapper para facilitar a execução em diferentes sistemas operacionais.

### Windows

Abra o terminal na pasta principal do projeto.

**1. Compilar:**

```powershell
.\mvnw.cmd clean compile
```

**2. Executar:**

```powershell
.\mvnw.cmd exec:java "-Dexec.mainClass=br.edu.poo.m0020.Main"
```

### macOS (MacBook)

Abra o Terminal na pasta principal do projeto.

**1. Dar permissão de execução ao Maven Wrapper:**

```bash
chmod +x mvnw
```

**2. Compilar:**

```bash
./mvnw clean compile
```

**3. Executar:**

```bash
./mvnw exec:java -Dexec.mainClass=br.edu.poo.m0020.Main
```

### Observações importantes

Para executar o projeto em outro computador, é necessário:

- Ter o JDK 21 instalado e configurado.
- Ter o MySQL Server instalado e em execução.
- Criar o banco de dados e as tabelas executando o arquivo `banco_de_dados.sql`.
- Criar o arquivo `.env` na pasta principal do projeto, configurando os dados de conexão com o banco de dados.
- Ter conexão com a internet na primeira execução, para que o Maven Wrapper possa baixar a versão do Maven configurada no projeto.

O Maven Wrapper permite executar o projeto sem a necessidade de instalar o Maven separadamente.

## API externa

O projeto utiliza a API ViaCEP para consultar informações de endereço a partir do CEP informado no cadastro de clientes.

Documentação: https://viacep.com.br/

## Banco de dados

O sistema utiliza o MySQL para armazenar os dados de clientes, serviços e agendamentos.

Os agendamentos possuem relacionamento com as tabelas de clientes e serviços por meio de chaves estrangeiras, garantindo a integridade dos dados.

## Desenvolvedora

**Maria Beatriz Silva Santos**

Projeto acadêmico desenvolvido para a disciplina de Programação Orientada a Objetos.