# ComposeAssessment - Android Technical Assessment

A modern Android application built with Jetpack Compose, following MVVM architecture and best practices for network handling, state management, and hardware integration.

## 🚀 Architecture: MVVM (Model-View-ViewModel)

This project strictly adheres to the **MVVM** design pattern, which decouples the UI (View) from the business logic (ViewModel) and data (Model).

-   **Model**: Represented by `Product.kt`. It defines the data structure and uses GSON annotations for mapping API responses.
-   **View**: Built entirely using **Jetpack Compose**. The UI is "reactive," meaning it automatically updates whenever the state in the ViewModel changes.
-   **ViewModel**: `ProductViewModel.kt` acts as the bridge. It handles the business logic (fetching data, managing cart count) and exposes the UI state using Compose `State` variables (`mutableStateOf`).

### Why MVVM?
-   **Separation of Concerns**: UI code is clean and focused only on display.
-   **Testability**: Business logic in the ViewModel can be unit tested without the Android framework.
-   **Lifecycle Awareness**: The ViewModel survives configuration changes (like screen rotation).

---

## 🌐 Network Layer: Retrofit

We use **Retrofit** for network operations, integrated with **Coroutines** for asynchronous execution.

-   **API Endpoint**: Fetches product data from `https://api.npoint.io/866592d4df655060f42c`.
-   **Suspend Functions**: Network calls are defined as `suspend` functions in `ApiService.kt`, ensuring they don't block the Main Thread (keeping the UI smooth).
-   **Error Handling**: A `try-catch` block in the ViewModel captures network failures (like no internet) and toggles a `showErrorPage` state, which triggers the `ErrorOverlay` UI component.

---

## 🎨 UI Components & Screens

### 1. Product List Screen
-   **LazyColumn**: Used for efficient rendering of the product list.
-   **Coil**: Used for asynchronous image loading with memory caching.
-   **BadgedBox**: Displays the dynamic cart count on top of the shopping cart icon.

### 2. Product Detail Screen
-   **Stateful UI**: Uses a `remember` variable for the local "Favorite" toggle.
-   **Global State Update**: Clicking "Favorite" updates the `cartCount` in the shared `ProductViewModel`, which is reflected back on the List screen.
-   **Rating Component**: A custom styled `Surface` and `Row` to show the product rating with a star icon.

### 3. Profile Screen
-   **Camera Integration**: Uses `ActivityResultContracts.TakePicturePreview()` for a modern way to request hardware access.
-   **Persistence**: Saves the captured image path into `SharedPreferences` to ensure the profile picture persists across app restarts.
-   **Material3 ListItem**: Used for a consistent and clean settings menu layout.

---

## 🧠 Understanding Jetpack Compose

How Compose works in this project:

1.  **Declarative UI**: Instead of modifying XML views (imperative), we describe *what* the UI should look like for a given state. If the `cartCount` changes, Compose re-executes the functions (recomposition) to show the new value.
2.  **State Management**: We use `remember` for local UI state (like the heart icon toggle) and `ViewModel` for global state (the product list and cart).
3.  **Composables**: Every UI element is a function annotated with `@Composable`. This makes the UI highly modular and reusable.
4.  **Scaffold**: A layout structure that provides slots for the Top Bar, Bottom Bar, and content, ensuring standard Material Design spacing.
5.  **Navigation**: We use `navigation-compose` to handle screen transitions using a `NavHost`, passing data between screens via URL-like routes (e.g., `details/{productId}`).
