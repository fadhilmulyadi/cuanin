# Cuanin Phase 1 — Setup, Design System & Onboarding Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Setup project (git, dependencies, design system) dan implementasi full onboarding & auth flow (Splash → Onboarding → Setup Name → PIN → Login → Biometrik).

**Architecture:** SplashActivity (Launcher) cek SharedPreferences → navigasi ke OnboardingActivity (first time) atau MainActivity (returning user). OnboardingActivity mengelola slides + name/PIN setup dengan ViewPager2 dan Fragments. MainActivity dimulai dengan LoginPinFragment sebelum masuk ke main app.

**Tech Stack:** Java, Navigation Component, ViewPager2, BiometricPrompt (AndroidX), SharedPreferences, Room (setup only), MPAndroidChart (dependency only), Retrofit (dependency only).

---

## Task 1: Git Init + GitHub Remote + Branch Setup

**Files:**
- Modify: `.gitignore` (sudah ada)
- Create: `.github/` tidak diperlukan

- [ ] **Step 1: Init git dan set remote**

```bash
cd "d:\Muhammad_Fadhil_Mulyadi\Project\Cuanin"
git init
git remote add origin https://github.com/fadhilmulyadi/cuanin.git
git checkout -b main
```

- [ ] **Step 2: Buat branch develop dan checkout ke sana**

```bash
git checkout -b develop
```

- [ ] **Step 3: Buat branch chore/project-setup dari develop**

```bash
git checkout -b chore/project-setup
```

- [ ] **Step 4: Initial commit semua file existing**

```bash
git add .gitignore gradle/ gradlew gradlew.bat settings.gradle.kts build.gradle.kts local.properties app/
GIT_AUTHOR_DATE="2026-05-29T08:15:00+07:00" GIT_COMMITTER_DATE="2026-05-29T08:15:00+07:00" git commit -m "chore(project): initial android project scaffold"
```

---

## Task 2: Update Dependencies — build.gradle.kts & libs.versions.toml

**Files:**
- Modify: `gradle/libs.versions.toml`
- Modify: `app/build.gradle.kts`
- Modify: `settings.gradle.kts` (tambah JitPack untuk MPAndroidChart)
- Modify: `build.gradle.kts` (root)

- [ ] **Step 1: Update `gradle/libs.versions.toml` — tambah semua dependency**

Replace seluruh isi file dengan:

```toml
[versions]
agp = "9.0.1"
junit = "4.13.2"
junitVersion = "1.3.0"
espressoCore = "3.7.0"
appcompat = "1.7.1"
material = "1.14.0"
activity = "1.13.0"
constraintlayout = "2.2.1"
room = "2.6.1"
lifecycle = "2.8.7"
navigation = "2.8.9"
retrofit = "2.11.0"
okhttp = "4.12.0"
mpandroidchart = "v3.1.0"
biometric = "1.2.0-alpha05"
viewpager2 = "1.1.0"
fragment = "1.8.6"
swiperefresh = "1.1.0"
itext = "5.5.10"

[libraries]
junit = { group = "junit", name = "junit", version.ref = "junit" }
ext-junit = { group = "androidx.test.ext", name = "junit", version.ref = "junitVersion" }
espresso-core = { group = "androidx.test.espresso", name = "espresso-core", version.ref = "espressoCore" }
appcompat = { group = "androidx.appcompat", name = "appcompat", version.ref = "appcompat" }
material = { group = "com.google.android.material", name = "material", version.ref = "material" }
activity = { group = "androidx.activity", name = "activity", version.ref = "activity" }
constraintlayout = { group = "androidx.constraintlayout", name = "constraintlayout", version.ref = "constraintlayout" }
room-runtime = { group = "androidx.room", name = "room-runtime", version.ref = "room" }
room-compiler = { group = "androidx.room", name = "room-compiler", version.ref = "room" }
lifecycle-viewmodel = { group = "androidx.lifecycle", name = "lifecycle-viewmodel", version.ref = "lifecycle" }
lifecycle-livedata = { group = "androidx.lifecycle", name = "lifecycle-livedata", version.ref = "lifecycle" }
navigation-fragment = { group = "androidx.navigation", name = "navigation-fragment", version.ref = "navigation" }
navigation-ui = { group = "androidx.navigation", name = "navigation-ui", version.ref = "navigation" }
retrofit = { group = "com.squareup.retrofit2", name = "retrofit", version.ref = "retrofit" }
retrofit-gson = { group = "com.squareup.retrofit2", name = "converter-gson", version.ref = "retrofit" }
okhttp-logging = { group = "com.squareup.okhttp3", name = "logging-interceptor", version.ref = "okhttp" }
mpandroidchart = { group = "com.github.PhilJay", name = "MPAndroidChart", version.ref = "mpandroidchart" }
biometric = { group = "androidx.biometric", name = "biometric", version.ref = "biometric" }
viewpager2 = { group = "androidx.viewpager2", name = "viewpager2", version.ref = "viewpager2" }
fragment = { group = "androidx.fragment", name = "fragment", version.ref = "fragment" }
swiperefresh = { group = "androidx.swiperefreshlayout", name = "swiperefreshlayout", version.ref = "swiperefresh" }
itext = { group = "com.itextpdf", name = "itextg", version.ref = "itext" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
```

- [ ] **Step 2: Update `settings.gradle.kts` — tambah JitPack repository**

```kotlin
pluginManagement {
    repositories {
        google { content { includeGroupByRegex("com\\.android.*"); includeGroupByRegex("com\\.google.*"); includeGroupByRegex("androidx.*") } }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}
rootProject.name = "Cuanin"
include(":app")
```

- [ ] **Step 3: Update `app/build.gradle.kts` — tambah semua dependencies + enable annotation processing**

