# AQA Project

Автотестовый фреймворк для UI- и API-тестирования на Java: **Selenide** для UI (демо-сайт [saucedemo.com](https://www.saucedemo.com/)) и **REST Assured** для API, с отчётностью через **Allure** и запуском через **TestNG**. Пайплайн собран на **Jenkins**, тесты в UI-режиме гоняются против **Selenium Grid (Chrome)** в Docker.

## Стек технологий

- **Java 17**, **Maven**
- **TestNG 7.10** — тест-раннер, сьюты, параллельный запуск, DataProvider'ы
- **Selenide 7.16** — UI-тесты
- **REST Assured 5.5** — API-тесты
- **Allure 2.35** — отчётность (`allure-testng`, `allure-selenide`), скриншоты крепятся к упавшим тестам
- **Lombok**, **Jackson**, **SLF4J + Logback** — вспомогательные библиотеки
- **Docker / Docker Compose** — Jenkins + Selenium Standalone Chrome
- **Jenkins** (`Jenkinsfile`) — CI-пайплайн с выбором сьюта и публикацией Allure/JUnit отчётов

## Структура проекта

```
src/
├── main/java/
│   ├── api/
│   │   ├── actions/       # методы работы с API (UserApi и т.д.)
│   │   ├── base/          # базовые классы и методы для API-тестов
│   │   └── models/        # POJO-модели запросов/ответов
│   ├── config/            # чтение конфигурации (ConfigReader)
│   ├── infostructure/     # слушатели TestNG, ретраеры, кастомный репортер
│   ├── ui/
│   │   ├── base/          # базовый класс UI-теста, кастомные Selenide-условия
│   │   └── pages/         # Page Object классы (LoginPage, InventoryPage...)
│   └── utils/             # генерация тестовых данных, ассерты, доп. слушатели
├── test/java/tests/
│   ├── api/                # API-тесты
│   └── ui/                 # UI-тесты
└── test/resources/
    ├── config-{at,dev,stage}.properties  # конфиги окружений
    └── global.properties                 # общие настройки
```

Проект построен по паттерну **Page Object** (UI) и слоем **Actions/Models** (API).

## Быстрый старт

### Требования

- JDK 17+
- Maven 3.8+
- Docker и Docker Compose (для запуска UI-тестов через Selenium Grid)

### Запуск через Docker Compose (Jenkins + Selenium)

```bash
docker-compose up -d
```

Поднимет:
- Jenkins на `http://localhost:8080`
- Selenium Standalone Chrome на `http://localhost:4444` (VNC-просмотр — `http://localhost:7900`)

### Запуск тестов локально

Все тесты (API + UI):
```bash
mvn clean test
```

Только API-тесты:
```bash
mvn clean test -Papi
```

Только UI-тесты:
```bash
mvn clean test -Pui
```

По умолчанию UI-тесты идут через удалённый Selenium (`remote.connection.use=true` в `global.properties`, адрес `http://selenium-chrome:4444/wd/hub`). Для локального запуска в браузере на своей машине измените это значение или соответствующий системный property.

### Выбор окружения

Окружение задаётся параметром `-Denv` (значения соответствуют файлам `config-<env>.properties`: `at`, `dev`, `stage`). По умолчанию используется `at`.

```bash
mvn clean test -Denv=dev
```

Любой параметр из `.properties`-файлов можно переопределить через `-D`, например:
```bash
mvn clean test -Dbrowser=firefox -Dtimeout=15000
```

## Отчётность

Тесты используют Allure listener (`io.qameta.allure.testng.AllureTestNg`), результаты пишутся в `target/allure-results`.

Просмотр отчёта локально:
```bash
mvn allure:serve
```

## CI/CD

`Jenkinsfile` описывает пайплайн:
1. Триггер по push в GitHub (`githubPush()`)
2. Параметр `TEST_SUITE` — выбор сьюта (`all` / `api` / `ui`)
3. Запуск `mvn clean test` с соответствующим TestNG-сьютом
4. Публикация JUnit- и Allure-отчётов

## Версия билда

В Jenkins стадия `Version` считает номер билда по количеству коммитов и пишет его в имя билда; тот же номер передаётся в Maven через `-Drevision` (в `pom.xml` версия — `${revision}`, локально по умолчанию `1.0.0-SNAPSHOT`).

| Ветка | Пример | Что означает число в конце |
|---|---|---|
| `main` | `1.0.0-44` | общее число коммитов в истории `main` |
| любая другая (`feature/login`) | `1.0.0-feature-login-4` | число коммитов, сделанных в ветке после отхода от `main` |

Каждый новый коммит увеличивает число на 1. Базовая часть (`1.0.0`) задаётся в `Jenkinsfile` (`BASE_VERSION`). Для подсчёта нужна полная история git, поэтому checkout выполняется без shallow clone.

## TestNG-сьюты

- `launches/master.xml` — запускает `launches/api.xml` + `launches/ui.xml`
- `launches/api.xml` — пакет `tests.api`
- `launches/ui.xml` — пакет `tests.ui`, параллельный запуск (`parallel="methods"`, `thread-count=3`)
