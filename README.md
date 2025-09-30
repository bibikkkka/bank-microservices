Проект состоит из нескольких микросервисов:
- account-service — сервис обработки аккаунтов
- client-service — сервис клиентов
- credit-service — сервис кредитов

Каждый сервис использует собственную БД PostgreSQL и может запускаться отдельно или совместно с другими.

### 🚀 Как запустить
1. <b>Запуск всех сервисов:</b> docker-compose up
2. <b>Запуск только одного сервиса: </b>
   - docker-compose up account-service
   - ИЛИ в отдельном контейнере: docker-compose -f docker-compose.account.yml up
3. <b>Запуск двух сервисов выборочно:</b> docker-compose up account-service client-service