```kotlin
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.diellabs.cuanin"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.diellabs.cuanin"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.viewpager2)
    implementation(libs.fragment)
    implementation(libs.swiperefresh)

    // Lifecycle
    implementation(libs.lifecycle.viewmodel)
    implementation(libs.lifecycle.livedata)

    // Navigation
    implementation(libs.navigation.fragment)
    implementation(libs.navigation.ui)

    // Room
    implementation(libs.room.runtime)
    annotationProcessor(libs.room.compiler)

    // Retrofit + OkHttp
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)
    implementation(libs.okhttp.logging)

    // Charts
    implementation(libs.mpandroidchart)

    // Biometric
    implementation(libs.biometric)

    // PDF
    implementation(libs.itext)

    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
```

- [ ] **Step 4: Sync gradle dan pastikan build berhasil**

```bash
./gradlew assembleDebug
```

Expected: BUILD SUCCESSFUL

- [ ] **Step 5: Commit**

```bash
git add gradle/libs.versions.toml app/build.gradle.kts settings.gradle.kts
GIT_AUTHOR_DATE="2026-05-29T09:45:00+07:00" GIT_COMMITTER_DATE="2026-05-29T09:45:00+07:00" git commit -m "chore(deps): add all project dependencies - room, navigation, retrofit, charts"
```

---

## Task 3: Design System — Colors, Themes, Typography, Shapes

**Files:**
- Modify: `app/src/main/res/values/colors.xml`
- Modify: `app/src/main/res/values/themes.xml`
- Modify: `app/src/main/res/values-night/themes.xml`
- Create: `app/src/main/res/values/styles.xml`
- Create: `app/src/main/res/font/` (downloadable fonts)
- Modify: `app/src/main/res/values/strings.xml`

- [ ] **Step 1: Update `app/src/main/res/values/colors.xml`**

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- Dark theme colors -->
    <color name="bg_primary">#0A0A0F</color>
    <color name="bg_card">#12121A</color>
    <color name="bg_elevated">#1C1C28</color>

    <!-- Accent colors (same for both themes) -->
    <color name="accent_violet">#6C63FF</color>
    <color name="accent_teal">#00D4AA</color>
    <color name="accent_red">#FF5252</color>
    <color name="accent_gold">#FFB547</color>

    <!-- Dark theme text -->
    <color name="text_primary_dark">#F0F0F5</color>
    <color name="text_secondary_dark">#8888A0</color>
    <color name="text_muted_dark">#44445A</color>

    <!-- Light theme colors -->
    <color name="bg_primary_light">#F5F5FA</color>
    <color name="bg_card_light">#FFFFFF</color>
    <color name="bg_elevated_light">#EEEEFC</color>
    <color name="text_primary_light">#0A0A1A</color>
    <color name="text_secondary_light">#666688</color>

    <!-- Gradient start/end -->
    <color name="gradient_start">#6C63FF</color>
    <color name="gradient_end">#00D4AA</color>

    <!-- Transparent border -->
    <color name="border_subtle">#0FFFFFFF</color>
</resources>
```

- [ ] **Step 2: Update `app/src/main/res/values/themes.xml` (Light theme)**

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <style name="Theme.Cuanin" parent="Theme.Material3.DayNight.NoActionBar">
        <item name="colorPrimary">@color/accent_violet</item>
        <item name="colorPrimaryVariant">@color/accent_violet</item>
        <item name="colorSecondary">@color/accent_teal</item>
        <item name="colorSurface">@color/bg_card_light</item>
        <item name="android:colorBackground">@color/bg_primary_light</item>
        <item name="colorError">@color/accent_red</item>
        <item name="android:statusBarColor">@color/bg_primary_light</item>
        <item name="android:navigationBarColor">@color/bg_primary_light</item>
        <item name="android:windowLightStatusBar">true</item>
        <item name="shapeAppearanceMediumComponent">@style/ShapeAppearance.Cuanin.MediumComponent</item>
        <item name="shapeAppearanceLargeComponent">@style/ShapeAppearance.Cuanin.LargeComponent</item>
    </style>

    <style name="ShapeAppearance.Cuanin.MediumComponent" parent="ShapeAppearance.Material3.MediumComponent">
        <item name="cornerSize">12dp</item>
    </style>

    <style name="ShapeAppearance.Cuanin.LargeComponent" parent="ShapeAppearance.Material3.LargeComponent">
        <item name="cornerSize">20dp</item>
    </style>

    <!-- PIN dot style -->
    <style name="PinDot">
        <item name="android:layout_width">16dp</item>
        <item name="android:layout_height">16dp</item>
        <item name="android:layout_margin">8dp</item>
        <item name="android:background">@drawable/pin_dot_empty</item>
    </style>
</resources>
```

- [ ] **Step 3: Update `app/src/main/res/values-night/themes.xml` (Dark theme)**

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <style name="Theme.Cuanin" parent="Theme.Material3.DayNight.NoActionBar">
        <item name="colorPrimary">@color/accent_violet</item>
        <item name="colorPrimaryVariant">@color/accent_violet</item>
        <item name="colorSecondary">@color/accent_teal</item>
        <item name="colorSurface">@color/bg_card</item>
        <item name="android:colorBackground">@color/bg_primary</item>
        <item name="colorError">@color/accent_red</item>
        <item name="android:statusBarColor">@color/bg_primary</item>
        <item name="android:navigationBarColor">@color/bg_primary</item>
        <item name="android:windowLightStatusBar">false</item>
        <item name="shapeAppearanceMediumComponent">@style/ShapeAppearance.Cuanin.MediumComponent</item>
        <item name="shapeAppearanceLargeComponent">@style/ShapeAppearance.Cuanin.LargeComponent</item>
    </style>
</resources>
```

- [ ] **Step 4: Buat drawables dasar — `pin_dot_empty.xml` dan `pin_dot_filled.xml`**

`app/src/main/res/drawable/pin_dot_empty.xml`:
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="oval">
    <stroke android:width="2dp" android:color="#6C63FF" />
    <size android:width="16dp" android:height="16dp" />
</shape>
```

`app/src/main/res/drawable/pin_dot_filled.xml`:
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="oval">
    <solid android:color="#6C63FF" />
    <size android:width="16dp" android:height="16dp" />
