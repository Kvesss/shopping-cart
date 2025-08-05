**Demo Project for Practice**

Simple Shopping Cart microservice application.

OpenAPI documentation: http://localhost:8080/swagger-ui.html


**How to run locally**

1. Run Docker Desktop/Rancher Desktop or any other container management provider (Docker Daemon running)

   1. run this command to setup the MongoDB
       docker run -d --name mongodb \
           -p 27017:27017 \
           -e MONGO_INITDB_DATABASE=cart-db \
      mongo:7.0
   2. run *mvn spring-boot:run*

**Run using Docker Compose**

2. In the project directory run *docker-compose up*



TODOs
- Validation of requests    - DONE
    - each item should have at least one price? (is this part of validation) - DONE
    - all the attributes of both items and prices are mandatory and should have their respective proper values - DONE
- Setup Feign Client mock to Product Catalog
- Unit Tests - DONE
- provide statistics on how many offers of a particular id and action were sold in a particular period - ***Why is this a part of Shopping Cart service?***
- implement Price and Action logic - DONE ?
- setup Swagger API docs - DONE
- setup resiliency upgrade
- some caching (caching the response on the client and the cloud side is assumed) - but caching the cart is needed there could be timeframe setup to delete the cart
- Dockerfile, and everything necessary for deployment - DONE
- Security - handled in the Gateway