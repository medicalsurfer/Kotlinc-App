 KotlinC Motivational App

Project Name: KotlinC Game – Motivational App
Platform: Android (Kotlin)
Emulator Tested: Small phone, API 36



Overview:

KotlinC App is a motivational mobile application built using Kotlin. It aims to inspire users through carefully curated quotes across three main categories: Life, Love, and Success. The app features a clean, modern design with intuitive navigation and input validation, making it user-friendly for all ages.



Design & Theme:
•	Primary Background Color: Dark (for login/signup and main screens)
•	Secondary Color: Violet (buttons, highlights, and category cards)
•	UI Features:
•	Rounded buttons for categories
•	Modern card-like fragments for quotes
•	Bottom navigation bar for smooth fragment switching
•	Splash screen for a professional launch experience



Features:
1.	Splash Screen
•	Displays app logo on launch
•	Smooth transition to login screen
2.	Authentication
•	Login Screen: Validates fields are not empty
•	Signup Screen:
•	Password must be at least 8 characters
•	Phone number must be at least 9 digits
•	Email must include @gmail.com
3.	Home Activity
•	Uses BottomNavigationView to navigate between fragments
•	Contains HomeFragment (categories) and quote fragments
4.	Motivational Categories
•	Life, Love, and Success
•	Each category displays 10–15 motivational quotes in a scrollable fragment
5.	Interactive Buttons
•	Optional React / Favorite / Share buttons per quote (with emoji)
•	Count reacts live when tapped
6.	Modern UI & UX
•	Consistent color scheme
•	Rounded cards and buttons
•	Smooth navigation between fragments



Technologies & Libraries:
•	Language: Kotlin
•	IDE: Android Studio
•	Minimum SDK: API 36 (tested on small phone emulator)
•	Libraries:
•	Material Components (com.google.android.material:material) for BottomNavigationView
•	AndroidX Fragment & AppCompat libraries


Project structure:

kotlinc-game/                 ← PROJECT ROOT
├── README.md                 ← GitHub README with screenshots, features, instructions
├── screenshots/              ← Folder for all images
│   ├── splash.png
│   ├── login.png
│   ├── signup.png
│   ├── home.png
│   ├── life_quotes.png
│   ├── love_quotes.png
│   └── success_quotes.png
├── build.gradle
├── settings.gradle
├── gradle.properties
│
└── app/                      ← App module
├── build.gradle
├── src/
│   └── main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/kotlinc/
│       │   ├── activities/
│       │   │   ├── SplashActivity.kt
│       │   │   ├── LoginActivity.kt
│       │   │   ├── SignupActivity.kt
│       │   │   └── HomeActivity.kt
│       │   └── fragments/
│       │       ├── HomeFragment.kt
│       │       ├── LifeFragment.kt
│       │       ├── LoveFragment.kt
│       │       └── SuccessFragment.kt
│       └── res/
│           ├── layout/
│           │   ├── activity_splash.xml
│           │   ├── activity_login.xml
│           │   ├── activity_signup.xml
│           │   ├── activity_home.xml
│           │   ├── fragment_home.xml
│           │   ├── fragment_life.xml
│           │   ├── fragment_love.xml
│           │   └── fragment_success.xml
│           ├── drawable/
│           │   └── (icons, backgrounds, etc.)
│           ├── menu/
│           │   └── bottom_nav_menu.xml
│           └── values/
│               ├── colors.xml
│               ├── strings.xml
│               └── styles.xml

How to Run:
1.	Clone the repository:
⸻git clone https://github.com/medicalsurfer/kotlinc-game.git
2.  Open in Android Studio
3.	Build & Run on emulator or physical device (minimum API 36)
4.	Enjoy the motivational quotes app!

Notes:
•	All fields in Login/Signup are not validated for empty values and proper format
•	Navigation uses Fragments for smooth user experience
•	Colors and theme chosen to provide modern and professional UI
 
How to View Screenshots
All app screenshots are included in the repository inside the screenshots folder at the project root. You can view them in two ways:

On GitHub (Recommended):
1.	Open the repository in a web browser.
2.	Scroll down to the README section.
3.	All screenshots should display automatically inline.
4.	Alternatively, open the screenshots folder directly in GitHub to view each image individually.

Locally on Your Computer
1.	Navigate to the screenshots folder at the project root of the cloned repository.
2.	Open any image using your default image viewer.
3.	If you want to see them in the README style, open README.md in a Markdown viewer (VS Code, GitHub Desktop, or any Markdown preview tool).

⚠️ Make sure the screenshots are not inside app/src/ or res/ — they must be in the project root for GitHub to display them properly.

Screenshots:
1: Splash activity:  ![splash activity.png](Screenshots/splash%20activity.png)
2: Login activity:   ![login activity.png](Screenshots/login%20activity.png)
3: Sign up activity: ![sign up.png](Screenshots/sign%20up.png)
4: Home activity:    ![home activity.png](Screenshots/home%20activity.png)
5: Life fragment:    ![life fragment.png](Screenshots/life%20fragment.png)
6: Love fragment:    ![love fragment.png](Screenshots/love%20fragment.png)
7: Success fragment: ![success.png](Screenshots/success.png)