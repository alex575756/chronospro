import java.net.URL

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.chronopro.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.chronopro.app"
        minSdk = 29
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.webkit:webkit:1.11.0")
}

// Télécharge une seule fois les 3 bibliothèques JS utilisées par ChronoPro
// pour que l'application fonctionne 100 % hors-ligne (chantiers sans réseau).
val downloadLibs by tasks.registering {
    doLast {
        val dir = file("src/main/assets/libs")
        dir.mkdirs()
        mapOf(
            "tailwind.js" to "https://cdn.tailwindcss.com",
            "lucide.min.js" to "https://unpkg.com/lucide@latest",
            "exceljs.min.js" to "https://cdn.jsdelivr.net/npm/exceljs@4.4.0/dist/exceljs.min.js"
        ).forEach { (name, url) ->
            val out = File(dir, name)
            if (!out.exists() || out.length() == 0L) {
                try {
                    URL(url).openStream().use { input ->
                        out.outputStream().use { output -> input.copyTo(output) }
                    }
                } catch (e: Exception) {
                    out.delete()
                    logger.warn("ChronoPro : téléchargement impossible de $url (${e.message}). " +
                        "L'appli utilisera le réseau pour cette bibliothèque.")
                }
            }
        }
    }
}
tasks.matching { it.name == "preBuild" }.configureEach { dependsOn(downloadLibs) }
