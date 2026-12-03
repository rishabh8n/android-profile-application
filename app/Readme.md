# Profile Page Application

## libs.version.toml
```toml
[versions]
agp = "9.4.1"
coreKtx = "1.19.1"
junit = "4.13.2"
junitVersion = "1.3.0"
espressoCore = "3.7.0"
lifecycleRuntimeKtx = "2.11.0"
activityCompose = "1.13.0"
kotlin = "2.2.10"
composeBom = "2026.02.01"
roomVersion = "2.8.5"

[libraries]
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
junit = { group = "junit", name = "junit", version.ref = "junit" }
androidx-junit = { group = "androidx.test.ext", name = "junit", version.ref = "junitVersion" }
androidx-espresso-core = { group = "androidx.test.espresso", name = "espresso-core", version.ref = "espressoCore" }
androidx-lifecycle-runtime-ktx = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycleRuntimeKtx" }
androidx-activity-compose = { group = "androidx.activity", name = "activity-compose", version.ref = "activityCompose" }
androidx-compose-bom = { group = "androidx.compose", name = "compose-bom", version.ref = "composeBom" }
androidx-compose-ui = { group = "androidx.compose.ui", name = "ui" }
androidx-compose-ui-graphics = { group = "androidx.compose.ui", name = "ui-graphics" }
androidx-compose-ui-tooling = { group = "androidx.compose.ui", name = "ui-tooling" }
androidx-compose-ui-tooling-preview = { group = "androidx.compose.ui", name = "ui-tooling-preview" }
androidx-compose-ui-test-manifest = { group = "androidx.compose.ui", name = "ui-test-manifest" }
androidx-compose-ui-test-junit4 = { group = "androidx.compose.ui", name = "ui-test-junit4" }
androidx-compose-material3 = { group = "androidx.compose.material3", name = "material3" }

androidx-room-compiler = { module = "androidx.room:room-compiler", version.ref = "roomVersion" }
androidx-room-ktx = { module = "androidx.room:room-ktx", version.ref = "roomVersion" }
androidx-room-runtime = { module = "androidx.room:room-runtime", version.ref = "roomVersion" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
kotlin-compose = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }

```

## build.gradle.kts [Project:Profile]
```kts
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    kotlin("jvm") version "2.2.0"
    kotlin("plugin.serialization") version "2.2.0"

    // KSP
    id("com.google.devtools.ksp") version "2.3.10" apply false
}
```

## build.gradle.kts [Module:app]
```kts
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("org.jetbrains.kotlin.plugin.serialization") version "2.2.0"
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.example.profile"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.profile"
        minSdk = 30
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

    implementation("androidx.navigation:navigation-compose:2.10.2")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.9.0")

    // Room Database (SQLite abstraction from TOML)
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)          // Flow & Coroutines support
    ksp(libs.androidx.room.compiler)                // KSP Code generator

    // ViewModel Compose Support
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.9.4")
}
```

## How to Change App Icon

### Method 1: Using Android Studio Image Asset Studio (Recommended)
1. **Open Project**: Open the project in **Android Studio**.
2. **Open Image Asset Tool**: In the Project Tool Window, right-click on `app` (or `app/src/main/res`) and select **New > Image Asset**.
3. **Configure Asset Studio**:
   - Set **Icon Type** to **Launcher Icons (Adaptive and Legacy)**.
   - Keep the **Name** as `ic_launcher` (or `ic_launcher_round`).
   - Under the **Foreground Layer** tab:
     - Set **Asset Type** to **Image** (or **Clip Art** / **Text**).
     - Click the folder icon next to **Path** and select your custom icon image (PNG, SVG, or Vector Drawable).
     - Adjust the **Resize / Scaling** slider to fit your logo safely inside the preview circle.
   - Under the **Background Layer** tab:
     - Set **Asset Type** to **Color** or **Image** to define your icon background color/pattern.
4. **Generate Assets**: Click **Next**, review the generated output files (under `mipmap-anydpi-v26`, `mipmap-hdpi`, `mipmap-mdpi`, `mipmap-xhdpi`, `mipmap-xxhdpi`, `mipmap-xxxhdpi`), and click **Finish**.
5. **Verify Manifest**: Ensure `AndroidManifest.xml` references the launcher icon in the `<application>` tag:
   ```xml
   <application
       android:icon="@mipmap/ic_launcher"
       android:roundIcon="@mipmap/ic_launcher_round"
       ... >
   ```

### Method 2: Manual Replacement
1. Prepare your custom PNG icons for all standard screen densities:
   - `mipmap-mdpi` (48x48 px)
   - `mipmap-hdpi` (72x72 px)
   - `mipmap-xhdpi` (96x96 px)
   - `mipmap-xxhdpi` (144x144 px)
   - `mipmap-xxxhdpi` (192x192 px)
2. Replace the existing `ic_launcher.png` and `ic_launcher_round.png` files inside `app/src/main/res/mipmap-<density>/`.
3. For Adaptive Icons (Android 8.0+ / API 26+), place adaptive vector definitions inside `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`.

