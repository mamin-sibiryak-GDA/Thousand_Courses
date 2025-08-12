plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.kapt")
}
android {
    namespace = "com.effectivemobile.thousandcourses"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.effectivemobile.thousandcourses"
        minSdk = 24
        targetSdk = 35
    }
    buildFeatures { viewBinding = true }
}

dependencies {
    implementation(project(":domain"))
    implementation(project(":data"))
    implementation(project(":core"))

    val kotlinVersion: String by project
    val coroutinesVersion: String by project
    val retrofitVersion: String by project
    val gsonVersion: String by project
    val koinVersion: String by project
    val roomVersion: String by project
    val adapterDelegatesVersion: String by project
    val okhttpVersion: String by project
    val androidxCoreVersion: String by project
    val appcompatVersion: String by project
    val lifecycleVersion: String by project
    val materialVersion: String by project
    val navigationVersion: String by project
    val recyclerviewVersion: String by project

    // Kotlin
    implementation("org.jetbrains.kotlin:kotlin-stdlib:$kotlinVersion")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:$coroutinesVersion")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:$coroutinesVersion")

    // AndroidX
    implementation(libs.androidx.core.ktx)
    implementation("androidx.appcompat:appcompat:$appcompatVersion")
    implementation("androidx.recyclerview:recyclerview:$recyclerviewVersion")

    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:$lifecycleVersion")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:$lifecycleVersion")

    // Material Design
    implementation("com.google.android.material:material:$materialVersion")

    // Navigation
    implementation("androidx.navigation:navigation-fragment-ktx:$navigationVersion")
    implementation("androidx.navigation:navigation-ui-ktx:$navigationVersion")

    // Koin (DI)
    implementation("io.insert-koin:koin-android:$koinVersion")

    // Retrofit + Gson
    implementation("com.squareup.retrofit2:retrofit:$retrofitVersion")
    implementation("com.squareup.retrofit2:converter-gson:$retrofitVersion")
    implementation("com.google.code.gson:gson:$gsonVersion")

    // OkHttp
    implementation("com.squareup.okhttp3:okhttp:$okhttpVersion")
    implementation("com.squareup.okhttp3:logging-interceptor:$okhttpVersion")

    // Room
    implementation("androidx.room:room-runtime:$roomVersion")
    kapt("androidx.room:room-compiler:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")

    // AdapterDelegates
    implementation("com.hannesdorfmann:adapterdelegates4-kotlin-dsl:$adapterDelegatesVersion")
}
