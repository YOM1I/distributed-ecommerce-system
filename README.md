# Distributed E-Commerce System

A Java EE e-commerce backend split into independently responsible subsystems and
connected through asynchronous JMS messaging. A REST gateway routes requests,
three worker services own separate business domains, and a CLI client exercises
the complete API.

## Highlights

- REST API gateway implemented with JAX-RS
- request/reply messaging over JMS with per-request temporary reply queues
- three domain services for users, catalog/cart, and orders/payments
- JPA entity model backed by a normalized MySQL/MariaDB schema
- role-aware operations for administrators, sellers, and customers
- shopping cart, wish list, catalog, ordering, and transaction workflows
- 23 operations exposed through an interactive Java client
- class and sequence diagrams documenting the distributed design

## Architecture

```text
CLI client
    |
    | HTTP / JSON
    v
JAX-RS gateway
    |
    | JMS request/reply
    +--------------+---------------+
    |              |               |
User service   Catalog service   Order service
    |              |               |
    +---------- JPA / MySQL --------+
```

The gateway maps each request type to the responsible service. A temporary JMS
reply queue isolates concurrent HTTP requests and avoids consumers receiving one
another's responses.

## Repository layout

```text
client/       Maven REST command-line client
gateway/      Java EE JAX-RS and JMS gateway
services/     three message-driven domain services
database/     repeatable schema and demonstration seed data
docs/uml/     class and payment sequence diagrams
```

## Technology

Java 8, Java EE 8, JAX-RS, JMS, JPA, Jersey, Maven, Ant, MySQL/MariaDB, and
GlassFish/Payara-compatible application-server resources.

## Running the system

1. Import `database/schema-and-seed.sql` into MySQL or MariaDB.
2. Configure the persistence unit and the six JMS queues listed in the gateway.
3. Deploy the gateway and start all three subsystem clients on a Java EE 8
   application server.
4. Build and start the CLI client:

```bash
cd client
mvn clean package
java -Decommerce.api.url=http://localhost:8080/testiramweb/resources/myServer \
  -cp target/MyClient-1.0-SNAPSHOT.jar \
  com.mycompany.mavenproject32.MyClient
```

The database contains demonstration accounts only. Their credentials are test
fixtures and must not be reused in a real deployment.

## Engineering scope

This is an academic distributed-systems project intended to demonstrate service
boundaries, messaging, persistence, and end-to-end request routing. Production
hardening would add hashed credentials, containerized infrastructure, automated
integration tests, and observability.
