# Bot Comment analyser

A web application that analyses YouTube video comments to estimate the percentage of bot/spam comments. Built with Spring Boot (backend) and React (frontend).

## Features

- Analyses YouTube video comments for bot activity
- Uses multiple detection strategies:
  - Duplicate text detection
  - Spam pattern matching
  - Suspicious username analysis
  - Timing cluster detection
- Displays total comments, bot count, and bot percentage
- Shows flagged comments with reasons and bot scores
- Interactive pie chart visualization
- Modular architecture for future platform support (Instagram, X/Twitter, TikTok)

## Tech Stack

### Backend

- Java 21
- Spring Boot 4.1.0
- Maven
- H2 Database (development)
- Spring Data JPA
- YouTube Data API v3

### Frontend

- React 18
- Vite
- Axios
- Recharts

## Prerequisites

- Java 21 or higher
- Maven
- Node.js 18+ and npm
- YouTube Data API v3 API key

## Setup Instructions

### 1. Get YouTube Data API Key

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select an existing one
3. Navigate to "APIs & Services" > "Library"
4. Search for "YouTube Data API v3" and enable it
5. Go to "APIs & Services" > "Credentials"
6. Create an API key
7. Copy the API key for later use

### 2. Backend Setup

```bash
cd backend

# Set the YouTube API key as an environment variable
# On Windows (PowerShell):
$env:YOUTUBE_API_KEY="your_api_key_here"

# On Windows (Command Prompt):
set YOUTUBE_API_KEY=your_api_key_here

# On Linux/Mac:
export YOUTUBE_API_KEY=your_api_key_here

# Build and run the application
mvn spring-boot:run
```
For this project i have made `.env` file in backend directory and configured the SpringBootApplication instance to load the `.env` file's contents. 

The backend will start on `http://localhost:8080`

### 3. Frontend Setup

```bash
cd frontend

# Install dependencies
npm install

# Start the development server
npm run dev
```

The frontend will start on `http://localhost:5173`

## Usage

1. Open your browser and navigate to `http://localhost:5173`
2. Paste a YouTube video URL into the input field
3. Click "analyse Comments"
4. View the results:
   - Total comments analysed
   - Bot comment count and percentage
   - Pie chart showing bot vs human comment distribution
   - List of flagged comments with reasons

## API Endpoints

### POST /api/analyse

analyses comments for a given YouTube URL.

**Request Body:**

```json
{
  "url": "https://www.youtube.com/watch?v=VIDEO_ID"
}
```

**Response:**

```json
{
  "videoId": "VIDEO_ID",
  "videoTitle": "Video Title",
  "totalCommentsanalysed": 100,
  "botCommentCount": 25,
  "botPercentage": 25.0,
  "flaggedComments": [...]
}
```

### GET /api/history

Returns the history of all analyses.

**Response:**

```json
[
  {
    "id": 1,
    "videoId": "VIDEO_ID",
    "videoTitle": "Video Title",
    "totalComments": 100,
    "botComments": 25,
    "botPercentage": 25.0,
    "analysedAt": "2024-01-01T12:00:00"
  }
]
```

## Bot Detection Strategies

### 1. Duplicate Text Strategy (Weight: 0.35)

- Identifies comments with identical or near-identical text
- Normalizes text (lowercase, removes punctuation/whitespace)
- Flags comments with 3+ duplicates

### 2. Spam Pattern Strategy (Weight: 0.30)

- Detects promotional phrases and spam keywords
- Identifies emoji-only comments
- Flags suspicious URLs and short generic praise

### 3. Suspicious Username Strategy (Weight: 0.15)

- Identifies random alphanumeric usernames
- Flags default-style names with numbers
- Detects excessive special characters

### 4. Timing Cluster Strategy (Weight: 0.20)

- Groups comments by publication timestamp
- Flags clusters of 5+ comments posted within the same minute
- Checks for low text diversity within clusters

## Project Structure

### Backend

```
backend/
├── src/main/java/com/botanalyser/
│   ├── controller/          # REST controllers
│   ├── service/             # Business logic
│   ├── strategy/            # Bot detection strategies
│   ├── dto/                 # Data transfer objects
│   ├── entity/              # JPA entities
│   ├── repository/          # Data repositories
│   ├── config/              # Configuration classes
│   └── exception/           # Exception handling
└── src/main/resources/
    └── application.properties
```

### Frontend

```
frontend/
├── src/
│   ├── components/         # React components
│   ├── api/                # API client
│   ├── App.jsx             # Main application
│   └── main.jsx            # Entry point
├── index.html
├── package.json
└── vite.config.js
```

## Database

The application uses H2 database for development. Data is stored in `./backend/data/botanalyser.mv.db`.

To access the H2 console:

- Navigate to `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:file:./data/botanalyser`
- Username: `sa`
- Password: (leave empty)

## Future Enhancements

- Add support for Instagram, X/Twitter, and TikTok
- Implement machine learning-based bot detection
- Add user authentication and analysis history
- Export analysis results as CSV/PDF
- Real-time comment monitoring
- Adjustable detection thresholds via UI

## License

This project is provided as-is for educational purposes.
