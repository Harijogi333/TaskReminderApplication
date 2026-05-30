# TaskReminderApplication

A Spring Boot backend application that manages one-time and recurring tasks with flexible scheduling. It uses a cron-based scheduler to send email reminders before task execution, tracks task status, and prevents duplicate notifications using execution records.

## Features

- **One-Time Tasks**: Schedule tasks for a specific date and time
- **Recurring Tasks**: Set up tasks with cron expressions for flexible recurring patterns
- **Email Reminders**: Automatic email notifications sent before task execution
- **Task Status Tracking**: Monitor task completion and execution history
- **Duplicate Prevention**: Execution records prevent sending duplicate notifications
- **Flexible Scheduling**: Support for complex scheduling patterns via cron expressions
- **RESTful API**: Easy-to-use API endpoints for task management

## Technology Stack

- **Framework**: Spring Boot
- **Language**: Java
- **Build Tool**: Maven/Gradle
- **Scheduler**: Spring Task Scheduling with Cron support
- **Email**: Spring Mail (SMTP)
- **Database**: (Configure based on your setup - MySQL, PostgreSQL, H2, etc.)

## Prerequisites

- Java 11 or higher
- Maven 3.6+ or Gradle 7.0+
- (Optional) Docker and Docker Compose for containerized deployment
- Email service credentials (Gmail, SendGrid, or any SMTP provider)

## Installation

### 1. Clone the repository

```bash
git clone https://github.com/Harijogi333/TaskReminderApplication.git
cd TaskReminderApplication
```

### 2. Configure application properties

Create or update `src/main/resources/application.properties` (or `application.yml`):

```properties
# Server configuration
server.port=8080

# Database configuration
spring.datasource.url=jdbc:mysql://localhost:3306/task_reminder_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update

# Email configuration
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
spring.mail.properties.mail.smtp.starttls.required=true
```

### 3. Build the project

```bash
# Using Maven
mvn clean package

# Using Gradle
gradle clean build
```

### 4. Run the application

```bash
# Using Maven
mvn spring-boot:run

# Using Gradle
gradle bootRun

# Using JAR file
java -jar target/TaskReminderApplication-0.0.1-SNAPSHOT.jar
```

The application will start on `http://localhost:8080`

## API Endpoints

### Tasks Management

#### Create a Task

```http
POST /api/tasks
Content-Type: application/json

{
  "title": "Project Review",
  "description": "Review quarterly project progress",
  "taskType": "ONE_TIME",
  "scheduledTime": "2026-06-15T14:30:00",
  "cronExpression": null,
  "reminderMinutesBefore": 30,
  "recipientEmail": "user@example.com"
}
```

#### Create a Recurring Task

```http
POST /api/tasks
Content-Type: application/json

{
  "title": "Daily Report",
  "description": "Send daily status report",
  "taskType": "RECURRING",
  "scheduledTime": null,
  "cronExpression": "0 9 * * MON-FRI",
  "reminderMinutesBefore": 15,
  "recipientEmail": "team@example.com"
}
```

#### Get All Tasks

```http
GET /api/tasks
```

#### Get Task by ID

```http
GET /api/tasks/{id}
```

#### Update a Task

```http
PUT /api/tasks/{id}
Content-Type: application/json

{
  "title": "Updated Title",
  ...
}
```

#### Delete a Task

```http
DELETE /api/tasks/{id}
```

### Execution Records

#### Get Task Execution History

```http
GET /api/tasks/{id}/executions
```

## Cron Expression Examples

- `0 9 * * MON-FRI` - Every weekday at 9:00 AM
- `0 0 * * *` - Every day at midnight
- `0 0 0 * *` - Every day at 00:00
- `0 9 * * *` - Every day at 9:00 AM
- `0 */2 * * *` - Every 2 hours
- `0 0 1 * *` - First day of every month at midnight
- `0 0 0 1 1` - Every January 1st at midnight (annual)

For more cron expression help, visit [cron.guru](https://cron.guru/)

## Configuration Details

### Task Types

- **ONE_TIME**: Executes once at a specified date and time
- **RECURRING**: Executes repeatedly based on cron expression

### Email Reminders

- Reminders are sent `reminderMinutesBefore` minutes before the scheduled task execution
- Uses configured SMTP server for email delivery
- Execution records track sent reminders to prevent duplicates

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/harijogi333/taskreminder/
│   │       ├── controller/       # REST API endpoints
│   │       ├── service/          # Business logic
│   │       ├── model/            # Entity classes
│   │       ├── repository/       # Database access
│   │       ├── scheduler/        # Task scheduling logic
│   │       └── TaskReminderApplication.java  # Main class
│   └── resources/
│       └── application.properties
└── test/                         # Unit and integration tests
```

## Troubleshooting

### Email Not Sending

1. Check SMTP credentials in `application.properties`
2. Verify SMTP server settings (host, port)
3. For Gmail: Enable "Less Secure Apps" or use App Passwords
4. Check application logs for email service errors

### Tasks Not Executing

1. Verify cron expressions using [cron.guru](https://cron.guru/)
2. Check if scheduled task time has passed
3. Ensure database connectivity
4. Review Spring Boot logs for scheduling errors

### Database Issues

1. Verify database connection string
2. Check database credentials
3. Ensure database user has proper permissions
4. Run database migrations if applicable

## Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For issues, questions, or suggestions, please open an issue on the [GitHub repository](https://github.com/Harijogi333/TaskReminderApplication/issues).

## Author

**Harijogi333**

---

## Changelog

### Version 0.0.1 (Initial Release)

- Initial release with basic task scheduling
- Email reminder functionality
- Cron-based recurring task support
- Execution record tracking
- RESTful API endpoints

---

Last Updated: 2026-05-30
