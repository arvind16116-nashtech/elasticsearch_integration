Spring Boot Elasticsearch Integration
This project demonstrates integration of Elasticsearch with Spring Boot for performing CRUD (Create, Read, Update, Delete) operations using Spring Data Elasticsearch.

Prerequisites
        Java 17+

        Maven 3.6+

        Elasticsearch instance running locally or remotely (e.g., on http://localhost:9200)

        IDE such as IntelliJ IDEA, Eclipse etc.

Project Setup
    1. Add the following dependencies to pom.xml:
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-elasticsearch</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        
    2. Configure Elasticsearch connection in application.properties or application.yml:
        spring.elasticsearch.rest.uris=http://localhost:9200
        spring.elasticsearch.rest.username=
        spring.elasticsearch.rest.password=
        
    Running the Application
        Start your Elasticsearch server.

        Run the Spring Boot application.

        Use tools like Postman or curl to test the REST API endpoints.
        
    API Examples
        Create Book: POST /api/v1/books

        Get Book by ID: GET /api/v1/books/{id}

        Get Books by Author: GET /api/v1/books/author/{author}
        
        Get Books by Fuzzy Title: GET /api/v1/books/title/{title}

        Update Book: PUT /api/v1/books/{id}

        Delete Book: DELETE /api/v1/books/{id}

Notes
        Use distinct URL paths for different query types to prevent ambiguous handler errors.

        Update Elasticsearch mappings carefully; changing field types requires reindexing.

        Secure sensitive data such as credentials via environment variables or secured vaults.


