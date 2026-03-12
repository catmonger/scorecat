plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ksp)
}

kotlin {
    jvmToolchain(11)
}

dependencies {
    implementation(project(":data:api"))
    implementation(libs.hilt.core)
    ksp(libs.hilt.compiler)
}
