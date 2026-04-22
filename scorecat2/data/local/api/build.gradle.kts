plugins {
    id("com.android.library")
}

android {
    namespace = "codeberg.bmonty.scorecat.data.local.api"
    compileSdk = 36

    defaultConfig {
        minSdk = 24
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(project(":data:api"))
    implementation("androidx.room:room-common:2.6.1")
}
