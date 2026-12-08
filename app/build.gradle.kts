
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.bimotch.jntcourier"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.bimotch.jntcourier"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
