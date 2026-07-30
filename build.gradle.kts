// Top-level build file for NomaKey
plugins {
    id("com.android.application") version "8.13.2" apply false
    id("com.android.library") version "8.13.2" apply false
    id("org.jetbrains.kotlin.android") version "1.9.22" apply false
    id("io.gitlab.arturbosch.detekt") version "1.23.5"
}

detekt {
    buildUponDefaultConfig = true
    config.setFrom(files("$rootDir/detekt-config.yml"))
}

// Optional: keep clean task for compatibility
tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}
