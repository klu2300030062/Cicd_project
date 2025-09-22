# HemoCell Blood Donation System - Docker Deployment

## 🐳 Docker Setup Complete!

Your HemoCell application has been configured for Docker deployment with:
- ✅ **React Frontend** (Nginx container)
- ✅ **Spring Boot Backend** (Java container)
- ✅ **MySQL Database** (Database container)
- ✅ **Docker Compose** orchestration

## 🚀 Quick Start

### Prerequisites
- Docker installed on your system
- Docker Compose installed on your system

### 1. Build and Run
```bash
# Navigate to project root
cd /path/to/your/project

# Build and start all services
docker-compose up --build

# Or run in background
docker-compose up --build -d
```

### 2. Access the Application
- **Frontend**: http://localhost (or http://localhost:80)
- **Backend API**: http://localhost:8080/api/*
- **MySQL Database**: localhost:3306

### 3. Stop the Application
```bash
# Stop all services
docker-compose down

# Stop and remove volumes (WARNING: This deletes database data)
docker-compose down -v
```

## 🏗️ Architecture

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   React App     │    │ Spring Boot API │    │   MySQL DB      │
│   (Nginx:80)    │◄──►│   (8080)        │◄──►│   (3306)        │
└─────────────────┘    └─────────────────┘    └─────────────────┘
       │                        │                        │
       ▼                        ▼                        ▼
  User Interface        REST API Endpoints      Data Storage
```

## 📁 Project Structure

```
hemocell-blood-donation/
├── hemocell/                          # React Frontend
│   ├── Dockerfile                     # Frontend container config
│   ├── nginx.conf                     # Nginx configuration
│   └── .dockerignore                  # Docker ignore file
├── hemocell-spring-backend/           # Spring Boot Backend
│   ├── Dockerfile                     # Backend container config
│   ├── .dockerignore                  # Docker ignore file
│   └── src/main/resources/
│       └── application-docker.properties
├── docker-compose.yml                 # Orchestration config
└── DOCKER_README.md                   # This file
```

## 🔧 Services Configuration

### Frontend Service
- **Base Image**: node:18-alpine (build) → nginx:alpine (runtime)
- **Port**: 80
- **Features**:
  - React SPA with client-side routing
  - Nginx reverse proxy to backend API
  - Static asset caching
  - Security headers

### Backend Service
- **Base Image**: openjdk:17-jdk-slim
- **Port**: 8080
- **Features**:
  - Spring Boot application
  - MySQL database connection
  - CORS enabled for frontend
  - JPA/Hibernate ORM

### Database Service
- **Base Image**: mysql:8.0
- **Port**: 3306
- **Features**:
  - Persistent data storage
  - Auto database creation
  - MySQL 8.0 with native password auth

## 🔍 API Endpoints

All API endpoints are available at `http://localhost/api/`:

- `POST /api/create-donate-blood` - Submit blood donation form
- `POST /api/create-need-blood` - Submit blood request form
- `POST /api/create-host-blood-drive` - Submit blood drive hosting form
- `POST /api/create-need-help` - Submit contact form
- `POST /api/insert-new-users` - User tracking

## 🗄️ Database

### Connection Details
- **Host**: localhost (or mysql container)
- **Port**: 3306
- **Database**: hemocell_db
- **Username**: root
- **Password**: 2300030062@root

### Tables Created
- `donate_blood` - Blood donation requests
- `need_blood` - Blood requests
- `host_blood_drive` - Blood drive hosting requests
- `need_help` - Contact form submissions
- `user_tracking` - User activity tracking

## 🐛 Troubleshooting

### Common Issues

1. **Port already in use**
   ```bash
   # Check what's using the port
   netstat -tulpn | grep :80
   netstat -tulpn | grep :8080

   # Kill process if needed
   sudo kill -9 <PID>
   ```

2. **Database connection issues**
   ```bash
   # Check if MySQL container is running
   docker-compose ps

   # View MySQL logs
   docker-compose logs mysql
   ```

3. **Frontend not loading**
   ```bash
   # Check frontend container logs
   docker-compose logs frontend

   # Rebuild frontend
   docker-compose build --no-cache frontend
   ```

4. **Backend not starting**
   ```bash
   # Check backend logs
   docker-compose logs backend

   # Verify JAR file exists
   ls -la hemocell-spring-backend/target/
   ```

### Useful Commands

```bash
# View all logs
docker-compose logs -f

# Access container shells
docker-compose exec mysql bash
docker-compose exec backend bash
docker-compose exec frontend sh

# Rebuild specific service
docker-compose build --no-cache backend

# Clean up everything
docker system prune -a
```

## 🔒 Security Notes

- MySQL root password is set in docker-compose.yml
- CORS is configured to allow frontend domain
- Nginx includes security headers
- Consider changing default passwords for production

## 📊 Monitoring

### Health Checks
- **Frontend**: http://localhost
- **Backend**: http://localhost:8080/api/donate-blood
- **Database**: mysql -h localhost -u root -p

### Logs
```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f frontend
docker-compose logs -f backend
docker-compose logs -f mysql
```

## 🚀 Production Deployment

For production deployment, consider:

1. **Environment Variables**: Use `.env` file instead of hardcoded values
2. **SSL/TLS**: Add SSL certificates for HTTPS
3. **Database Backup**: Implement regular database backups
4. **Monitoring**: Add health checks and monitoring
5. **Security**: Use secrets management for passwords
6. **Scaling**: Configure load balancing if needed

## 🎉 Success!

Your HemoCell application is now containerized and ready for deployment! The complete system includes a modern React frontend, robust Spring Boot backend, and MySQL database - all orchestrated with Docker Compose.

**Happy Deploying!** 🚀
