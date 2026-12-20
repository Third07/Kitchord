plugins {
    id("com.android.application")
}

android {
    namespace = "com.music.kitchord.legacy"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.music.kitchord.legacy"
        minSdk = 19
        targetSdk = 28
        versionCode = 1
        versionName = "0.1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
