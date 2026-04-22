plugins {
    id("org.jetbrains.kotlin.jvm")
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(project(":data:api"))
    implementation("javax.inject:javax.inject:1")
}