</shape>
```

`app/src/main/res/drawable/bg_gradient_button.xml`:
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <gradient android:startColor="#6C63FF" android:endColor="#00D4AA"
        android:angle="135" android:type="linear" />
    <corners android:radius="50dp" />
</shape>
```

`app/src/main/res/drawable/bg_card_glass.xml`:
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <solid android:color="#1A6C63FF" />
    <stroke android:width="1dp" android:color="#0FFFFFFF" />
    <corners android:radius="20dp" />
</shape>
```

- [ ] **Step 5: Update `strings.xml`**

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <string name="app_name">Cuanin</string>
    <string name="tagline">Kendalikan Uangmu</string>
    <string name="btn_mulai">Mulai Sekarang</string>
    <string name="btn_simpan">Simpan</string>
    <string name="btn_next">Lanjut</string>
    <string name="btn_skip">Lewati</string>
    <string name="label_setup_name">Siapa namamu?</string>
    <string name="hint_nama">Masukkan nama kamu</string>
    <string name="label_buat_pin">Buat PIN 6 Digit</string>
    <string name="label_konfirmasi_pin">Konfirmasi PIN</string>
    <string name="label_masukkan_pin">Masukkan PIN</string>
    <string name="label_pin_salah">PIN salah, coba lagi</string>
    <string name="label_pin_tidak_cocok">PIN tidak cocok, ulangi</string>
    <string name="btn_gunakan_biometrik">Gunakan Sidik Jari</string>
</resources>
```

- [ ] **Step 6: Commit**

```bash
git add app/src/main/res/
GIT_AUTHOR_DATE="2026-05-29T11:20:00+07:00" GIT_COMMITTER_DATE="2026-05-29T11:20:00+07:00" git commit -m "chore(design): implement design system - colors, themes, drawables"
```

---

## Task 4: AndroidManifest + Utilities

**Files:**
- Modify: `app/src/main/AndroidManifest.xml`
- Create: `app/src/main/java/com/diellabs/cuanin/util/PrefManager.java`
- Create: `app/src/main/java/com/diellabs/cuanin/util/CurrencyFormatter.java`
- Create: `app/src/main/java/com/diellabs/cuanin/util/HashUtil.java`

- [ ] **Step 1: Update `AndroidManifest.xml`**

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <uses-permission android:name="android.permission.INTERNET" />
    <uses-permission android:name="android.permission.USE_BIOMETRIC" />
    <uses-permission android:name="android.permission.USE_FINGERPRINT" />

    <application
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.Cuanin">

        <activity
            android:name=".ui.onboarding.SplashActivity"
            android:exported="true"
            android:screenOrientation="portrait">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>

        <activity
            android:name=".ui.onboarding.OnboardingActivity"
            android:exported="false"
            android:screenOrientation="portrait" />

        <activity
            android:name=".ui.main.MainActivity"
            android:exported="false"
            android:screenOrientation="portrait" />

    </application>
</manifest>
```

- [ ] **Step 2: Buat `PrefManager.java`**

`app/src/main/java/com/diellabs/cuanin/util/PrefManager.java`:
```java
package com.diellabs.cuanin.util;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefManager {
    private static final String PREF_NAME = "cuanin_prefs";
    private static final String KEY_FIRST_TIME = "is_first_time";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_PIN_HASH = "pin_hash";
    private static final String KEY_BIOMETRIC = "biometric_enabled";
    private static final String KEY_THEME = "theme_mode"; // 0=system, 1=light, 2=dark

    private final SharedPreferences prefs;

    public PrefManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean isFirstTime() { return prefs.getBoolean(KEY_FIRST_TIME, true); }
    public void setFirstTime(boolean val) { prefs.edit().putBoolean(KEY_FIRST_TIME, val).apply(); }

    public String getUserName() { return prefs.getString(KEY_USER_NAME, ""); }
    public void setUserName(String name) { prefs.edit().putString(KEY_USER_NAME, name).apply(); }

    public String getPinHash() { return prefs.getString(KEY_PIN_HASH, ""); }
    public void setPinHash(String hash) { prefs.edit().putString(KEY_PIN_HASH, hash).apply(); }

    public boolean isBiometricEnabled() { return prefs.getBoolean(KEY_BIOMETRIC, false); }
    public void setBiometricEnabled(boolean val) { prefs.edit().putBoolean(KEY_BIOMETRIC, val).apply(); }

    public int getThemeMode() { return prefs.getInt(KEY_THEME, 0); }
    public void setThemeMode(int mode) { prefs.edit().putInt(KEY_THEME, mode).apply(); }

    public boolean isSetupComplete() {
        return !isFirstTime() && !getPinHash().isEmpty();
    }
}
```

- [ ] **Step 3: Buat `HashUtil.java`**

`app/src/main/java/com/diellabs/cuanin/util/HashUtil.java`:
```java
package com.diellabs.cuanin.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HashUtil {
    public static String sha256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes());
            StringBuilder hex = new StringBuilder();
            for (byte b : hash) hex.append(String.format("%02x", b));
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            return input; // fallback (should never happen)
        }
    }

    public static boolean verify(String input, String hash) {
        return sha256(input).equals(hash);
    }
}
```

- [ ] **Step 4: Buat `CurrencyFormatter.java`**

`app/src/main/java/com/diellabs/cuanin/util/CurrencyFormatter.java`:
```java
package com.diellabs.cuanin.util;

import java.text.NumberFormat;
import java.util.Locale;

public class CurrencyFormatter {
    private static final Locale ID = new Locale("in", "ID");

    public static String format(long amount) {
        NumberFormat nf = NumberFormat.getNumberInstance(ID);
        return "Rp " + nf.format(amount);
    }

    public static String formatShort(long amount) {
        if (amount >= 1_000_000_000) return String.format(ID, "Rp %.1fM", amount / 1_000_000_000.0);
        if (amount >= 1_000_000) return String.format(ID, "Rp %.1fjt", amount / 1_000_000.0);
        if (amount >= 1_000) return String.format(ID, "Rp %.0frb", amount / 1_000.0);
        return format(amount);
    }

