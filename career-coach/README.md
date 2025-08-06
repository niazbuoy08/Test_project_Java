# CareerCoach - AI-Powered Job Readiness Platform

CareerCoach is a comprehensive platform designed to help job seekers in Bangladesh improve their employability through AI-powered CV reviews, aptitude tests, and mock interviews.

## Features

### For Job Seekers
- **AI-Powered CV Review**: Upload your CV and receive detailed feedback with suggestions for improvement
- **Aptitude Tests**: Take domain-specific tests modeled after local industry standards (Bangladesh Bank exams, tech assessments)
- **Mock Interviews**: Practice with AI-driven interview sessions that analyze communication, confidence, and technical skills
- **Progress Tracking**: Monitor your improvement over time with detailed analytics
- **Personalized Learning**: Receive customized learning roadmaps with free Bangladeshi resources

### For Administrators
- **Content Management**: Add and manage test modules, questions, and interview scenarios
- **User Analytics**: Track platform usage and user progress
- **Resource Management**: Update recommended learning resources and courses

## Technology Stack

### Backend
- **Java 17** with **Spring Boot 3.2.0**
- **Spring Security** with JWT authentication
- **Spring Data JPA** with MySQL database
- **Apache Tika** for document processing
- **OpenAI API** integration for AI features

### Frontend
- **React 18** with **TypeScript**
- **Material-UI (MUI)** for modern UI components
- **React Router** for navigation
- **Axios** for API communication
- **Recharts** for data visualization

## Project Structure

```
career-coach/
├── backend/                 # Spring Boot backend
│   ├── src/main/java/
│   │   └── com/careercoach/
│   │       ├── config/      # Configuration classes
│   │       ├── controller/  # REST controllers
│   │       ├── dto/         # Data Transfer Objects
│   │       ├── entity/      # JPA entities
│   │       ├── repository/  # Data repositories
│   │       ├── security/    # Security components
│   │       └── service/     # Business logic
│   └── src/main/resources/
│       └── application.yml  # Application configuration
├── frontend/                # React frontend
│   ├── public/
│   └── src/
│       ├── components/      # Reusable UI components
│       ├── context/         # React contexts
│       ├── pages/           # Page components
│       ├── services/        # API services
│       ├── types/           # TypeScript definitions
│       └── utils/           # Utility functions
└── README.md
```

## Prerequisites

- **Java 17** or higher
- **Node.js 16** or higher
- **MySQL 8.0** or higher
- **Git**

## Setup Instructions

### 1. Clone the Repository

```bash
git clone <repository-url>
cd career-coach
```

### 2. Database Setup

1. Install and start MySQL
2. Create a database named `career_coach_db`:

```sql
CREATE DATABASE career_coach_db;
```

3. Update database credentials in `backend/src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/career_coach_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true
    username: your_username
    password: your_password
```

### 3. Backend Setup

1. Navigate to the backend directory:

```bash
cd backend
```

2. Build and run the Spring Boot application:

```bash
./mvnw clean install
./mvnw spring-boot:run
```

The backend will start on `http://localhost:8080`

### 4. Frontend Setup

1. Navigate to the frontend directory:

```bash
cd frontend
```

2. Install dependencies:

```bash
npm install
```

3. Create a `.env` file in the frontend directory:

```env
REACT_APP_API_URL=http://localhost:8080/api
```

4. Start the React development server:

```bash
npm start
```

The frontend will start on `http://localhost:3000`

## Configuration

### Environment Variables

#### Backend
- `OPENAI_API_KEY`: Your OpenAI API key for AI features
- `MAIL_USERNAME`: Email username for notifications
- `MAIL_PASSWORD`: Email password for notifications

#### Frontend
- `REACT_APP_API_URL`: Backend API URL

### Default Admin User

The application creates a default admin user:
- Username: `admin`
- Password: `admin123`

## API Documentation

### Authentication Endpoints
- `POST /api/auth/signin` - User login
- `POST /api/auth/signup` - User registration

### User Endpoints
- `GET /api/user/profile` - Get user profile
- `PUT /api/user/profile` - Update user profile
- `GET /api/user/dashboard` - Get dashboard data

### CV Management
- `POST /api/cv/upload` - Upload CV for review
- `GET /api/cv/list` - Get user's CVs
- `GET /api/cv/{id}` - Get CV details

### Test Management
- `GET /api/test/modules` - Get available test modules
- `POST /api/test/start` - Start a test session
- `POST /api/test/submit` - Submit test answers

### Interview Management
- `POST /api/interview/start` - Start interview session
- `POST /api/interview/question` - Submit interview response
- `GET /api/interview/feedback` - Get interview feedback

## Features Implementation Status

- ✅ Project Structure Setup
- ✅ Authentication & Authorization (JWT)
- ✅ Database Entities & Repositories
- ✅ Basic REST APIs
- ✅ React Frontend with Material-UI
- ✅ User Dashboard
- 🚧 CV Upload & AI Review
- 🚧 Aptitude Test System
- 🚧 Mock Interview System
- 🚧 Admin Panel
- 🚧 AI Integration (OpenAI)
- 🚧 File Upload & Processing

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-feature`)
3. Commit your changes (`git commit -am 'Add new feature'`)
4. Push to the branch (`git push origin feature/new-feature`)
5. Create a Pull Request

## Bangladesh-Specific Features

- **Education Levels**: S.S.C, H.S.C, Bachelor's, Master's, PhD
- **Job Domains**: IT, Banking & Finance, Healthcare, Education, Manufacturing, Telecommunications, Government Services, NGO & Development
- **Local Exam Patterns**: Bangladesh Bank exam formats, local tech interview patterns
- **Resource Integration**: Bengali language YouTube tutorials, local scholarship information

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For support and questions, please contact [your-email@example.com]