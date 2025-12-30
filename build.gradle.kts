plugins {
    `java-library`
    `maven-publish`
//    pmd
//    checkstyle
//    id("fr.brouillard.oss.gradle.jgitver") version "0.10.0-rc03"
//    id("com.github.johnrengelman.shadow") version "7.1.2"


}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}


dependencies {
//    configurations.all {
//        resolutionStrategy.force(libs.commons.codec.get())
//    }

    // Lombok
    compileOnly("org.projectlombok:lombok:1.18.42")
    annotationProcessor("org.projectlombok:lombok:1.18.42")

    testCompileOnly("org.projectlombok:lombok:1.18.42")
    testAnnotationProcessor("org.projectlombok:lombok:1.18.42")
    testImplementation("org.testng:testng:7.11.0")

    implementation("io.rest-assured:kotlin-extensions:5.5.5")
    implementation("io.rest-assured:json-schema-validator:5.5.5")
    implementation("io.rest-assured:rest-assured:5.5.5")
    implementation("com.fasterxml.jackson.core:jackson-databind:2.17.2")
    implementation("org.testng:testng:7.11.0")

//    // Allure dependencies
//    implementation(platform(libs.test.allure.bom))
//    compileOnly(libs.allure.testng)
//    compileOnly(libs.allure.rest.assured)
//
//    // Core dependencies that are essential and should be bundled
//    compileOnly(libs.apache.commons)
//    compileOnly(libs.jackson.databind)
//
//    // Dependencies that should be provided by the consuming project
//    compileOnly(libs.rest.assured)
//    compileOnly(libs.testng)
//    compileOnly(libs.selenium.java)
//    compileOnly(libs.webdrivermanager)
//
//    // Test dependencies
//    testImplementation(libs.rest.assured)
//    testImplementation(libs.jakarta.rs.api)
//    testImplementation(libs.testng)
//    testImplementation(libs.selenium.java)
//    testImplementation(libs.webdrivermanager)
//    testImplementation(libs.allure.testng)
//    testImplementation(libs.allure.rest.assured)
//    testImplementation(libs.secret.manager)
//    testImplementation("com.github.tomakehurst:wiremock-jre8:2.35.1")
//
//    //Agent configuration
//    agent(libs.aspectj.weaver)
}

//pmd {
//    toolVersion = "7.10.0"
//    isConsoleOutput = true
//    rulesMinimumPriority.set(3)
//    ruleSetFiles = files("${project.rootDir}/config/pmd/pmd.xml")
//    ruleSets = listOf()
//}
//
//checkstyle {
//    configFile = file("${project.rootDir}/config/checkstyle/checkstyle.xml")
//}

tasks.test {


    // <<-- REPLACED THIS LINE:
     useTestNG()
    // WITH A suite reference so TestNG loads your testng.xml (listener registration)
//    useTestNG {
//        suites("src/test/resources/testng.xml")
//    }

    maxParallelForks = (Runtime.getRuntime().availableProcessors() / 2).coerceAtLeast(1)
    systemProperty("dataproviderthreadcount", maxParallelForks)

  //  finalizedBy("allureReport")
}


//tasks.register<Exec>("allureReport") {
//    description = "Generate Allure report from test results"
//    group = "reporting"
//
//    workingDir = projectDir
//    commandLine = listOf(
//        "allure", "generate", "./build/allure-results", "--clean"
//    )

//    // Add standard output and error logging
//    standardOutput = System.out
//    errorOutput = System.err
//}