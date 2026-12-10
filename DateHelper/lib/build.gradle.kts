// AI was used to generate the build file as there were many errors trying to get JaCoCo and PIT to work.

import org.gradle.api.tasks.testing.Test
import org.gradle.testing.jacoco.plugins.JacocoTaskExtension
import org.gradle.testing.jacoco.tasks.JacocoReport

plugins {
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
        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildTypes {
        debug {
            enableUnitTestCoverage = true
        }
    }

    testOptions {
        unitTests.all {
            it.useJUnitPlatform()
        }

        unitTests.isReturnDefaultValues = true
    }
}

dependencies {
    val mockitoVersion = "5.14.2"
    val junit5Version = "5.11.3"

    testImplementation(platform("org.junit:junit-bom:$junit5Version"))
    testImplementation("org.junit.jupiter:junit-jupiter")

    // Required for PIT to discover and execute JUnit 5 tests.
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")

    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    testImplementation("org.mockito:mockito-core:$mockitoVersion")
    testImplementation("org.mockito:mockito-junit-jupiter:$mockitoVersion")

    api(libs.commons.math3)
    implementation(libs.guava)
}

pitest {
    junit5PluginVersion.set("1.2.3")
    targetClasses.set(setOf("datehelper.*"))
    targetTests.set(
        setOf(
            "datehelpertest.combinatorialtesting.*",
            "datehelpertest.metamorphictesting.*",
            "datehelpertest.categorypartitiontesting.*"
        )
    )
    jvmArgs.set(
        listOf("-Dpit.skip.parseDate=true")
    )
    excludedTestClasses.set(setOf("datehelpertest.utils.*"))
}

// Production classes only (debug variant). Pointing at one variant avoids
// JaCoCo seeing the same class twice (debug + release copies).
val productionClasses = files(
    layout.buildDirectory.dir("intermediates/javac/debug/compileDebugJavaWithJavac/classes"),
    layout.buildDirectory.dir("tmp/kotlin-classes/debug")
)

// AGP creates its variant tasks (testDebugUnitTest etc.) after this script body
// runs, so everything that refers to them has to wait until afterEvaluate.
afterEvaluate {
    // The Android plugin's own unit-test task; we borrow its classes and classpath.
    val androidUnitTest = tasks.named<Test>("testDebugUnitTest") {
        ignoreFailures = true
    }

    fun registerSuiteCoverage(
        testTaskName: String,
        testClassName: String,
        executionDataFile: String,
        reportName: String,
        coverageTaskName: String
    ) {
        val execFile = layout.buildDirectory.file("jacoco/$executionDataFile")

        // One test task per suite, each writing its own .exec file.
        val suiteTest = tasks.register<Test>(testTaskName) {
            group = "verification"
            description = "Runs $testClassName and collects JaCoCo coverage."

            ignoreFailures = true

            dependsOn("compileDebugUnitTestSources")
            useJUnitPlatform()

            // Lazily reuse the Android test classes + runtime classpath.
            testClassesDirs = files(androidUnitTest.map { it.testClassesDirs })
            classpath = files(androidUnitTest.map { it.classpath })

            filter {
                includeTestsMatching(testClassName)
            }

            extensions.configure<JacocoTaskExtension> {
                setDestinationFile(execFile.get().asFile)
            }

            // Avoid stale data from a previous run of this suite.
            doFirst { execFile.get().asFile.delete() }
        }

        tasks.register<JacocoReport>(coverageTaskName) {
            group = "verification"
            description = "Generates the $reportName JaCoCo report."

            dependsOn(suiteTest, "compileDebugJavaWithJavac")

            executionData.setFrom(execFile)
            classDirectories.setFrom(productionClasses)
            sourceDirectories.setFrom(files("src/main/java", "src/main/kotlin"))

            reports {
                html.required.set(true)
                xml.required.set(true)
                html.outputLocation.set(layout.buildDirectory.dir("reports/jacoco/$reportName"))
            }
        }
    }

    // ---- This was missing: the function above was defined but never called. ----
    registerSuiteCoverage(
        testTaskName = "testCategoryPartition",
        testClassName = "datehelpertest.categorypartitiontesting.CategoryPartitioningTests",
        executionDataFile = "categoryPartition.exec",
        reportName = "categoryPartition",
        coverageTaskName = "jacocoCategoryPartitionReport"
    )

    registerSuiteCoverage(
        testTaskName = "testCombinatorial",
        testClassName = "datehelpertest.combinatorialtesting.CombinatorialTests",
        executionDataFile = "combinatorial.exec",
        reportName = "combinatorial",
        coverageTaskName = "jacocoCombinatorialReport"
    )

    registerSuiteCoverage(
        testTaskName = "testMetamorphic",
        testClassName = "datehelpertest.metamorphictesting.MetamorphicTests",
        executionDataFile = "metamorphic.exec",
        reportName = "metamorphic",
        coverageTaskName = "jacocoMetamorphicReport"
    )

    tasks.register("jacocoAllSuiteReports") {
        group = "verification"
        description = "Generates JaCoCo reports for all three test suites."
        dependsOn("jacocoCategoryPartitionReport", "jacocoCombinatorialReport", "jacocoMetamorphicReport")
    }
}
 