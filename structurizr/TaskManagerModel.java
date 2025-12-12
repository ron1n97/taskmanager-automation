workspace {

    model {

        // Актор
        user = person "Пользователь" {
            description "Работает с задачами через Web App"
        }

        // Контейнеры
        webApp = softwareSystem "Task Manager" {
            description "Система управления задачами"

            container "Web App" {
                description "Веб-приложение для взаимодействия с пользователем"
                technology "React / SPA"
            }

            backend = container "Backend API" {
                description "REST/GraphQL API с бизнес-логикой"
                technology "Java / Spring Boot"
                
                component "TaskService" {
                    description "Управляет задачами, CRUD и статусами"
                    technology "Java Service"
                }

                component "UserService" {
                    description "Управляет пользователями и правами"
                    technology "Java Service"
                }
            }

            database = container "Database" {
                description "Хранит данные о задачах и пользователях"
                technology "PostgreSQL / RDBMS"
            }
        }

        // Взаимодействия
        user -> webApp "Использует"
        webApp -> backend "Вызывает API"
        backend -> database "Читает и записывает данные"

        backend.component("TaskService") -> database "Использует для хранения задач"
    }

    views {
        systemContext webApp {
            include *
            autolayout lr
        }

        container webApp {
            include *
            autolayout lr
        }

        component backend {
            include *
            autolayout lr
        }

        theme default
    }
}

