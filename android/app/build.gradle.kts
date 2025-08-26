plugins {
    id("com.android.application")
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.app_flavour"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = "27.0.12077973"

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_11.toString()
    }

    defaultConfig {
        applicationId = "com.example.app_flavour"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        getByName("release") {
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    flavorDimensions += "env"

    productFlavors {
        create("staging") {
            dimension = "env"
            applicationId = "com.arun.app.staging"
            versionCode = flutter.versionCode
            versionName = flutter.versionName
            resValue("string", "app_name", "Staging Flavour")
        }
        create("prod") {
            dimension = "env"
            applicationId = "com.example.app_flavour"
            versionCode = flutter.versionCode
            versionName = flutter.versionName
            resValue("string", "app_name", "Production Flavour")
        }
        create("dev") {
            dimension = "env"
            applicationId = "com.arun.app.dev"
            versionCode = flutter.versionCode
            versionName = flutter.versionName
            resValue("string", "app_name", "Dev Flavour")
        }
    }
}

flutter {
    source = "../.."
}
