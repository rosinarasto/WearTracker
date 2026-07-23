# WearTracker

## PostgreSQL + Docker

Start only PostgreSQL, then run the backend from your IDE or with Gradle:

```bash
docker compose -f docker-compose.db.yml up -d
```

Stop the standalone database without deleting its data:

```bash
docker compose -f docker-compose.db.yml down
```

Start the database and backend together instead:

```bash
docker compose up --build
```

The backend reads these defaults from environment variables:

- `DB_HOST=localhost`
- `DB_PORT=5432`
- `DB_NAME=weartracker`
- `DB_USERNAME=weartracker`
- `DB_PASSWORD=weartracker`

When started through Docker Compose, the app container connects to the `db` service automatically.

## API documentation

With the backend running, Swagger UI is available at [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html).
The generated OpenAPI document is available as JSON at [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs) and YAML at [http://localhost:8080/v3/api-docs.yaml](http://localhost:8080/v3/api-docs.yaml).

The currently available gear endpoint is `GET /api/gears`.

## Spring Profiles

- `postgresql` is the default profile used by the running application.
- `h2` uses an in-memory H2 database and is activated by the test suite.

To run the application against H2 manually, set `SPRING_PROFILES_ACTIVE=h2`.
