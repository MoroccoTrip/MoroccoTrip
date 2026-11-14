# MoroccoTrip Android

MoroccoTrip Android is the native Android mobile application for the MoroccoTrip tourism project.

The application helps tourists discover Morocco, explore places and activities, create and manage trips, receive personalized recommendations, manage expenses, and use the AI travel assistant.

## Technology

- Java
- Android Native
- Android Studio
- Material 3
- Gradle Kotlin DSL (`build.gradle.kts`)
- REST API
- JSON

## Package

```text
com.moroccotrip.app
```

## Main Backend

The mobile application communicates with:

```text
moroccotrip-core
Java + Spring Boot
```

The Android application does not communicate directly with MongoDB.

For intelligent features, the communication flow is:

```text
Android Native
    |
    | REST / JSON
    v
moroccotrip-core
    |
    | HTTP / JSON
    v
moroccotrip-intelligence
Python + Flask
```

## Main Features

### Authentication

- Register
- Login
- Logout
- Forgot password
- Reset password
- Session/token handling

### Discovery

- Home
- Search
- Destinations
- Activities
- Place details
- Activity details
- Ratings and reviews
- Favorites

### Trip Management

- Create a trip
- Generate a trip with AI
- View itinerary
- Add activities
- Remove activities
- Modify activities
- View trip budget
- Track trip progress

### Recommendations

- Personalized recommendations
- Public ratings
- AI match score
- Recommendation reasons

Example:

```text
★ 4.8 (328)
AI Match 92%
```

The public rating and AI match score must remain visually different.

### Expenses

- Add expense
- View expenses
- Expense categories
- Total spent
- Remaining budget

### AI Assistant

Users can ask questions about:

- Places
- Activities
- Food
- Budget
- Destinations
- Their itinerary
- Trip modifications

## UI / UX Design

The application follows a modern, simple tourism design.

The UI should not look like a generic CRUD application.

Use:

```text
Image
  ↓
Name
  ↓
Rating
  ↓
Category
  ↓
Useful information
  ↓
Action
```

Use real tourism imagery where appropriate.

## MoroccoTrip Color System

Use these colors consistently throughout the application.

| Name | Hex | Usage |
|---|---|---|
| Primary Deep Blue | `#163A5F` | Main buttons, navigation, important actions |
| Primary Light | `#E8F1F8` | Selected states, soft backgrounds |
| Morocco Terracotta | `#D97745` | Accent actions, highlights |
| Background | `#F7F8FA` | Main screen background |
| Surface | `#FFFFFF` | Cards and content surfaces |
| Main Text | `#17202A` | Titles and primary text |
| Secondary Text | `#667085` | Supporting text |
| Success | `#2E8B68` | Success states |
| Border | `#E5E7EB` | Dividers and borders |
| Rating Star | `#F9B72A` | Ratings |
| Error | `#D64545` | Errors and destructive states |

## Typography

Use a clean modern sans-serif font.

Recommended hierarchy:

```text
Screen title
Section title
Card title
Body text
Secondary text
Caption
```

Avoid excessive font sizes and keep text readable on small Android screens.

## Spacing

Use a consistent spacing system:

```text
4dp
8dp
12dp
16dp
20dp
24dp
32dp
```

Main horizontal screen padding:

```text
24dp
```

Minimum touch target:

```text
44dp × 44dp
```

## Components

Create reusable Java/Android UI components for:

- Primary button
- Secondary button
- Search bar
- Place card
- Activity card
- Trip card
- Recommendation card
- Rating display
- Bottom navigation
- Top app bar
- Loading state
- Empty state
- Error state
- Snackbar

## Rating Display

Ratings should appear directly in lists.

Example:

```text
Jemaa el-Fnaa
Marrakech
★ 4.7 (3.2k)
Culture · Market
```

Activity example:

```text
Desert Camel Experience
Merzouga
★ 4.9 (245)
Adventure
250 DH
```

Trip activity example:

```text
09:00
Bahia Palace
Culture
★ 4.7 (850)
80 DH
```

Do not hide ratings only on detail screens.

## Navigation

Authenticated users use:

```text
Home
Trips
Recommendations
Profile
```

Public users can explore:

- Home
- Destinations
- Activities
- Places
- Activity details

Personal actions require authentication.

## Android Project Structure

Keep the structure simple and feature-oriented:

```text
app/src/main/java/com/moroccotrip/app/
├── auth/
├── home/
├── destinations/
├── activities/
├── trips/
├── recommendations/
├── expenses/
├── assistant/
├── profile/
├── favorites/
├── ratings/
├── data/
└── common/
```

Do not create unnecessary architecture layers.

## API

Example backend endpoints:

```text
POST /api/auth/register
POST /api/auth/login
POST /api/auth/refresh
POST /api/auth/logout

GET /api/places
GET /api/places/{id}

GET /api/activities
GET /api/activities/{id}

GET /api/trips
POST /api/trips
GET /api/trips/{id}
PUT /api/trips/{id}
DELETE /api/trips/{id}

GET /api/recommendations
POST /api/recommendations/generate

GET /api/expenses
POST /api/expenses
GET /api/expenses/summary
```

## Security

Never commit:

- Passwords
- API keys
- JWT secrets
- Private tokens
- Production credentials

Do not log access tokens or sensitive user information.

Keep API configuration centralized.

## Build Configuration

The project uses:

```text
Language: Java
Build configuration: Kotlin DSL
```

`build.gradle.kts` is only the Gradle configuration language. It does **not** mean that the Android application code must be Kotlin.

The application source code is Java.

## Git Workflow

Recommended branches:

```text
main
develop
feature/login
feature/register
feature/home
feature/destinations
feature/activities
feature/trips
feature/recommendations
feature/expenses
feature/assistant
feature/profile
```

Example commits:

```text
feat: add login screen
feat: add destinations list
feat: add trip details
feat: add activity ratings
fix: handle expired access token
```

## Before Pull Request

Check:

- Project builds successfully
- No Java compilation errors
- Main screens work
- API calls work
- Loading states work
- Error states work
- No secrets are committed
- UI follows the MoroccoTrip design system
- Java is used for application source code

## Project

**MoroccoTrip Android**

Native Android application built with Java.
