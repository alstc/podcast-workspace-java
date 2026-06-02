# Podcast Workspace

A podcast management system built with Java Spring Boot, providing RESTful APIs for managing podcast seasons, episodes, guests, recording plans, editing tasks, and sponsor segments.

## Features

- **Dashboard Statistics** - Overview of podcast data
- **Season Management** - Create and manage podcast seasons
- **Episode Management** - Create, edit, and track episodes
- **Guest Management** - Manage guest information
- **Recording Plans** - Schedule recording sessions
- **Editing Tasks** - Track post-production tasks
- **Sponsor Segments** - Manage sponsor ads and segments

## Tech Stack

- **Java 21** - Programming language
- **Spring Boot 3.2.0** - Application framework
- **Spring Data JPA** - Data access layer
- **SQLite** - Lightweight database
- **Maven** - Build tool

## Getting Started

### Prerequisites

- JDK 21 or higher
- Maven 3.8+

### Running the Application

```bash
# Clone the repository
git clone https://github.com/yourusername/podcast-workspace.git
cd podcast-workspace

# Build and run
mvn spring-boot:run
```

The application will start at `http://localhost:8080`

### API Endpoints

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/dashboard/stats` | GET | Get dashboard statistics |
| `/api/seasons` | GET/POST | List or create seasons |
| `/api/seasons/{id}` | GET/PUT/DELETE | Get, update, or delete season |
| `/api/episodes` | GET/POST | List or create episodes |
| `/api/episodes/{id}` | GET/PUT/DELETE | Get, update, or delete episode |
| `/api/guests` | GET/POST | List or create guests |
| `/api/guests/{id}` | GET/PUT/DELETE | Get, update, or delete guest |
| `/api/recording-plans` | GET/POST | List or create recording plans |
| `/api/recording-plans/{id}` | PUT/DELETE | Update or delete recording plan |
| `/api/editing-tasks` | GET/POST | List or create editing tasks |
| `/api/editing-tasks/{id}` | PUT/DELETE | Update or delete editing task |
| `/api/sponsor-segments` | GET/POST | List or create sponsor segments |
| `/api/sponsor-segments/{id}` | PUT/DELETE | Update or delete sponsor segment |

### Query Parameters

- `GET /api/episodes?seasonId=1` - Filter episodes by season
- `GET /api/recording-plans?episodeId=1` - Filter recording plans by episode
- `GET /api/editing-tasks?episodeId=1` - Filter editing tasks by episode
- `GET /api/sponsor-segments?episodeId=1` - Filter sponsor segments by episode

## Project Structure

```
src/main/java/com/example/podcast/
├── PodcastWorkspaceApplication.java  # Main application class
├── config/                           # Configuration classes
├── controller/                       # REST API controllers
├── service/                          # Business logic
├── repository/                       # Data access layer
└── entity/                           # JPA entities
```

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