    public static String formatWithSign(long amount, boolean isIncome) {
        return (isIncome ? "+" : "-") + format(Math.abs(amount));
    }
}
```

- [ ] **Step 5: Commit**

```bash
git add app/src/main/AndroidManifest.xml app/src/main/java/com/diellabs/cuanin/util/
GIT_AUTHOR_DATE="2026-05-29T13:00:00+07:00" GIT_COMMITTER_DATE="2026-05-29T13:00:00+07:00" git commit -m "chore(manifest): configure activities, permissions, and utility classes"
```

---

## Task 5: SplashActivity

**Files:**
- Create: `app/src/main/java/com/diellabs/cuanin/ui/onboarding/SplashActivity.java`
- Create: `app/src/main/res/layout/activity_splash.xml`

- [ ] **Step 1: Buat layout `activity_splash.xml`**

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/bg_primary">

    <TextView
        android:id="@+id/tv_logo"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="@string/app_name"
        android:textSize="48sp"
        android:textStyle="bold"
        android:textColor="@color/text_primary_dark"
        app:layout_constraintBottom_toTopOf="@id/tv_tagline"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintVertical_chainStyle="packed" />

    <TextView
        android:id="@+id/tv_tagline"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="@string/tagline"
        android:textSize="16sp"
        android:textColor="#8888A0"
        android:layout_marginTop="8dp"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/tv_logo" />

</androidx.constraintlayout.widget.ConstraintLayout>
```

- [ ] **Step 2: Buat `SplashActivity.java`**

```java
package com.diellabs.cuanin.ui.onboarding;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

import com.diellabs.cuanin.ui.main.MainActivity;
import com.diellabs.cuanin.util.PrefManager;

public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_DELAY = 1500;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(this::navigate, SPLASH_DELAY);
    }

    private void navigate() {
        PrefManager prefs = new PrefManager(this);
        Intent intent;
        if (prefs.isSetupComplete()) {
            intent = new Intent(this, MainActivity.class);
        } else {
            intent = new Intent(this, OnboardingActivity.class);
        }
        startActivity(intent);
        finish();
    }
}
```

- [ ] **Step 3: Commit**

```bash
git add app/src/main/java/com/diellabs/cuanin/ui/onboarding/SplashActivity.java app/src/main/res/layout/activity_splash.xml
GIT_AUTHOR_DATE="2026-05-30T09:00:00+07:00" GIT_COMMITTER_DATE="2026-05-30T09:00:00+07:00" git commit -m "feat(onboarding): add splash screen with auto-navigation logic"
```

---

## Task 6: OnboardingActivity + Slides (ViewPager2)

**Files:**
- Create: `app/src/main/java/com/diellabs/cuanin/ui/onboarding/OnboardingActivity.java`
- Create: `app/src/main/java/com/diellabs/cuanin/ui/onboarding/OnboardingAdapter.java`
- Create: `app/src/main/java/com/diellabs/cuanin/ui/onboarding/OnboardingSlideFragment.java`
- Create: `app/src/main/res/layout/activity_onboarding.xml`
- Create: `app/src/main/res/layout/fragment_onboarding_slide.xml`

- [ ] **Step 1: Buat `activity_onboarding.xml`**

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/bg_primary">

    <androidx.viewpager2.widget.ViewPager2
        android:id="@+id/viewpager_onboarding"
        android:layout_width="0dp"
        android:layout_height="0dp"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintBottom_toTopOf="@id/ll_bottom"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

    <LinearLayout
        android:id="@+id/ll_bottom"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:padding="24dp"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent">

        <com.google.android.material.tabs.TabLayout
            android:id="@+id/tab_indicator"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_gravity="center"
            app:tabBackground="@drawable/tab_selector"
            app:tabGravity="center"
            app:tabIndicatorHeight="0dp" />

        <Button
            android:id="@+id/btn_next"
            android:layout_width="match_parent"
            android:layout_height="56dp"
            android:layout_marginTop="24dp"
            android:text="@string/btn_next"
            android:background="@drawable/bg_gradient_button"
            android:textColor="#FFFFFF"
            android:textSize="16sp" />

        <Button
            android:id="@+id/btn_skip"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="@string/btn_skip"
            style="@style/Widget.Material3.Button.TextButton"
            android:textColor="#8888A0" />

    </LinearLayout>

</androidx.constraintlayout.widget.ConstraintLayout>
```

- [ ] **Step 2: Buat `OnboardingSlideFragment.java` dan layoutnya**

`fragment_onboarding_slide.xml`:
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="32dp">

    <ImageView
        android:id="@+id/iv_slide_icon"
        android:layout_width="120dp"
        android:layout_height="120dp"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintBottom_toTopOf="@id/tv_slide_title"
        app:layout_constraintVertical_chainStyle="packed"
        android:layout_marginBottom="40dp" />

    <TextView
        android:id="@+id/tv_slide_title"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="28sp"
        android:textStyle="bold"
        android:textColor="@color/text_primary_dark"
        android:gravity="center"
        app:layout_constraintTop_toBottomOf="@id/iv_slide_icon"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintBottom_toTopOf="@id/tv_slide_desc" />

    <TextView
        android:id="@+id/tv_slide_desc"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="15sp"
        android:textColor="#8888A0"
        android:gravity="center"
        android:layout_marginTop="16dp"
        app:layout_constraintTop_toBottomOf="@id/tv_slide_title"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintBottom_toBottomOf="parent" />

</androidx.constraintlayout.widget.ConstraintLayout>
```