---

## How to Build APK

### Method 1: Build Debug APK via Android Studio UI (Follow this one)
1. Open the project in **Android Studio**.
2. Click **Build** from the top menu bar.
3. Select **Build Bundle(s) / APK(s) > Build APK(s)**.
4. Wait for the Gradle build process to complete.
5. Once complete, click the **locate** link in the pop-up notification at the bottom right to open the folder containing `app-debug.apk` (located at `app/build/outputs/apk/debug/app-debug.apk`).

### Method 2: Build Signed Release APK via Android Studio UI
1. In Android Studio, select **Build > Generate Signed Bundle / APK...** from the top menu.
2. Select **APK** and click **Next**.
3. Provide Key Store credentials:
   - Select your existing Keystore path or click **Create new...** to generate a new key store file `.jks`.
   - Enter your **Key store password**, **Key alias**, and **Key password**.
4. Click **Next**.
5. Select the **release** build variant.
6. Check **V1 (JAR Signature)** and **V2 (Full APK Signature)** signatures.
7. Click **Create** / **Finish**. The signed release APK will be saved in `app/release/` or `app/build/outputs/apk/release/`.

### Method 3: Build APK using Command Line (Gradle Wrapper)

- **Build Debug APK:**
  ```bash
  # Windows (PowerShell or CMD):
  .\gradlew.bat app:assembleDebug

  # Linux / macOS:
  ./gradlew app:assembleDebug
  ```
  *Output path:* `app/build/outputs/apk/debug/app-debug.apk`

- **Build Release APK:**
  ```bash
  # Windows (PowerShell or CMD):
  .\gradlew.bat app:assembleRelease

  # Linux / macOS:
  ./gradlew app:assembleRelease
  ```
  *Output path:* `app/build/outputs/apk/release/app-release-unsigned.apk` (or signed APK if signing configs are configured in `build.gradle.kts`).

---

## How to Add Conditional Bottom Navigation

To add a **Bottom Navigation Bar** that only appears on specific pages (e.g., Home, User List, Resume) and is hidden on auth pages (e.g., Login, Register), follow this Jetpack Compose pattern using `Scaffold` and Material 3 `NavigationBar`.

### 1. Define Bottom Navigation Items
Define a data or sealed class for your bottom navigation items:

```kotlin
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.profile.navigation.NavRoutes

sealed class BottomNavItem(val route: String, val title: String, val icon: ImageVector) {
    object Home : BottomNavItem(NavRoutes.Home.route, "Home", Icons.Default.Home)
    object Resume : BottomNavItem(NavRoutes.DynamicResume.route, "Resume", Icons.Default.Person)
    object Users : BottomNavItem(NavRoutes.UserList.route, "Users", Icons.Default.List)
}
```

### 2. Create the Bottom Navigation Bar Composable
Create an `AppBottomBar` component that highlights the active tab and triggers navigation:

```kotlin
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun AppBottomBar(navController: NavController) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Resume,
        BottomNavItem.Users
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.title) },
                selected = currentRoute == item.route,
                onClick = {
                    if (currentRoute != item.route) {
                        navController.navigate(item.route) {
                            popUpTo(NavRoutes.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )
        }
    }
}
```

### 3. Wrap NavHost in a Scaffold with Conditional Visibility
In your root navigation composable (`AppNavGraph` or `MainActivity`), specify the set of routes where the bottom bar **should** appear, and render it conditionally inside `Scaffold(bottomBar = { ... })`:

```kotlin
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.profile.navigation.NavRoutes
import com.example.profile.user.UserViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    viewModel: UserViewModel
) {
    // 1. Define routes where Bottom Bar should be VISIBLE
    val bottomBarRoutes = setOf(
        NavRoutes.Home.route,
        NavRoutes.DynamicResume.route,
        NavRoutes.UserList.route
    )

    // 2. Observe the current active route
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // 3. Render Scaffold; bottomBar is shown ONLY if currentRoute is in bottomBarRoutes
    Scaffold(
        bottomBar = {
            if (currentRoute in bottomBarRoutes) {
                AppBottomBar(navController = navController)
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavRoutes.Login.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            // Login & Register screens automatically hide the bottom navigation bar!
            composable(NavRoutes.Login.route) {
                LoginScreen(viewModel = viewModel, ...)
            }
            composable(NavRoutes.Register.route) {
                RegisterScreen(viewModel = viewModel, ...)
            }
            // Screens with Bottom Navigation Bar visible:
            composable(NavRoutes.Home.route) {
                HomeScreen(viewModel = viewModel, ...)
            }
            composable(NavRoutes.DynamicResume.route) {
                DynamicResumeScreen(viewModel = viewModel, ...)
            }
            composable(NavRoutes.UserList.route) {
                UserListScreen(viewModel = viewModel, ...)
            }
            composable(NavRoutes.Counter.route) {
                CounterScreen(...)
            }
        }
    }
}
```
