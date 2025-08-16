buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath("com.android.tools.build:gradle:8.2.2") // ✅ Required for com.android.application
        classpath("androidx.navigation:navigation-safe-args-gradle-plugin:2.9.2")
    }
}

plugins {
    kotlin("android") version "1.9.23" apply false
    kotlin("kapt") version "1.9.23" apply false
}
