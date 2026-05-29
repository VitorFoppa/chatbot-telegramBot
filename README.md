# Telegram Bot com Controle de Acesso (RBAC)

Bot desenvolvido em Java com Spring Boot e integração com Telegram API.

O projeto implementa autenticação/autorização baseada em níveis de acesso (RBAC), utilizando PostgreSQL para persistência dos usuários.

---

# Tecnologias Utilizadas

* Java 21
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Maven
* Telegram Bots API
* Lombok

---

# Funcionalidades

* Integração com Telegram Bot API
* Controle de acesso por níveis
* Persistência de usuários no PostgreSQL
* Sistema RBAC (Role-Based Access Control)

---

# Níveis de Acesso

| Role      | Permissões                   |
| --------- | ---------------------------- |
| USER      | Comandos básicos             |
| MODERATOR | USER + comandos de moderação |
| ADMIN     | Acesso total                 |

---

# Estrutura do Projeto

```txt
src/main/java/com/vitor/backend
│
├── bot
│   └── TelegramBot.java
│
├── entity
│   ├── User.java
│   └── Role.java
│
├── repository
│   └── UserRepository.java
│
└── BackendApplication.java
```

---

# Configuração do Banco

Crie o banco PostgreSQL:

```sql
CREATE DATABASE telegrambot;
```

---

# application.properties

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/telegrambot
spring.datasource.username=postgres
spring.datasource.password=postgres

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

telegram.bot.token=SEU_TOKEN
```

---

# Executando o Projeto

## Instalar dependências

```bash
mvn clean install
```

## Rodar aplicação

```bash
mvn spring-boot:run
```

---

# Inserindo Usuários

Exemplo:

```sql
INSERT INTO users(username, password, role, telegram_id)
VALUES ('vitor', '123', 'ADMIN', 123456789);
```

---

# Comandos do Bot

| Comando    | Role Necessária |
| ---------- | --------------- |
| /user      | USER            |
| /moderator | MODERATOR       |
| /admin     | ADMIN           |

---

# Como descobrir o Telegram ID

Ao enviar uma mensagem para o bot, o terminal exibirá:

```txt
TELEGRAM ID: 123456789
```

---


# Autor

Vitor Foppa

```
```
