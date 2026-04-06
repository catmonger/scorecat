plugins {
    id("org.jetbrains.kotlin.jvm")
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation("androidx.room:room-common:2.6.1")
    implementation("javax.inject:javax.inject:1")
}
