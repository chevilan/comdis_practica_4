// kotlin
plugins {
    id("java")
    id("application")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("jakarta.xml.ws:jakarta.xml.ws-api:4.0.2")
    implementation("org.apache.cxf:cxf-rt-frontend-jaxws:4.1.3")
    implementation("org.apache.cxf:cxf-rt-transports-http-jetty:4.1.3")
    implementation("org.slf4j:slf4j-simple:2.0.17")
}

application {
    // default main (optional)
    mainClass.set("org.example.Client")
}

tasks.test {
    useJUnitPlatform()
}

tasks.register<JavaExec>("runServer") {
    group = "application"
    description = "Run the Server main"
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("org.example.Server")
    standardInput = System.`in`
}

tasks.register<JavaExec>("runClient") {
    group = "application"
    description = "Run the Client main"
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("org.example.Client")
    standardInput = System.`in`

    doFirst {
        gradle.startParameter.consoleOutput = org.gradle.api.logging.configuration.ConsoleOutput.Plain
    }
}

