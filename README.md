# Vehicles Workshop

REST API built with Quarkus and PostgreSQL 16 to manage vehicles in a workshop: track present vehicles, workflow status, service history, and Excel exports.

## Tech Stack

* Java 21
* Quarkus (`fast-jar` packaging)
* Hibernate ORM with Panache
* PostgreSQL 16 (`postgres:16-alpine`)
* Docker & Docker Compose
## Quick Start with Docker

You only need [Docker Desktop](https://www.docker.com/products/docker-desktop/) installed and **running**. Local Java and PostgreSQL installations are not required.

**1. Clone the repository**

```bash
git clone https://github.com/ThomasMassariXXIII/vehicles_workshop.git
cd vehicles_workshop
```

**2. Create the `.env` file**

Create a `.env` file in the project root next to `docker-compose.yaml` (make sure `.env` stays in `.gitignore`):

```env
DB_USER=workshop
DB_PASSWORD=change_this_password
DB_URL=jdbc:postgresql://db:5432/workshop
```

* `DB_NAME` and `DB_USER` default to `workshop` if omitted.
* `DB_PASSWORD` is **required** (Docker Compose will refuse to start if it is missing).

**3. Build and start the stack**

```bash
docker compose up -d --build
```

Check that both containers are running and inspect the app logs:

```bash
docker compose ps
docker compose logs -f app
```

The application is ready when the logs show `Listening on: http://0.0.0.0:8080`.

**4. Seed sample data**

Once the stack is up and the tables (`owner`, `vehicle`, `service`) exist, load `sample-data.sql` from the project root:

```bash
docker compose exec -T db psql -U workshop -d workshop < sample-data.sql
```

**5. Stop the stack**

```bash
docker compose down
```

Data persists in the `pgdata` volume. To wipe the database and reinitialize it from scratch (for example, after changing `DB_NAME` or `DB_USER`):

```bash
docker compose down -v
```

## Endpoints

| Method | Path | Description |
| --- | --- | --- |
| `GET` | `/services/{licensePlate}/history` | Retrieve the service history for a vehicle by license plate |
| `POST` | `/services/receive-vehicle` | Register an incoming vehicle service (`ReceiveVehicleRequest`) |
| `POST` | `/services/{id}/next-status` | Advance a service to the next status |
| `GET` | `/services/present/export` | Download an Excel (`.xlsx`) file of currently present vehicles |
| `GET` | `/vehicles/in-workshop` | List vehicles currently in the workshop |
| `GET` | `/vehicles/in-workshop/on-date?date=YYYY-MM-DD` | List vehicles in the workshop on a specific date |

## Repository Notes

* Never commit `.env` or temporary export files such as `veicoli_presenti.xlsx`.
* Commit `.env.example` with placeholder values so others know which environment variables to configure.
* Keep `pom.xml` and `src/main` included in `.dockerignore` so the Docker build context contains the Maven project.