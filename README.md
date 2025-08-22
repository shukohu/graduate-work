# Дипломный проект: Доска объявлений
## Описание проекта 
Приложение для размещения и управления объявлениями с возможностью оставлять комментарии.
Реализована система ролей: 'User' и 'Admin'.

## Участники команды
- Виктория Дашиева 

## Используемые технологии 
- Java 17
- Spring Boot
- Spring Security 
- Spring Data JPA (Hibernate)
- PostgreSQL
- Liquibase 
- Lombok
- Maven
- Swagger / OpenAPI
- MapStruct
- Junit / Mockito 
## Запуск проекта 
1. Установите PostgreSQL или поднимите через Docker: ``bash
    docker-compose up -d
2. Настроить базу данных в application.properties
3. Запустить приложение: `mvn spring-boot:run`

## API endpoints 
- GET /ads - получить все объявления
- POST /ads - создать объявление
- GET /ads/{id} - получить объявление по ID
- и т.д.