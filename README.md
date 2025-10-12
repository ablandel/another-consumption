# Another Consumption (٩⚡◡⚡)۶

Simple project to test Maven + Kotlin + Kafka + Spring Boot against a relational and time series database.

### Start the project

A `compose.yaml` file is provided to easier the developments. Another `PostgreSQL` instance can be used; in this
case the `application.yaml` may have to be updated.

```shell
docker compose up
```

This project is also configured with the `spring-boot-docker-compose` Spring dependency. The `docker-compose.yaml` can
be automatically launched using `spring.docker.compose.enabled` property.

#### Start the server

The server can be run using `maven`:

```shell
./mvnw spring-boot:run
```

#### Fetch data

This `curl` command can be used to get the data generated via the internal test producer:

```shell
curl -G "http://localhost:8080/api/v1/raw/consumptions" \
  --data-urlencode "deviceId=device-1" \
  --data-urlencode "start=1970-01-01T00:00:00Z" \
  --data-urlencode "end=2099-12-31T23:59:59Z"
```