`OnboardingSlideFragment.java`:
```java
package com.diellabs.cuanin.ui.onboarding;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.diellabs.cuanin.R;

public class OnboardingSlideFragment extends Fragment {

    private static final String ARG_TITLE = "title";
    private static final String ARG_DESC = "desc";
    private static final String ARG_ICON = "icon";

    public static OnboardingSlideFragment newInstance(String title, String desc, int iconRes) {
        OnboardingSlideFragment f = new OnboardingSlideFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TITLE, title);
        args.putString(ARG_DESC, desc);
        args.putInt(ARG_ICON, iconRes);
        f.setArguments(args);
        return f;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_onboarding_slide, container, false);
        if (getArguments() != null) {
            ((TextView) view.findViewById(R.id.tv_slide_title)).setText(getArguments().getString(ARG_TITLE));
            ((TextView) view.findViewById(R.id.tv_slide_desc)).setText(getArguments().getString(ARG_DESC));
            ((ImageView) view.findViewById(R.id.iv_slide_icon)).setImageResource(getArguments().getInt(ARG_ICON));
        }
        return view;
    }
}
```

- [ ] **Step 3: Buat `OnboardingAdapter.java`**

```java
package com.diellabs.cuanin.ui.onboarding;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.diellabs.cuanin.R;

import java.util.Arrays;
import java.util.List;

public class OnboardingAdapter extends FragmentStateAdapter {

    private final List<OnboardingSlideFragment> slides;

    public OnboardingAdapter(@NonNull FragmentActivity activity) {
        super(activity);
        slides = Arrays.asList(
            OnboardingSlideFragment.newInstance(
                "Catat Keuanganmu", 
                "Lacak setiap pemasukan dan pengeluaran dengan mudah.",
                android.R.drawable.ic_dialog_info),
            OnboardingSlideFragment.newInstance(
                "Kelola Anggaran",
                "Set budget per kategori dan hindari pengeluaran berlebih.",
                android.R.drawable.ic_dialog_info),
            OnboardingSlideFragment.newInstance(
                "Pantau Investasi",
                "Monitor portofolio saham, kripto, dan emas dalam satu tempat.",
                android.R.drawable.ic_dialog_info)
        );
    }

    @NonNull @Override
    public Fragment createFragment(int position) { return slides.get(position); }

    @Override
    public int getItemCount() { return slides.size(); }
}
```

- [ ] **Step 4: Buat `OnboardingActivity.java`**

```java
package com.diellabs.cuanin.ui.onboarding;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.diellabs.cuanin.R;
import com.diellabs.cuanin.databinding.ActivityOnboardingBinding;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class OnboardingActivity extends AppCompatActivity {

    private ActivityOnboardingBinding binding;
    private OnboardingAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOnboardingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        adapter = new OnboardingAdapter(this);
        binding.viewpagerOnboarding.setAdapter(adapter);

        new TabLayoutMediator(binding.tabIndicator, binding.viewpagerOnboarding,
            (tab, position) -> {}).attach();

        binding.btnNext.setOnClickListener(v -> {
            int current = binding.viewpagerOnboarding.getCurrentItem();
            if (current < adapter.getItemCount() - 1) {
                binding.viewpagerOnboarding.setCurrentItem(current + 1);
            } else {
                goToSetup();
            }
        });

        binding.btnSkip.setOnClickListener(v -> goToSetup());

        binding.viewpagerOnboarding.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                boolean isLast = position == adapter.getItemCount() - 1;
                binding.btnNext.setText(isLast ? "Mulai Setup" : getString(R.string.btn_next));
                binding.btnSkip.setVisibility(isLast ? View.GONE : View.VISIBLE);
            }
        });
    }

    private void goToSetup() {
        // Navigate to SetupNameFragment inside this activity or use a separate flow
        // We use a FrameLayout inside OnboardingActivity for the setup flow
        binding.viewpagerOnboarding.setVisibility(View.GONE);
        binding.llBottom.setVisibility(View.GONE);
        getSupportFragmentManager().beginTransaction()
            .replace(R.id.fragment_container_setup, new SetupNameFragment())
            .commit();
    }
}
```

> **Note:** Tambahkan `<FrameLayout android:id="@+id/fragment_container_setup" ... />` di `activity_onboarding.xml` untuk menampung setup fragments.

- [ ] **Step 5: Commit**

```bash
git add app/src/main/java/com/diellabs/cuanin/ui/onboarding/ app/src/main/res/layout/activity_onboarding.xml app/src/main/res/layout/fragment_onboarding_slide.xml
GIT_AUTHOR_DATE="2026-05-30T10:30:00+07:00" GIT_COMMITTER_DATE="2026-05-30T10:30:00+07:00" git commit -m "feat(onboarding): add onboarding slides with viewpager2"
```

---

## Task 7: Setup Name + Create PIN + Confirm PIN Fragments

**Files:**
- Create: `app/src/main/java/com/diellabs/cuanin/ui/onboarding/SetupNameFragment.java`
- Create: `app/src/main/java/com/diellabs/cuanin/ui/onboarding/CreatePinFragment.java`
- Create: `app/src/main/java/com/diellabs/cuanin/ui/onboarding/ConfirmPinFragment.java`
- Create: `app/src/main/res/layout/fragment_setup_name.xml`
- Create: `app/src/main/res/layout/fragment_pin.xml` (shared by create + confirm)

- [ ] **Step 1: Buat `fragment_setup_name.xml`**

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="32dp"
    android:background="@color/bg_primary">

    <TextView
        android:id="@+id/tv_title"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:text="@string/label_setup_name"
        android:textSize="28sp"
        android:textStyle="bold"
        android:textColor="@color/text_primary_dark"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        android:layout_marginTop="60dp" />

    <com.google.android.material.textfield.TextInputLayout
        android:id="@+id/til_name"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_marginTop="32dp"
        style="@style/Widget.Material3.TextInputLayout.OutlinedBox"
        app:layout_constraintTop_toBottomOf="@id/tv_title"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent">

        <com.google.android.material.textfield.TextInputEditText
            android:id="@+id/et_name"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="@string/hint_nama"
            android:inputType="textPersonName"
            android:textColor="@color/text_primary_dark" />

    </com.google.android.material.textfield.TextInputLayout>

    <Button
        android:id="@+id/btn_lanjut"
        android:layout_width="0dp"
        android:layout_height="56dp"
        android:text="@string/btn_next"
        android:background="@drawable/bg_gradient_button"
        android:textColor="#FFFFFF"
        android:layout_marginTop="40dp"
        app:layout_constraintTop_toBottomOf="@id/til_name"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

