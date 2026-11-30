# Golf Club Management API — QAP 4

## Project Overview

This project is a Spring Boot REST API for managing golf club members and tournaments. The API allows users to add and retrieve members and tournaments, register members for tournaments, and search for information using different criteria.

## Technologies Used

- Java 21
- Spring Boot
- Maven
- Spring Data JPA
- Hibernate
- MySQL
- AWS RDS
- Docker and Docker Compose
- Postman
- Git and GitHub

## Database Design

The application contains two main entities: Member and Tournament.

A many-to-many relationship is used because a member can participate in multiple tournaments, and each tournament can have multiple participating members. Hibernate manages this relationship using a join table called `tournament_members`.

The project uses a layered architecture consisting of entities, repositories, services and controllers.

## API Endpoints

### Members

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/members` | Add a member |
| GET | `/api/members` | Retrieve all members |
| GET | `/api/members/search/name?name=John` | Search by name |
| GET | `/api/members/search/type?type=Annual` | Search by membership type |
| GET | `/api/members/search/phone?phoneNumber=7095550123` | Search by phone number |
| GET | `/api/members/search/tournament-date?startDate=2026-12-05` | Search members by tournament start date |

### Tournaments

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tournaments` | Add a tournament |
| GET | `/api/tournaments` | Retrieve all tournaments |
| POST | `/api/tournaments/1/members/1` | Register member 1 for tournament 1 |
| GET | `/api/tournaments/search/date?startDate=2026-12-05` | Search by start date |
| GET | `/api/tournaments/search/location?location=Glendenning` | Search by location |

## Running the Project with Docker

Docker Compose was used to simplify the setup process for other developers. It runs the Spring Boot application and a MySQL database in separate containers.

To run the application:

1. Install and start Docker Desktop.
2. Clone this GitHub repository.
3. Open a terminal in the project directory.
4. Run `docker compose up --build -d`.
5. Run `docker compose ps` to verify that the containers are running.

The API can then be accessed at:

`http://localhost:8080/api/members`

No separate installation of Java, Maven or MySQL is required when running the application through Docker.

To stop the containers, run `docker compose down`.

A Docker volume is used to preserve database records between container restarts.

The Docker database is separate from the AWS RDS database and uses local development credentials.

## AWS RDS

An AWS RDS MySQL instance was created using the AWS Academy Learner Lab.

The database was configured using a Single-AZ instance and a security group that allows MySQL connections on port 3306 from my public IP address.

Spring Boot was connected to the database using the following environment variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

The database URL follows the format:

`jdbc:mysql://YOUR_RDS_ENDPOINT:3306/golfclub`

These variables were configured through IntelliJ's run configuration. Environment variables were used to avoid hardcoding sensitive database credentials into the project.

Hibernate automatically created the required database tables.

The application was successfully tested using AWS RDS. Full deployment of the API to AWS EC2 was not implemented.

## Testing

All 11 required API operations were manually tested using Postman. Screenshots were captured to demonstrate the functionality.

The Docker setup was also tested by retrieving and adding members while the application and MySQL database were running in containers.

Automated tests were skipped during the Docker image build because the database is not available at build time.

## Issues Encountered

Initially, I had difficulty connecting to my local MySQL server because of authentication and startup issues. I decided to use AWS RDS directly rather than continuing to troubleshoot the local database.

I also encountered a Maven synchronization issue in IntelliJ, which was resolved by switching to the bundled Maven version.

When first connecting Spring Boot to RDS, I received database URL and communication errors. These were resolved by correcting the database connection configuration.

Another issue occurred when testing the tournament registration endpoint. Postman returned a 404 error because the application had not been restarted after adding the endpoint. Restarting the application resolved the issue.

Docker Compose was used to allow other developers to run the application without needing access to my AWS RDS instance.

## Project Status

The required REST API functionality, database relationships, AWS RDS connection and Docker support have been completed and tested manually.

Full AWS application deployment and the optional CI/CD workflow were not implemented.