# AGENTS.md - MoroccoTrip Android

## Project

MoroccoTrip Android is the native Android application for the MoroccoTrip tourism platform.

The mobile application is written in **Java**.

## Technology Rules

Use:

- Java
  - Android Native
- Android Studio
- Material 3
- Gradle Kotlin DSL
- REST
- JSON

Package:

```text
com.moroccotrip.app
```

### Important

The application source code must be **Java**.

Do not convert the project to Kotlin.

`build.gradle.kts` is allowed because it is the Gradle build configuration format. It does not change the application language.

## Main Goal

Keep the Android project:

- Simple
- Readable
- Maintainable
- Easy for the team to understand
- Consistent with the Figma design

Do not introduce complex architecture unless there is a real need.

## Project Structure

Use a simple feature-oriented structure:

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

Keep packages related to real application features.

Avoid creating empty or unnecessary layers.

## UI Design System

The Android UI must follow the MoroccoTrip visual identity.

### Colors

```text
Primary Deep Blue
#163A5F

Primary Light
#E8F1F8

Morocco Terracotta
#D97745

Background
#F7F8FA

Surface
#FFFFFF

Main Text
#17202A

Secondary Text
#667085

Success
#2E8B68

Border
#E5E7EB

Rating Star
#F9B72A

Error
#D64545
```

### Color Usage

Use `#163A5F` for:

- Primary buttons
- Active navigation
- Important actions
- Main interactive elements

Use `#E8F1F8` for:

- Selected backgrounds
- Soft information areas
- Secondary highlighted sections

Use `#D97745` for:

- Morocco-inspired accents
- Important secondary highlights
- Special CTA accents when appropriate

Use `#F7F8FA` for:

- Main screen backgrounds

Use `#FFFFFF` for:

- Cards
- Input surfaces
- Bottom sheets

Use `#F9B72A` only for:

- Rating stars
- Rating-related highlights

Use `#D64545` for:

- Errors
- Destructive actions

Do not use all colors on every screen.

## Spacing

Use:

```text
4dp
8dp
12dp
16dp
20dp
24dp
32dp
```

Default horizontal screen padding:

```text
24dp
```

Minimum touch target:

```text
44dp × 44dp
```

## Components

Create reusable components for:

- Primary button
- Secondary button
- Search bar
- Place card
- Activity card
- Trip card
- Recommendation card
- Rating component
- Bottom navigation
- Top app bar
- Snackbar
- Empty state
- Loading state
- Error state

Avoid manually recreating the same UI pattern on every screen.

## Cards

### Place Card

Must support:

```text
Image
Name
City
Category
Rating
Review count
Favorite
```

### Activity Card

Must support:

```text
Image
Name
Location
Category
Rating
Review count
Price
Favorite
```

### Recommendation Card

Must support:

```text
Image
Name
Public rating
AI match score
Reason
Price
Add to Trip
```

### Trip Activity Card

Must support:

```text
Time
Name
Category
Rating
Review count
Price
Location
```

## Ratings

Ratings are a core part of the UI.

Show ratings in:

- Home
- Destinations
- Activities
- Search results
- Recommendations
- Place details
- Activity details
- Trip activity lists
- Favorites

Example:

```text
★ 4.8 (328)
```

Public rating means ratings from users.

AI match means personalization.

Example:

```text
★ 4.8 (328)
AI Match 92%
```

Never present the AI match score as if it were a public rating.

## Navigation

Authenticated bottom navigation:

```text
Home
Trips
Recommendations
Profile
```

Keep navigation consistent.

Do not add unnecessary bottom navigation items.

## API Communication

The Android application communicates with:

```text
moroccotrip-core
```

Architecture:

```text
Android
   |
   | REST / JSON
   v
Spring Boot Core
   |
   | HTTP / JSON
   v
Flask Intelligence
```

Android should not access MongoDB directly.

Android should normally not call Flask directly.

## Security

Never commit:

- API keys
- Passwords
- JWT secrets
- Access tokens
- Refresh tokens
- Production credentials

Do not log sensitive authentication data.

Keep API URLs/configuration centralized.

## Java Rules

Use modern, readable Java.

Prefer:

- Small classes
- Small methods
- Clear names
- Reusable components
- Null-safe handling
- Proper resource management

Avoid:

- Giant Activities
- Huge methods
- Duplicated UI code
- Unnecessary abstractions
- Unnecessary design patterns

Do not introduce Kotlin files unless the team explicitly decides to migrate.

## Figma

The Android implementation should follow the MoroccoTrip Figma design.

Preserve:

- Color system
- Spacing
- Card hierarchy
- Rating placement
- Navigation
- Screen hierarchy

If a Figma component is reused, implement it as a reusable Android component where practical.

## Error / Loading / Empty States

Every API-driven screen should consider:

```text
Loading
Success
Empty
Error
```

Example error:

```text
Something went wrong.
Please try again.
```

Example empty state:

```text
You don't have any trips yet.
Create your first trip.
```

## Git Workflow

Branches:

```text
main
develop
feature/<feature-name>
fix/<issue-name>
```

Examples:

```text
feature/login
feature/destinations
feature/trips
feature/ratings
```

Commit examples:

```text
feat: add destinations screen
feat: display activity ratings
fix: handle API error state
```

## Before Pull Request

Verify:

- Java source compiles
- Application builds
- No unnecessary Kotlin source files
- UI matches Figma
- API calls work
- Authentication works
- Loading/error states work
- No secrets are committed
- No unnecessary dependencies were added
