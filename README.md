# Email Campaign Management API

A Spring Boot REST API for creating email campaigns, adding recipients, scheduling campaigns, simulating email processing, and viewing campaign statistics.

## Tech Stack

* Java 21
* Spring Boot
* Spring Data JPA / Hibernate
* MySQL
* Flyway
* Maven
* Lombok
* Bean Validation

## Project Structure

```text
src/main/java/com/project/email_campaign_api
├── controller
├── dto
├── entity
├── exception
├── repository
└── service
```

## Database

The application uses MySQL.

### Create the Database

```sql
CREATE DATABASE email_campaign_db;
```

Flyway automatically creates the required tables when the application starts.

## Configuration

Set the following environment variables:

```env
DB_URL=jdbc:mysql://localhost:3306/email_campaign_db
DB_USERNAME=root
DB_PASSWORD=your_mysql_password
```

See `.env.example` for the required format.


## Run the Application

1. Start MySQL.
2. Configure the required environment variables.
3. Run `EmailCampaignApiApplication`.

The application runs at:

```text
http://localhost:8080
```

## APIs

| Method | Endpoint                                 | Description             |
| ------ | ---------------------------------------- | ----------------------- |
| `POST` | `/api/campaigns`                         | Create campaign         |
| `GET`  | `/api/campaigns`                         | Get all campaigns       |
| `GET`  | `/api/campaigns/{id}`                    | Get campaign by ID      |
| `POST` | `/api/campaigns/{id}/recipients`         | Add recipients          |
| `POST` | `/api/campaigns/{id}/schedule`           | Schedule campaign       |
| `POST` | `/api/campaigns/process?campaignId={id}` | Process campaign        |
| `GET`  | `/api/campaigns/{id}/statistics`         | Get campaign statistics |

## Campaign Lifecycle

```text
DRAFT → SCHEDULED → PROCESSING → COMPLETED
```

## Recipient Status

```text
PENDING → DELIVERED
PENDING → FAILED
```

## Business Rules

* A new campaign starts with `DRAFT` status.
* Recipient email addresses must be valid.
* Duplicate emails are not allowed within the same campaign.
* A campaign must have at least one recipient before scheduling.
* The scheduled time must be in the future.
* Only `DRAFT` campaigns can be scheduled.
* Only scheduled campaigns whose scheduled time has arrived can be processed.
* A completed campaign cannot be processed again.
* Email delivery is simulated using random `DELIVERED` or `FAILED` results.

## Database Design

A campaign can have multiple recipients, while each recipient belongs to exactly one campaign.

```text
Campaign 1 ──────── * Recipient
```

A unique constraint on `(campaign_id, email)` prevents duplicate recipients within the same campaign.

## Error Handling

The application uses centralized exception handling with appropriate HTTP status codes:

| HTTP Status       | Description                                          |
| ----------------- | ---------------------------------------------------- |
| `400 Bad Request` | Invalid request or validation error                  |
| `404 Not Found`   | Requested campaign or resource does not exist        |
| `409 Conflict`    | Business rule conflict, such as duplicate recipients |

## Postman

Import `postman/Email Campaign Management API.postman_collection.json` into Postman to test the APIs.
## Future Improvements

* Pagination
* Status filtering
* Campaign name search
* Sorting by created date
* Automated tests
* Swagger/OpenAPI
* Docker / Docker Compose
* Authentication
* Queue-based processing
