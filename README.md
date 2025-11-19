# School Management System

A comprehensive web application built with Spring Boot, Java, Thymeleaf, and Bootstrap for managing students, teachers, and grades in a school environment.

## Features

### Authentication & Authorization
- **Students**: Login with first name (username) and EGN (password)
- **Teachers**: Login with first name (username) and subject name (password)
- **Principal**: Login with first name (username) and last name (password)

### Student Features
- View personal information and grades
- See average grades for each subject
- Access to grade history with visual progress bars

### Teacher Features
- View all students in the school
- Add grades for their subject
- Delete grades they've added
- View recent grade activity

### Principal Features
- Manage all students (add, edit, delete)
- Update student information (class, section, etc.)
- View school statistics
- Access to all student records

## Technology Stack

- **Backend**: Spring Boot 3.2.0, Java 17
- **Database**: MariaDB
- **Frontend**: Thymeleaf, Bootstrap 5.3.2
- **Build Tool**: Gradle
- **Security**: Spring Security

## Prerequisites

- Java 17 or higher
- MariaDB database
- IntelliJ IDEA (recommended)

## Setup Instructions

### 1. Database Setup
1. Install MariaDB on your system
2. Create a database named `school_management`
3. Update database credentials in `src/main/resources/application.properties` if needed:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

### 2. Running the Application
1. Clone or download the project
2. Open in IntelliJ IDEA
3. Let Gradle sync the dependencies
4. Run the `SchoolManagementSystemApplication` class
5. Open your browser and navigate to `http://localhost:8080`

### 3. Sample Login Credentials

The application comes with pre-loaded sample data:

#### Students
- **Username**: Alex, **Password**: 1234567890
- **Username**: Sarah, **Password**: 2345678901
- **Username**: Michael, **Password**: 3456789012

#### Teachers
- **Username**: Ivan, **Password**: Mathematics
- **Username**: Elena, **Password**: Physics
- **Username**: Petar, **Password**: Chemistry

#### Principal
- **Username**: Maria, **Password**: Petrova

## Project Structure

```
src/
├── main/
│   ├── java/com/school/management/
│   │   ├── entity/          # JPA entities
│   │   ├── repository/      # Data access layer
│   │   ├── controller/      # Web controllers
│   │   ├── security/        # Security configuration
│   │   ├── service/         # Business logic
│   │   └── SchoolManagementSystemApplication.java
│   └── resources/
│       ├── templates/       # Thymeleaf templates
│       └── application.properties
└── test/
```

## Database Schema

- **students**: EGN (PK), first_name, last_name, class_name, section
- **teachers**: id (PK), first_name, last_name, subject
- **principals**: id (PK), first_name, last_name
- **grades**: id (PK), value, subject, created_at, student_egn (FK), teacher_id (FK)

## Features in Detail

### Grade Management
- Teachers can add grades (1.0 - 6.0 scale)
- Automatic average calculation per subject
- Grade history tracking with timestamps

### Student Management
- Principal can add new students
- Update student information (class transfers, etc.)
- Delete student records
- View all students with filtering options

### Security
- Role-based access control
- Secure authentication
- CSRF protection disabled for development

## Development Notes

- The application uses Hibernate for ORM
- Database schema is automatically created/updated
- Sample data is loaded on first startup
- All templates use Bootstrap for responsive design
- Thymeleaf provides server-side rendering

## Troubleshooting

1. **Database Connection Issues**: Ensure MariaDB is running and credentials are correct
2. **Port Already in Use**: Change the port in `application.properties`
3. **Build Issues**: Clean and rebuild the project in IntelliJ

## Future Enhancements

- Email notifications for grade updates
- Parent portal access
- Grade analytics and reports
- File upload for student documents
- Advanced search and filtering


