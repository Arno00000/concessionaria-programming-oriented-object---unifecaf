# Concessionária API

API desenvolvida em Java 17 com Spring Boot 3 para a gestão de estoque de veículos.  
O sistema permite o cadastro, consulta, atualização e exclusão de informações sobre veículos, além de integração com banco de dados MySQL.

---

## Sumário
- [Sobre o Projeto](#sobre-o-projeto)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Como Executar o Projeto](#como-executar-o-projeto)
- [Banco de Dados](#banco-de-dados)
- [Endpoints Principais](#endpoints-principais)
- [Autor](#autor)

---

## Sobre o Projeto
O Concessionária API tem como objetivo oferecer uma solução simples e eficiente para o gerenciamento de estoque de veículos em uma concessionária.

Funcionalidades:
- Cadastro de veículos com informações detalhadas (marca, modelo, ano, valor, etc.)
- Atualização e exclusão de registros
- Busca por ID, marca ou modelo
- Persistência em banco de dados relacional (MySQL)
- Validação de dados com Bean Validation (`@Valid`)
- Documentação via Swagger (opcional)

---

## Tecnologias Utilizadas
- Java 17
- Spring Boot 3.4.11
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL Driver
- Lombok
- Maven

---

## Estrutura do Projeto

concessionaria/
├── src/
│ ├── main/
│ │ ├── java/com/autocar/concessionaria/ # Código-fonte principal
│ │ └── resources/ # Configurações (application.properties, etc.)
│ └── test/ # Testes unitários
├── pom.xml # Dependências e plugins Maven
├── HELP.md
├── .gitignore
└── README.md

---

## Como Executar o Projeto

### 1. Clonar o repositório

git clone https://github.com/seuusuario/concessionaria.git
cd concessionaria

## 2. Configurar o banco de dados

Crie um banco de dados MySQL:

- CREATE DATABASE concessionaria_db;


--- 

## Configure as credenciais no arquivo application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/concessionaria_db
spring.datasource.username=root
spring.datasource.password=senha
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

## 3. Executar a aplicação

./mvnw spring-boot:run 

mvnw.cmd spring-boot:run (windows) 

A API será executada em:

http://localhost:8080

## Endpoints Principais (exemplo)
| Método | Endpoint         | Descrição                  |
| ------ | ---------------- | -------------------------- |
| GET    | `/veiculos`      | Lista todos os veículos    |
| GET    | `/veiculos/{id}` | Busca veículo por ID       |
| POST   | `/veiculos`      | Cadastra um novo veículo   |
| PUT    | `/veiculos/{id}` | Atualiza veículo existente |
| DELETE | `/veiculos/{id}` | Remove um veículo          |




Autor

André vitor de oliveira cirino

E-mail: andre.cirino.119010@a.fecaf.com.br

GitHub: https://github.com/Arno00000

LinkedIn: https://www.linkedin.com/in/andre-cirino-41b7a0350/

Este projeto está sob a licença MIT — veja o arquivo LICENSE para mais detalhes.


