# S4648132 Assignment 2

This is an Android application developed for an assignment, demonstrating a client-server architecture. The app features user authentication, a dynamic dashboard fetched from a remote API, and a details screen.

## Features

- **User Login**: Authenticates the user against a remote API.
- **Dynamic Dashboard**: Fetches and displays a list of entities from the server after a successful login.
- **Details View**: Shows detailed information about a selected entity.
- **Modern Android Stack**: Built with Kotlin, Jetpack Compose, Hilt, and other modern libraries.

---

## Technical Requirements & Implementation

- **Dependency Injection**: Implemented using **Hilt** to manage dependencies and promote a clean, scalable architecture. The `AppModule` provides the `ApiService` instance used throughout the app.
- **Clean Code**: The project is organized into `data`, `di`, `ui`, and `theme` packages to separate concerns and improve maintainability. ViewModels are used to separate UI logic from business logic.
- **Unit Tests**: Critical components like the `LoginViewModel` and `DashboardViewModel` are unit-tested to ensure their logic is correct. Mockito is used for mocking dependencies.
- **Version Control**: This project is intended to be used with Git, and a `.gitignore` file has been provided to exclude unnecessary files from the repository.

---

## API Details

The application communicates with a remote API for authentication and data fetching.

- **Base URL**: `https://nit3213api.onrender.com/`

### Login Endpoint
- **URL**: `/sydney/auth`
- **Method**: `POST`
- **Credentials**:
  - **Username**: `Alisha`
  - **Password**: `4648132`

### Dashboard Endpoint
- **URL**: `/dashboard/{keypass}`
- **Method**: `GET`
- **Note**: The `keypass` is received upon a successful login.

---

## How to Build and Run

To build and run the application, follow these steps:

1.  **Clone the Repository**:
    ```bash
    git clone <your-repository-url>
    ```

2.  **Open in Android Studio**:
    - Launch Android Studio.
    - Select **File** > **Open**, and navigate to the cloned project directory.

3.  **Sync Gradle Dependencies**:
    - Android Studio will automatically start syncing the project's dependencies with Gradle. Wait for this process to complete.

4.  **Run the Application**:
    - Ensure you have an Android device connected or an Android emulator running.
    - Click the **Run 'app'** button (the green play icon) in the toolbar.

The application will now build, install, and launch on your selected device or emulator. The login screen will appear with the credentials pre-filled.
