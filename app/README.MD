## PERSONAL EVENT PLANNER APP - SIT305 4.1P

This task features a Personal Event Planner App that allows users
to manage upcoming events, trips and appointments. Events are stored
locally on the device using a Room database and persist after the app is closed.

### Author

Quinn Taylor
Student ID: 221278516

### Features
#### Create, Read, Update and Delete Events
- Add new events with a title, category, location and date/time.
- View all upcoming events sorted by date on the main screen.
- Edit existing events by tapping the Edit button.
- Delete events with a confirmation dialog.

#### Categories
- Work
- Social
- Travel
- Personal
- Other

#### Data Persistence
- Events are saved locally using the Room database.
- Data persists even after closing or restarting the app.

#### Navigation
- Bottom Navigation Bar to switch between Events list and Add Event screens.
- Jetpack Navigation Component with Fragments.

#### Validation
- Title and date fields cannot be empty.
- Past dates are blocked when creating new events.
- Toast messages confirm saves, updates and deletions.

### AI Declaration
This project was developed with the assistance of an LLM, Claude. It was used
to help set up the Room database files (Event.java, EventDao.java, EventDatabase.java)
and to understand the overall file structure of the project and why each file is needed.