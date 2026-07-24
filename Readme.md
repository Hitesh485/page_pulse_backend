# Page Pulse Backend

A Spring Boot REST API that audits any website URL and returns useful SEO and page statistics.

## Features

- Audit any public website URL
- Returns:
    - HTTP Status
    - Response Time
    - Page Title
    - Meta Description
    - H1 Count
    - Images Missing Alt Text
    - Approximate Word Count
- Handles invalid URLs
- Handles timeout exceptions
- Handles non-HTML responses
- Global exception handling
- Swagger API documentation

## Tech Stack

- Java 25
- Spring Boot
- Maven
- Jsoup
- Lombok
- Spring Validation
- Swagger (OpenAPI)

## API Endpoint

### Audit Website

**POST**

```
/api/v1/audit
```

### Request

```json
{
  "url": "https://example.com"
}
```

### Success Response

```json
{
  "status": 200,
  "responseTime": 245,
  "title": "Example Domain",
  "metaDescription": "Example Domain",
  "h1Count": 1,
  "missingAltImages": 0,
  "wordCount": 145
}
```

## Running Locally

Clone the repository

```bash
git clone https://github.com/<your-username>/page-pulse-backend.git
```

Run the project

```bash
mvn spring-boot:run
```

Swagger

```
http://localhost:8080/swagger-ui/index.html
```

## Error Handling

The API gracefully handles:

- Invalid URLs
- Timeout errors
- Network failures
- Non-HTML responses
- Validation errors

## Project Structure

```
src
├── controller
├── dto
├── exception
├── service
└── PagePulseApplication
```

## AI Usage

AI tools were used to assist with project planning, code review, and documentation. All implementation, testing, debugging, and final decisions were completed manually.

## Author

Hitesh Kumar