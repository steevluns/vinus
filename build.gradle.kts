plugins {
    // Plugin implementations are supplied by buildSrc; do not request versions again here.
    id("com.android.application") apply false
    id("com.android.library") apply false
    id("org.jetbrains.kotlin.jvm") apply false
    id("org.jetbrains.kotlin.android") apply false
    id("org.jetbrains.kotlin.plugin.compose") apply false
    id("org.jetbrains.kotlin.plugin.serialization") apply false
    id("com.google.devtools.ksp") apply false
}

// Keep the shared semantic version explicit; Gradle otherwise defaults to "unspecified".
version = "3.0.0"
