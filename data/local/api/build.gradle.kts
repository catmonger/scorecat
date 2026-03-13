plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ksp)
}

kotlin {
    jvmToolchain(11)
}

dependencies {
    implementation(project(":data:api"))
    implementation(libs.javax.inject)
    implementation(libs.room.runtime)
    ksp(libs.room.compiler)
}
