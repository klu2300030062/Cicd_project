# HemoCell Spring Boot Backend

A Spring Boot backend application for the HemoCell Blood Donation System that handles data persistence for blood donation requests, blood needs, blood drive hosting, and user tracking.

## Features

- **Blood Donation Management**: Handle blood donation requests with validation
- **Blood Request Management**: Manage requests for blood needs
- **Blood Drive Hosting**: Handle requests to host blood drives
- **Contact/Help Requests**: Manage contact form submissions
- **User Tracking**: Track user interactions and form submissions
- **Input Validation**: Comprehensive validation for all inputs
- **CORS Support**: Configured for frontend-backend communication
- **Error Handling**: Global exception handling with detailed error responses

## Technology Stack

- **Java**: 17
- **Spring Boot**: 3.1.5
- **Database**: MySQL
- **JPA/Hibernate**: For ORM
- **Maven**: For dependency management

## Prerequisites

- Java 17 or higher
- MySQL Server
- Maven 3.6+

## Database Setup

1. Create a MySQL database named `hemocell_db`
2. Update the database connection details in `src/main/resources/application.properties` if needed:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hemocell_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=password
```

## API Endpoints

### Blood Donation
- `POST /api/create-donate-blood` - Create a blood donation request
- `GET /api/donate-blood` - Get all donation requests
- `GET /api/donate-blood/{id}` - Get donation by ID
- `GET /api/donate-blood/blood-type/{bloodType}` - Get donations by blood type
- `DELETE /api/donate-blood/{id}` - Delete donation request

### Blood Requests
- `POST /api/create-need-blood` - Create a blood request
- `GET /api/need-blood` - Get all blood requests
- `GET /api/need-blood/{id}` - Get blood request by ID
- `GET /api/need-blood/blood-type/{bloodType}` - Get requests by blood type
- `DELETE /api/need-blood/{id}` - Delete blood request

### Blood Drive Hosting
- `POST /api/create-host-blood-drive` - Create a blood drive hosting request
- `GET /api/host-blood-drive` - Get all blood drive requests
- `GET /api/host-blood-drive/{id}` - Get blood drive request by ID
- `GET /api/host-blood-drive/city/{city}` - Get requests by city
- `DELETE /api/host-blood-drive/{id}` - Delete blood drive request

### Contact/Help
- `POST /api/create-need-help` - Create a help request
- `GET /api/need-help` - Get all help requests
- `GET /api/need-help/{id}` - Get help request by ID
- `DELETE /api/need-help/{id}` - Delete help request

### User Tracking
- `POST /api/insert-new-users` - Track user form submission
- `GET /api/user-tracking` - Get all user tracking records
- `GET /api/user-tracking/source/{source}` - Get tracking by source
- `GET /api/user-tracking/date/{date}` - Get tracking by date
- `DELETE /api/user-tracking/{id}` - Delete tracking record

## Request/Response Format

### Example Request (Blood Donation)
```json
POST /api/create-donate-blood
{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "+1234567890",
  "bloodType": "A+",
  "message": "Available for donation"
}
```

### Example Response
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "+1234567890",
  "bloodType": "A+",
  "message": "Available for donation",
  "createdAt": "2024-01-15T10:30:00"
}
```

## Running the Application

1. **Clone and navigate to the project directory**
   ```bash
   cd hemocell-spring-backend
   ```

2. **Build the application**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - API Base URL: `http://localhost:8080`
   - Health Check: `http://localhost:8080/api/donate-blood`

## Frontend Integration

The backend is configured to work with your React frontend running on:
- `http://localhost:5173` (Vite dev server)
- `http://localhost:3000` (Alternative port)

CORS is enabled for these origins.

## Validation Rules

- **Name**: 2-100 characters, required
- **Email**: Valid email format, required
- **Phone**: 10-15 characters, valid phone format, required
- **Blood Type**: Required for donations and requests
- **Institute**: Required for blood drive hosting
- **City**: Required for blood drive hosting
- **Message**: Up to 1000 characters (optional)

## Error Handling

The application includes comprehensive error handling:
- Validation errors return detailed field-level error messages
- Database errors are caught and returned as appropriate HTTP status codes
- CORS errors are handled gracefully

## Development

### Project Structure
```
src/main/java/com/hemocell/
├── controller/     # REST controllers
├── entity/         # JPA entities
├── repository/     # Data repositories
├── service/        # Business logic
└── config/         # Configuration classes
```

### Adding New Features

1. Create entity in `entity/` package
2. Create repository interface in `repository/` package
3. Create service class in `service/` package
4. Create controller in `controller/` package
5. Add validation annotations to entity fields
6. Update this README with new endpoints

## Support

For issues or questions, please check:
1. Application logs in the console
2. Database connection settings
3. CORS configuration
4. Validation rules for your data

## License

This project is part of the HemoCell Blood Donation System.
