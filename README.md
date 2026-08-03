# Kingsman Barber - Backend

Backend da aplicação Kingsman Barber, responsável pelo gerenciamento de usuários, serviços, horários de atendimento e agendamentos.

## Tecnologias

- Java 21
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- PostgreSQL
- Hibernate
- Maven

## Funcionalidades

- Autenticação com JWT
- Cadastro e gerenciamento de serviços
- Configuração da agenda semanal
- Configuração de disponibilidade personalizada por dia
- Gerenciamento de horários de atendimento
- API REST

## Estrutura

- Authentication
- Services
- Weekly Schedule
- Customized Schedule
- Catalog
- Appointments (em desenvolvimento)

## Banco de dados

- PostgreSQL

## Configure o ambiente

* Utilize o **JDK 17**.
* Instale o **PostgreSQL**.
* Crie um banco de dados chamado **barbearia**.

## Configure o `application.properties`

```properties
DB_HOST=
DB_PORT=
DB_NAME=barbearia
DB_USERNAME=
DB_PASSWORD=
JWT_SECRET=
```


## Como executar

```bash
git clone https://github.com/CarlosAudre/barbearia_spring
cd barbearia-spring

./mvnw spring-boot:run
