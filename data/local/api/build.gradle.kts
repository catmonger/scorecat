plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "codeberg.bmonty.scorecat.data.local.api"
    compileSdk = 36

    defaultConfig {
        minSdk = 24
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

kotlin {
    jvmToolchain(11)
}

dependencies {
    implementation(project(":data:api"))
    implementation(libs.room.runtime)
}