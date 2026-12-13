# td-migration-p2jsa

## Призначення проєкту
Практикум з міграції проєкту TrucksDispatch від моноліту PHP до фронт-бек архітектури, заснованої на Spring Boot та Angular.

## Стадії міграції:
1. ### Старт: монолітний PHP проєкт без UI-стилів. СУБД - MySQL.
2. ### Виокремлення бекенду на Spring Boot. PHP - лише фронт. Використані підтехнології:
* R2DBC + DatabaseClient замість Spring JDBC
* Web Flux (Mono/Flux)
* REST
* Netty
3. ### Додаткова аутентифікація фронта на беку за допомогою секрету та, можливо, підтримка цілісності за допомогою контрольної суми.
4. ### Заміна фронта на PHP на фронт на NodeJS, Vite, Angular, Material.

### Проекти

|Назва|Призначення|
|-------|------|
|`source-php`|стартовий прототип - моноліт на PHP|
|`back-spring`|бекенд на Spring|
|`front-php`|фронтенд на PHP, що взаємодіє із бекендом|
|`front-angular`|фронтенд на Angular, що взаємодіє із бекендом|

### Застосунки
|Запуск|URL|Призначення|
|------|---|-----------|
|```./scripts/start-source-php.sh```|[http://localhost:8180](http://localhost:8180)|стартовий PHP-моноліт|
|```./scripts/start-back.sh```|[http://localhost:8181](http://localhost:8181)|Spring-бек (**TODO**)|
|```./scripts/start-front-php.sh```|[http://localhost:8182](http://localhost:8182)|PHP-фронт (**TODO**)|
|```./scripts/start-front-angular.sh```|[http://localhost:5173](http://localhost:5173)|Angular-фронт (**TODO**)|