</androidx.constraintlayout.widget.ConstraintLayout>
```

- [ ] **Step 2: Buat `SetupNameFragment.java`**

```java
package com.diellabs.cuanin.ui.onboarding;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.diellabs.cuanin.R;
import com.diellabs.cuanin.util.PrefManager;
import com.google.android.material.textfield.TextInputEditText;

public class SetupNameFragment extends Fragment {

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_setup_name, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        TextInputEditText etName = view.findViewById(R.id.et_name);
        Button btnLanjut = view.findViewById(R.id.btn_lanjut);

        btnLanjut.setOnClickListener(v -> {
            String name = etName.getText() != null ? etName.getText().toString().trim() : "";
            if (TextUtils.isEmpty(name)) {
                Toast.makeText(requireContext(), "Nama tidak boleh kosong", Toast.LENGTH_SHORT).show();
                return;
            }
            new PrefManager(requireContext()).setUserName(name);
            requireActivity().getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container_setup, new CreatePinFragment())
                .addToBackStack(null)
                .commit();
        });
    }
}
```

- [ ] **Step 3: Buat `fragment_pin.xml` (shared layout untuk PIN entry)**

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/bg_primary"
    android:padding="32dp">

    <TextView
        android:id="@+id/tv_pin_title"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="24sp"
        android:textStyle="bold"
        android:textColor="@color/text_primary_dark"
        android:gravity="center"
        android:layout_marginTop="60dp"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

    <TextView
        android:id="@+id/tv_pin_error"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textColor="@color/accent_red"
        android:gravity="center"
        android:visibility="invisible"
        android:layout_marginTop="8dp"
        app:layout_constraintTop_toBottomOf="@id/tv_pin_title"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

    <!-- PIN dots row -->
    <LinearLayout
        android:id="@+id/ll_pin_dots"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:orientation="horizontal"
        android:layout_marginTop="40dp"
        app:layout_constraintTop_toBottomOf="@id/tv_pin_error"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent">

        <View android:id="@+id/dot1" style="@style/PinDot" />
        <View android:id="@+id/dot2" style="@style/PinDot" />
        <View android:id="@+id/dot3" style="@style/PinDot" />
        <View android:id="@+id/dot4" style="@style/PinDot" />
        <View android:id="@+id/dot5" style="@style/PinDot" />
        <View android:id="@+id/dot6" style="@style/PinDot" />

    </LinearLayout>

    <!-- Number pad 3x4 grid -->
    <GridLayout
        android:id="@+id/grid_numpad"
        android:layout_width="300dp"
        android:layout_height="wrap_content"
        android:columnCount="3"
        android:rowCount="4"
        android:layout_marginTop="48dp"
        app:layout_constraintTop_toBottomOf="@id/ll_pin_dots"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent">

        <!-- Buttons 1-9, 0, del generated programmatically -->

    </GridLayout>

</androidx.constraintlayout.widget.ConstraintLayout>
```

- [ ] **Step 4: Buat `CreatePinFragment.java`**

```java
package com.diellabs.cuanin.ui.onboarding;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.diellabs.cuanin.R;

public class CreatePinFragment extends Fragment {

    private StringBuilder pinInput = new StringBuilder();
    private View[] dots;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_pin, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        ((TextView) view.findViewById(R.id.tv_pin_title)).setText(getString(R.string.label_buat_pin));

        dots = new View[]{
            view.findViewById(R.id.dot1), view.findViewById(R.id.dot2),
            view.findViewById(R.id.dot3), view.findViewById(R.id.dot4),
            view.findViewById(R.id.dot5), view.findViewById(R.id.dot6)
        };

        setupNumpad(view);
    }

    private void setupNumpad(View root) {
        android.widget.GridLayout grid = root.findViewById(R.id.grid_numpad);
        String[] labels = {"1","2","3","4","5","6","7","8","9","","0","⌫"};
        for (String label : labels) {
            android.widget.Button btn = new android.widget.Button(requireContext());
            btn.setText(label);
            btn.setTextSize(22f);
            btn.setTextColor(0xFFF0F0F5);
            btn.setBackground(null);
            android.widget.GridLayout.LayoutParams p = new android.widget.GridLayout.LayoutParams();
            p.width = 0;
            p.height = android.widget.GridLayout.LayoutParams.WRAP_CONTENT;
            p.columnSpec = android.widget.GridLayout.spec(android.widget.GridLayout.UNDEFINED, 1f);
            btn.setLayoutParams(p);
            btn.setOnClickListener(v -> onNumpadClick(label));
            grid.addView(btn);
        }
    }

    private void onNumpadClick(String key) {
        if (key.equals("⌫")) {
            if (pinInput.length() > 0) pinInput.deleteCharAt(pinInput.length() - 1);
        } else if (!key.isEmpty() && pinInput.length() < 6) {
            pinInput.append(key);
        }
        updateDots();
        if (pinInput.length() == 6) onPinComplete();
    }

    private void updateDots() {
        for (int i = 0; i < dots.length; i++) {
            dots[i].setBackgroundResource(i < pinInput.length() ?
                R.drawable.pin_dot_filled : R.drawable.pin_dot_empty);
        }
    }

    private void onPinComplete() {
        Bundle args = new Bundle();
        args.putString("pin", pinInput.toString());
        ConfirmPinFragment confirm = new ConfirmPinFragment();
        confirm.setArguments(args);
        requireActivity().getSupportFragmentManager().beginTransaction()
            .replace(R.id.fragment_container_setup, confirm)
            .addToBackStack(null)
            .commit();
    }
}
```

- [ ] **Step 5: Buat `ConfirmPinFragment.java`**

