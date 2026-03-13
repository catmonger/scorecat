plugins {
    alias(libs.plugins.kotlin.jvm)
}

kotlin {
    jvmToolchain(11)
}

dependencies {
    implementation(project(":data:api"))
    implementation(libs.hilt.core)
    implementation(libs.kotlinx.coroutines.core)
}
