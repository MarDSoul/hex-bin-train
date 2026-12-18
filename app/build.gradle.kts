plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt)
    alias(libs.plugins.ksp)
    alias(libs.plugins.serialization)
    alias(libs.plugins.room3)
    alias(libs.plugins.protobuf)
}

android {
    namespace = "app.mardsoul.hexbintrain"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    defaultConfig {
        applicationId = "app.mardsoul.hexbintrain"
        minSdk = 29
        //noinspection OldTargetApi
        targetSdk = 36
        versionCode = 3
        versionName = "0.2.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_25
        targetCompatibility = JavaVersion.VERSION_25
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.bundles.compose.ui)
    implementation(libs.hilt)
    implementation(libs.hilt.lifecycle)
    ksp(libs.bundles.hilt.compiler)
    implementation(libs.bundles.nav3)
    implementation(libs.kotlin.serialization)
    implementation(libs.androidx.datastore.pref)
    implementation(libs.androidx.datastore)
    implementation(libs.protobuf.kotlin)
    implementation(libs.androidx.room3)
    ksp(libs.room3.compiler)
    implementation(libs.kotlin.datetime)
    //for preview
    debugImplementation(libs.bundles.tooling.debug)
}

room3 {
    schemaDirectory("$projectDir/src/main/schemas")
}

protobuf {
    protoc { artifact = libs.protobuf.protoc.get().toString() }
    generateProtoTasks {
        all().forEach { task ->
            task.builtins {
                create("java") {
                    option("lite")
                }
                create("kotlin")
            }
        }
    }
}