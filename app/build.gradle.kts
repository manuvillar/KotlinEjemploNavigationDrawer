plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "es.iesoretania.navigationdrawer"
    compileSdk = 36

    defaultConfig {
        applicationId = "es.iesoretania.navigationdrawer"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    // ViewBinding: genera una clase XxxBinding por cada layout (adiós a findViewById)
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    // Material: nos da NavigationView y MaterialToolbar (y trae DrawerLayout)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    // Navigation: NavHostFragment + NavController (fragment) y la conexión con
    // la barra de la app y el menú lateral (ui)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
}
