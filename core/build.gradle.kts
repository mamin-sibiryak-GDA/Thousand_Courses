plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.effectivemobile.thousandcourses.core"
    compileSdk = 35
    defaultConfig { minSdk = 24 }
}
dependencies {
    implementation(kotlin("stdlib"))
}
