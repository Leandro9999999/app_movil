plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.etpro"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.etpro"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

// ===== INICIO DE LA NUEVA OPCIÓN =====
// Forzamos a que TODO el proyecto use UNA SOLA versión de Material Design.
// Esto resuelve cualquier conflicto oculto.
configurations.all {
    resolutionStrategy {
        force("com.google.android.material:material:1.13.0")
    }
}
// ===== FIN DE LA NUEVA OPCIÓN =====

dependencies {
    implementation(libs.appcompat)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    implementation("com.airbnb.android:lottie:6.1.0")

    // Dejamos solo la declaración principal de Material Design.
    // La regla de arriba se encargará de que sea la versión correcta.
    implementation(libs.material)
}
