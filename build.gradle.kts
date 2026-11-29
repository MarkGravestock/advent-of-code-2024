plugins {
    alias(libs.plugins.kotlin.jvm)
}

sourceSets {
    main {
        kotlin.srcDir("src/main/kotlin")
    }
    test {
        kotlin.srcDir("src/test/kotlin")
    }
}

kotlin {
    jvmToolchain(25)
}

dependencies {
    testImplementation(libs.kotest.assertions.core)
    testImplementation(libs.kotest.assertions.table)
    testImplementation(libs.kotest.runner.junit6)
}

tasks.test {
    useJUnitPlatform()
}

tasks {
    wrapper {
        gradleVersion = "9.9.3"
    }
}
