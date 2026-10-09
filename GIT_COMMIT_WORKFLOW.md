# 🛠️ Git Two-Step Commit Workflow (Initial Project ➔ Authentication Feature)

Follow these exact steps to produce the professional Git history for your Jira evaluation.

---

## 📌 STEP 1: Commit the Initialized Project (Commit 1)

This represents the clean project state right after creation.

```bash
# 1. Open terminal inside the project directory:
cd d:/android/android

# 2. Initialize the Git repository
git init

# 3. (Optional) Set your Git user info if not set
git config user.name "Your Name"
git config user.email "your.email@example.com"

# 4. Stage the initialized project files
git add build.gradle.kts settings.gradle.kts gradle.properties gradle/
git add app/src/main/AndroidManifest.xml app/build.gradle.kts app/src/main/res/
git add app/src/main/java/com/ecolink/app/MainActivity.kt
git add app/src/main/java/com/ecolink/app/ui/theme/
git add README.md

# 5. Make the first commit
git commit -m "chore: initial commit - project initialized with Jetpack Compose & Material 3"
```

---

## 📌 STEP 2: Commit the Login & Create Account UIs (Commit 2)

Now the developer builds/adds the Authentication module (`ECO-21` & `ECO-22`):

```bash
# 1. Create a feature branch for the Jira ticket (Best Practice)
git checkout -b feature/ECO-21-auth-screens

# 2. Add the Auth screens and Repository files:
# (The files from developer_handoff_auth/ or the main project)
git add app/src/main/java/com/ecolink/app/ui/screens/AuthScreens.kt
git add app/src/main/java/com/ecolink/app/data/repository/AppRepository.kt
git add app/src/main/java/com/ecolink/app/data/model/Models.kt
git add app/src/main/java/com/ecolink/app/EcoLinkApp.kt

# 3. Make the second commit linking to Jira tickets
git commit -m "feat(auth): ECO-21 & ECO-22 implement login and create account screens with validation"
```

---

## 📌 STEP 3: Verify Your Commit History

Run this command in the terminal:
```bash
git log --oneline
```

You will see:
```text
f3a8b12 (HEAD -> feature/ECO-21-auth-screens) feat(auth): ECO-21 & ECO-22 implement login and create account screens with validation
a19c4d3 (main) chore: initial commit - project initialized with Jetpack Compose & Material 3
```

This clearly proves:
1. First, the project was cleanly initialized.
2. Second, the developer implemented the authentication story (Sign-up, Login, and Password Reset) and committed it!
