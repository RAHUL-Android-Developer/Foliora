
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.gms.google.services)
    alias(libs.plugins.google.firebase.crashlytics)

    id("com.google.dagger.hilt.android")
    id("com.google.devtools.ksp")
}

// --------------------------------------------------
// Signing configuration
// --------------------------------------------------

val keystorePropertiesFile = rootProject.file("keystore.properties")

val keystoreProperties = Properties()

if (keystorePropertiesFile.exists()) {
    keystorePropertiesFile.inputStream().use {
        keystoreProperties.load(it)
    }
}

val requiredProperties = listOf(
    "storeFile", "storePassword", "keyAlias", "keyPassword"
)

val hasReleaseKeystore = keystorePropertiesFile.exists()

if (hasReleaseKeystore) {
    val missingProperties = requiredProperties.filter {
        keystoreProperties.getProperty(it).isNullOrBlank()
    }

    check(missingProperties.isEmpty()) {
        "Missing signing properties: ${missingProperties.joinToString()}"
    }
}

// --------------------------------------------------
// Android configuration
// --------------------------------------------------

android {

    namespace = "com.rahul.pdfreader"

    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.rahul.pdfreader"

        minSdk = 24
        targetSdk = 36

        versionCode = 5
        versionName = "1.5"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"

        vectorDrawables {
            useSupportLibrary = true
        }
    }

    // Signing
    signingConfigs {
        if (hasReleaseKeystore) {
            create("release") {
                storeFile = file(
                    keystoreProperties.getProperty("storeFile")
                )

                storePassword =
                    keystoreProperties.getProperty("storePassword")

                keyAlias =
                    keystoreProperties.getProperty("keyAlias")

                keyPassword =
                    keystoreProperties.getProperty("keyPassword")
            }
        }
    }

    // Build types
    buildTypes {

        debug {
            isDebuggable = true
        }

        release {
            isDebuggable = false
            isMinifyEnabled = true
            isShrinkResources = true

            if (hasReleaseKeystore) {
                signingConfig = signingConfigs.getByName("release")
            }

            proguardFiles(
                getDefaultProguardFile(
                    "proguard-android-optimize.txt"
                ), "proguard-rules.pro"
            )
        }
    }

    // Java compatibility
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    // Compose
    buildFeatures {
        compose = true
    }

    // Packaging
    packaging {
        resources {
            excludes +=
                "META-INF/gradle/incremental.annotation.processors"
        }
    }

    // Tests
    testOptions {
        animationsDisabled = true
    }
}

// --------------------------------------------------
// Kotlin configuration
// --------------------------------------------------

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_11)
    }
}

// --------------------------------------------------
// KSP
// --------------------------------------------------

ksp {
    arg("room.schemaLocation", "$projectDir/schemas")
}

// --------------------------------------------------
// Dependencies
// --------------------------------------------------

dependencies {

    // Compose BOM
    implementation(platform(libs.androidx.compose.bom))

    // Core Android
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)

    // Jetpack Compose
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    implementation(
        "androidx.compose.material:material-icons-extended"
    )

    // Navigation
    implementation(
        "androidx.navigation:navigation-compose:2.10.2"
    )

    // Lifecycle
    implementation(
        "androidx.lifecycle:lifecycle-viewmodel-compose:2.11.0"
    )

    implementation(
        "androidx.lifecycle:lifecycle-runtime-compose:2.11.0"
    )

    // DataStore
    implementation(
        "androidx.datastore:datastore-preferences:1.3.0"
    )

    // Hilt
    implementation(
        "com.google.dagger:hilt-android:2.60.1"
    )

    ksp(
        "com.google.dagger:hilt-compiler:2.60.1"
    )

    implementation(
        "androidx.hilt:hilt-navigation-compose:1.4.0"
    )

    // Coroutines
    implementation(
        "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.11.0"
    )

    implementation(
        "org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.11.0"
    )

    // Firebase BOM
    implementation(
        platform("com.google.firebase:firebase-bom:34.19.0")
    )

    // Firebase Authentication
    implementation("com.google.firebase:firebase-auth")

    // Firebase Crashlytics
    implementation("com.google.firebase:firebase-crashlytics")

    // Google Credential Manager
    implementation("androidx.credentials:credentials:1.3.0")

    implementation(
        "androidx.credentials:credentials-play-services-auth:1.3.0"
    )

    // Google Identity
    implementation(
        "com.google.android.libraries.identity.googleid:googleid:1.1.1"
    )

    // Coil
    implementation("io.coil-kt:coil-compose:2.7.0")

    // Room Database
    implementation("androidx.room:room-runtime:2.8.4")
    implementation("androidx.room:room-ktx:2.8.4")
    ksp("androidx.room:room-compiler:2.8.4")

    // PDF Page Curl
    implementation(
        "io.github.oleksandrbalan:pagecurl:1.5.1"
    )

    // Paging
    implementation(
        "androidx.paging:paging-compose:3.3.2"
    )

    // Splash Screen
    implementation(
        "androidx.core:core-splashscreen:1.0.1"
    )

    // Unit Testing
    testImplementation(libs.junit)

    // Instrumentation Testing
    androidTestImplementation(
        platform(libs.androidx.compose.bom)
    )

    androidTestImplementation(
        libs.androidx.compose.ui.test.junit4
    )

    androidTestImplementation(
        libs.androidx.espresso.core
    )

    androidTestImplementation(
        libs.androidx.junit
    )

    // Debug tools
    debugImplementation(
        libs.androidx.compose.ui.test.manifest
    )

    debugImplementation(
        libs.androidx.compose.ui.tooling
    )
}
