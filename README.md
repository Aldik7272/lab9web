# Event Registration API

Веб-приложение на Spring Boot (Spring Data JPA) для работы со списком событий с клиентской страницей управления и базой данных PostgreSQL 16 в Docker.

## Требования

- Java (JDK) и Gradle (либо `./gradlew` / `gradlew.bat`)
- Docker Desktop
- Браузер и клиент PostgreSQL (pgAdmin или `psql`)

## Настройка переменных окружения

Локальные параметры для контейнера задаются в файле `docker.local.env` (исключён из репозитория через `.gitignore`):

```env
POSTGRES_DB=event_db
POSTGRES_USER=your_db_user
POSTGRES_PASSWORD=your_db_password
