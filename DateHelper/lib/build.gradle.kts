//AI Use: AI was used in this build file to fix issues with enabling the mockitoAgent

plugins {
    // Android library + PIT + jacoco
    id("com.android.library")
    id("pl.droidsonroids.pitest")
    id("jacoco")
}

kotlin {
    jvmToolchain(21)
}

android {
    namespace = "datehelper"
    testNamespace = "datehelpertest"

    compileSdk = 36

    defaultConfig {
        minSdk = 21
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildTypes {
        debug {
            enableUnitTestCoverage = true
        }
        testOptions {
            unitTests.all {
                it.useJUnitPlatform()
            }
        }
    }
}

// Mockito + JUnit setup
val mockitoAgent = configurations.create("mockitoAgent")

dependencies {
    val mockitoVersion = "5.14.2"
    val junit5Version = "5.11.3"

    // JUnit 5
    testImplementation(platform("org.junit:junit-bom:$junit5Version"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // Mockito Core & JUnit 5 Extension
    testImplementation("org.mockito:mockito-core:$mockitoVersion")
    testImplementation("org.mockito:mockito-junit-jupiter:$mockitoVersion")

    // Register mockito-core as a non-transitive agent artifact
    mockitoAgent("org.mockito:mockito-core:$mockitoVersion") {
        isTransitive = false
    }

    // This dependency is exported to consumers, that is to say found on their compile classpath.
    api(libs.commons.math3)

    // This dependency is used internally, and not exposed to consumers on their own compile classpath.
    implementation(libs.guava)
}

// Attach the Mockito Java agent to all local unit test tasks (Debug, Release, etc.)
tasks.withType<Test>().configureEach {
    jvmArgs("-javaagent:${mockitoAgent.asPath}")
}