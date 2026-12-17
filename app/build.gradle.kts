plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.forgeapk.webapp"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.forgeapk.webapp"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
    }
}
