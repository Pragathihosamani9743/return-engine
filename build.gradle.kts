plugins {
    id("org.jetbrains.kotlin.jvm") version "1.9.25"
    id("org.jetbrains.kotlin.plugin.allopen") version "1.9.25"
    id("com.google.devtools.ksp") version "1.9.25-1.0.20"
    id("io.micronaut.application") version "4.6.2"
    id("com.gradleup.shadow") version "8.3.9"
    id("io.micronaut.test-resources") version "4.6.2"
    id("io.micronaut.aot") version "4.6.2"
    id("java-test-fixtures")
}

version = "0.1"
group = "com.returnengine"

val kotlinVersion: String by project

repositories {
    mavenCentral()
}

dependencies {


// ---------- Micronaut Annotation Processors ----------
    ksp("io.micronaut.data:micronaut-data-document-processor")
    ksp("io.micronaut:micronaut-http-validation")
    ksp("io.micronaut.serde:micronaut-serde-processor")

// ---------- Micronaut Core ----------
    implementation("io.micronaut.kotlin:micronaut-kotlin-runtime")
    implementation("io.micronaut.serde:micronaut-serde-jackson")

// ---------- Database ----------
    implementation("io.micronaut.data:micronaut-data-mongodb")
    runtimeOnly("org.mongodb:mongodb-driver-sync")

// ---------- Kafka ----------
    implementation("io.micronaut.kafka:micronaut-kafka")

// ---------- Kotlin ----------
    implementation("org.jetbrains.kotlin:kotlin-reflect:$kotlinVersion")
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8:$kotlinVersion")

// ---------- HTTP Client ----------
    compileOnly("io.micronaut:micronaut-http-client")

// ---------- Logging ----------
    runtimeOnly("ch.qos.logback:logback-classic")
    runtimeOnly("com.fasterxml.jackson.module:jackson-module-kotlin")

// ================= TEST DEPENDENCIES =================

// Micronaut HTTP client for tests
    testImplementation("io.micronaut:micronaut-http-client")

// Micronaut Test Core
    testImplementation("io.micronaut.test:micronaut-test-core")

// Kotest
    testImplementation("io.kotest:kotest-runner-junit5:5.9.0")
    testImplementation("io.kotest:kotest-assertions-core:5.9.0")

// Kotest Micronaut Extension
    testImplementation("io.micronaut.test:micronaut-test-kotest5:4.6.2")

// MockK
    testImplementation("io.mockk:mockk:1.13.10")
    testImplementation(testFixtures(project))

    testRuntimeOnly("org.junit.platform:junit-platform-launcher")


}

application {
    mainClass = "com.returnengine.ApplicationKt"
}

java {
    sourceCompatibility = JavaVersion.toVersion("21")
}

graalvmNative.toolchainDetection = false

micronaut {


    runtime("netty")
    testRuntime("junit5")

    processing {
        incremental(true)
        annotations("com.returnengine.*")
    }

    testResources {
        sharedServer = true
    }

    aot {
        optimizeServiceLoading = false
        convertYamlToJava = false
        precomputeOperations = true
        cacheEnvironment = true
        optimizeClassLoading = true
        deduceEnvironment = true
        optimizeNetty = true
        replaceLogbackXml = true
    }

}

tasks.named<io.micronaut.gradle.docker.NativeImageDockerfile>("dockerfileNative") {
    jdkVersion = "21"
}
