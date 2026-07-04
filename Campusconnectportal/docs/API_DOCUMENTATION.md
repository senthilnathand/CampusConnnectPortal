# API Documentation

## Authentication
- POST /api/v1/auth/register
- POST /api/v1/auth/login
- POST /api/v1/auth/refresh
- POST /api/v1/auth/logout

## Departments
- POST /api/v1/departments
- GET /api/v1/departments
- GET /api/v1/departments/{id}

All responses follow the structure:
{
  "status": 200,
  "message": "...",
  "timestamp": "...",
  "data": {}
}