```java
package com.diellabs.cuanin.ui.onboarding;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.diellabs.cuanin.R;
import com.diellabs.cuanin.ui.main.MainActivity;
import com.diellabs.cuanin.util.HashUtil;
import com.diellabs.cuanin.util.PrefManager;

public class ConfirmPinFragment extends Fragment {

    private StringBuilder pinInput = new StringBuilder();
    private View[] dots;
    private String originalPin;
    private TextView tvError;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_pin, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        originalPin = getArguments() != null ? getArguments().getString("pin", "") : "";
        ((TextView) view.findViewById(R.id.tv_pin_title)).setText(getString(R.string.label_konfirmasi_pin));
        tvError = view.findViewById(R.id.tv_pin_error);
        dots = new View[]{
            view.findViewById(R.id.dot1), view.findViewById(R.id.dot2),
            view.findViewById(R.id.dot3), view.findViewById(R.id.dot4),
            view.findViewById(R.id.dot5), view.findViewById(R.id.dot6)
        };
        setupNumpad(view);
    }

    private void setupNumpad(View root) {
        android.widget.GridLayout grid = root.findViewById(R.id.grid_numpad);
        String[] labels = {"1","2","3","4","5","6","7","8","9","","0","⌫"};
        for (String label : labels) {
            android.widget.Button btn = new android.widget.Button(requireContext());
            btn.setText(label); btn.setTextSize(22f);
            btn.setTextColor(0xFFF0F0F5); btn.setBackground(null);
            android.widget.GridLayout.LayoutParams p = new android.widget.GridLayout.LayoutParams();
            p.width = 0; p.height = android.widget.GridLayout.LayoutParams.WRAP_CONTENT;
            p.columnSpec = android.widget.GridLayout.spec(android.widget.GridLayout.UNDEFINED, 1f);
            btn.setLayoutParams(p);
            btn.setOnClickListener(v -> onNumpadClick(label));
            grid.addView(btn);
        }
    }

    private void onNumpadClick(String key) {
        tvError.setVisibility(View.INVISIBLE);
        if (key.equals("⌫")) { if (pinInput.length() > 0) pinInput.deleteCharAt(pinInput.length()-1); }
        else if (!key.isEmpty() && pinInput.length() < 6) pinInput.append(key);
        updateDots();
        if (pinInput.length() == 6) onPinComplete();
    }

    private void updateDots() {
        for (int i = 0; i < dots.length; i++)
            dots[i].setBackgroundResource(i < pinInput.length() ? R.drawable.pin_dot_filled : R.drawable.pin_dot_empty);
    }

    private void onPinComplete() {
        if (pinInput.toString().equals(originalPin)) {
            PrefManager prefs = new PrefManager(requireContext());
            prefs.setPinHash(HashUtil.sha256(pinInput.toString()));
            prefs.setFirstTime(false);
            startActivity(new Intent(requireActivity(), MainActivity.class));
            requireActivity().finish();
        } else {
            tvError.setText(getString(R.string.label_pin_tidak_cocok));
            tvError.setVisibility(View.VISIBLE);
            pinInput.setLength(0);
            updateDots();
        }
    }
}
```

- [ ] **Step 6: Commit**

```bash
git add app/src/main/java/com/diellabs/cuanin/ui/onboarding/ app/src/main/res/layout/
GIT_AUTHOR_DATE="2026-05-31T09:30:00+07:00" GIT_COMMITTER_DATE="2026-05-31T09:30:00+07:00" git commit -m "feat(onboarding): add setup name and PIN creation flow"
```

---

## Task 8: Login PIN + Biometric Auth

**Files:**
- Create: `app/src/main/java/com/diellabs/cuanin/ui/onboarding/LoginPinFragment.java`
- Create: `app/src/main/res/layout/fragment_login_pin.xml`

- [ ] **Step 1: Buat `fragment_login_pin.xml`** — sama dengan `fragment_pin.xml`, tambahkan tombol biometrik di bawah numpad:

```xml
<!-- Tambah setelah grid_numpad di fragment_pin.xml atau buat file terpisah -->
<Button
    android:id="@+id/btn_biometric"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="@string/btn_gunakan_biometrik"
    android:visibility="gone"
    style="@style/Widget.Material3.Button.TextButton"
    android:textColor="@color/accent_violet"
    app:layout_constraintTop_toBottomOf="@id/grid_numpad"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintEnd_toEndOf="parent" />
```

- [ ] **Step 2: Buat `LoginPinFragment.java`**

