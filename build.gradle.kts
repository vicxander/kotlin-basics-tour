import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("jvm") version "2.1.20"
    application
}

// Keep Java and Kotlin targets in sync (avoids "inconsistent JVM-target" errors)
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // Used by the coroutines demo
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.9.0")

    // Used by the reflection demos (::class.supertypes, annotations)
    implementation(kotlin("reflect"))

    // Used by the unit tests
    testImplementation(kotlin("test"))
}

application {
    mainClass.set("learn.MainKt")
}

tasks.test {
    useJUnitPlatform()
}
