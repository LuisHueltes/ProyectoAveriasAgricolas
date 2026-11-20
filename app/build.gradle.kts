plugins {
    alias(libs.plugins.android.application)
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.averiasagricolas"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.averiasagricolas"
        minSdk = 28
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
    implementation(platform("com.google.firebase:firebase-bom:33.9.0"))
    implementation("com.google.firebase:firebase-analytics")
    // Dependencia para la Autenticación de Firebase (Correo y Google)
    implementation("com.google.firebase:firebase-auth")
    // Dependencia para Firebase Realtime Database
    implementation("com.google.firebase:firebase-database")
    // Dependencia para Google Sign-In
    implementation("com.google.android.gms:play-services-auth:21.3.0")
}