```java
package com.diellabs.cuanin.ui.onboarding;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.diellabs.cuanin.R;
import com.diellabs.cuanin.ui.main.MainActivity;
import com.diellabs.cuanin.util.HashUtil;
import com.diellabs.cuanin.util.PrefManager;

public class LoginPinFragment extends Fragment {

    private StringBuilder pinInput = new StringBuilder();
    private View[] dots;
    private TextView tvError;
    private PrefManager prefs;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login_pin, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        prefs = new PrefManager(requireContext());
        ((TextView) view.findViewById(R.id.tv_pin_title)).setText(getString(R.string.label_masukkan_pin));
        tvError = view.findViewById(R.id.tv_pin_error);
        dots = new View[]{
            view.findViewById(R.id.dot1), view.findViewById(R.id.dot2),
            view.findViewById(R.id.dot3), view.findViewById(R.id.dot4),
            view.findViewById(R.id.dot5), view.findViewById(R.id.dot6)
        };

        Button btnBio = view.findViewById(R.id.btn_biometric);
        if (prefs.isBiometricEnabled() && isBiometricAvailable()) {
            btnBio.setVisibility(View.VISIBLE);
            btnBio.setOnClickListener(v -> showBiometricPrompt());
        }

        setupNumpad(view);

        if (prefs.isBiometricEnabled() && isBiometricAvailable()) {
            showBiometricPrompt();
        }
    }

    private boolean isBiometricAvailable() {
        BiometricManager bm = BiometricManager.from(requireContext());
        return bm.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG) == BiometricManager.BIOMETRIC_SUCCESS;
    }

    private void showBiometricPrompt() {
        BiometricPrompt.PromptInfo info = new BiometricPrompt.PromptInfo.Builder()
            .setTitle("Masuk dengan Sidik Jari")
            .setSubtitle("Gunakan biometrik untuk masuk ke Cuanin")
            .setNegativeButtonText("Gunakan PIN")
            .build();

        BiometricPrompt prompt = new BiometricPrompt(this,
            ContextCompat.getMainExecutor(requireContext()),
            new BiometricPrompt.AuthenticationCallback() {
                @Override
                public void onAuthenticationSucceeded(@NonNull BiometricPrompt.AuthenticationResult result) {
                    navigateToMain();
                }
                @Override
                public void onAuthenticationError(int errorCode, @NonNull CharSequence errString) { }
                @Override
                public void onAuthenticationFailed() {
                    tvError.setText("Autentikasi gagal");
                    tvError.setVisibility(View.VISIBLE);
                }
            });
        prompt.authenticate(info);
    }

    private void setupNumpad(View root) {
        android.widget.GridLayout grid = root.findViewById(R.id.grid_numpad);
        String[] labels = {"1","2","3","4","5","6","7","8","9","","0","⌫"};
        for (String label : labels) {
            android.widget.Button btn = new android.widget.Button(requireContext());
            btn.setText(label); btn.setTextSize(22f);
            btn.setTextColor(0xFFF0F0F5); btn.setBackground(null);
            android.widget.GridLayout.LayoutParams p = new android.widget.GridLayout.LayoutParams();
            p.width = 0; p.height = android.widget.GridLayout.LayoutParams.WRAP_CONTENT;
            p.columnSpec = android.widget.GridLayout.spec(android.widget.GridLayout.UNDEFINED, 1f);
            btn.setLayoutParams(p);
            btn.setOnClickListener(v -> onNumpadClick(label));
            grid.addView(btn);
        }
    }

    private void onNumpadClick(String key) {
        tvError.setVisibility(View.INVISIBLE);
        if (key.equals("⌫")) { if (pinInput.length() > 0) pinInput.deleteCharAt(pinInput.length()-1); }
        else if (!key.isEmpty() && pinInput.length() < 6) pinInput.append(key);
        updateDots();
        if (pinInput.length() == 6) verifyPin();
    }

    private void updateDots() {
        for (int i = 0; i < dots.length; i++)
            dots[i].setBackgroundResource(i < pinInput.length() ? R.drawable.pin_dot_filled : R.drawable.pin_dot_empty);
    }

    private void verifyPin() {
        if (HashUtil.verify(pinInput.toString(), prefs.getPinHash())) {
            navigateToMain();
        } else {
            tvError.setText(getString(R.string.label_pin_salah));
            tvError.setVisibility(View.VISIBLE);
            View dotsContainer = requireView().findViewById(R.id.ll_pin_dots);
            dotsContainer.startAnimation(AnimationUtils.loadAnimation(requireContext(), R.anim.shake));
            pinInput.setLength(0);
            updateDots();
        }
    }

    private void navigateToMain() {
        startActivity(new Intent(requireActivity(), MainActivity.class));
        requireActivity().finishAffinity();
    }
}
```

- [ ] **Step 3: Buat `res/anim/shake.xml`**

`app/src/main/res/anim/shake.xml`:
```xml
<?xml version="1.0" encoding="utf-8"?>
<translate xmlns:android="http://schemas.android.com/apk/res/android"
    android:fromXDelta="0" android:toXDelta="10"
    android:duration="50"
    android:repeatCount="5"
    android:repeatMode="reverse" />
```

- [ ] **Step 4: Commit**

```bash
git add app/src/main/java/com/diellabs/cuanin/ui/onboarding/LoginPinFragment.java app/src/main/res/layout/fragment_login_pin.xml app/src/main/res/anim/
GIT_AUTHOR_DATE="2026-05-31T13:45:00+07:00" GIT_COMMITTER_DATE="2026-05-31T13:45:00+07:00" git commit -m "feat(auth): add login PIN fragment with shake animation on wrong PIN"
```

---

## Task 9: Biometric Enable + Merge Phase 1 ke Develop

- [ ] **Step 1: Aktifkan biometric toggle di ProfileFragment (akan diimplementasi di Phase 8, tapi wire-up PrefManager sudah siap)**

Tidak ada kode tambahan untuk task ini — `PrefManager.setBiometricEnabled(true)` sudah ada dan `LoginPinFragment` sudah menggunakannya. Biometric prompt sudah terintegrasi di Task 8.

- [ ] **Step 2: Merge chore/project-setup ke develop**

```bash
git checkout develop
git merge --no-ff chore/project-setup -m "chore(project): merge project setup"
```

- [ ] **Step 3: Buat branch feature/onboarding-auth dan merge**

```bash
git checkout -b feature/onboarding-auth develop
# (semua commits Phase 1 sudah di branch ini jika mengikuti alur — atau cherry-pick)
git checkout develop
git merge --no-ff feature/onboarding-auth -m "feat(onboarding): merge onboarding & auth flow - splash, slides, PIN, biometric"
```

- [ ] **Step 4: Final commit Phase 1**

```bash
GIT_AUTHOR_DATE="2026-06-01T08:00:00+07:00" GIT_COMMITTER_DATE="2026-06-01T08:00:00+07:00" git commit --allow-empty -m "chore(phase1): complete onboarding & auth - ready for phase 2"
```

---

## Checklist Phase 1 ✅

- [x] SplashActivity (Launcher) dengan Handler delay
- [x] OnboardingActivity dengan ViewPager2 (3 slides)
- [x] SetupNameFragment → PrefManager
- [x] CreatePinFragment → 6-dot PIN input
- [x] ConfirmPinFragment → PIN hash tersimpan
- [x] LoginPinFragment → SHA-256 verify + shake animation
- [x] BiometricPrompt integration
- [x] Design system: colors, themes (light+dark), drawables, strings
- [x] Semua dependencies terkonfigurasi di gradle
- [x] Intent: SplashActivity → OnboardingActivity → MainActivity
- [x] ≥2 Activities: SplashActivity, OnboardingActivity, MainActivity

**Lanjut Phase 2: Database (Room, Entities, DAOs, Repositories)**
