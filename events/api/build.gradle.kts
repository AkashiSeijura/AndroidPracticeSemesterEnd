plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "ru.urfu.android.practice_semester_end.events.api"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
