# mongoaggregation-microservice
Microservice in SpringBoot with MongoDB and Docker

This microservice uses hexadecimal architecture following this folder structure:
<pre>
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── fvillegasos/
│   │           └── mongoaggregation_microservice/
│   │               ├── adapter/
│   │               │   ├── in/
│   │               │   │   └── rest
│   │               │   └── out
│   │               ├── application/
│   │               │   └── usecase
│   │               ├── config
│   │               └── domain/
│   │                   ├── model
│   │                   ├── repository
│   │                   └── service
│   └── resources
└── test/
    └── java/
        └── com/
            └── fvillegasos/
                └── mongoaggregation_microservice/
                    ├── integration
                    ├── e2e
                    └── unit
</pre>

The app is fully dockerized, so that means you will only need to run this docker commands:
```
docker-compose down
docker-compose up --build
```
After that, app will be deployed on localhost:3000, you can use the healthcheck endpoint for making sure everything is correct:
```
curl --location 'localhost:3000/common/healthcheck'
```