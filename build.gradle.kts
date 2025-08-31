plugins {
    kotlin("jvm") version "2.2.0"
    `maven-publish`
}

group = "com.objectzen"
version = "1.0-SNAPSHOT"
val artifact = "objectzen-kotlin-webcore"

repositories {
    mavenCentral()
    mavenLocal()
}

dependencies {
    implementation("io.javalin:javalin:6.7.0")
    implementation("ch.qos.logback:logback-classic:1.5.18")
    implementation("com.googlecode.json-simple:json-simple:1.1.1")
    implementation("com.objectzen:objectzen-kotlin-html:1.0-SNAPSHOT")
    implementation("org.jetbrains.xodus:xodus-openAPI:2.0.1")
    implementation("org.jetbrains.xodus:xodus-entity-store:2.0.1")
    implementation("org.jetbrains.xodus:xodus-environment:2.0.1")
    implementation("org.jetbrains.xodus:xodus-vfs:2.0.1")
    implementation("io.fusionauth:fusionauth-jwt:5.3.3")
    implementation("com.squareup.okhttp3:okhttp:5.1.0")
    runtimeOnly("org.jetbrains.kotlin:kotlin-reflect:2.1.21")

    testImplementation(kotlin("test"))
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            groupId = group.toString()
            artifactId = artifactId
            version = version

            from(components["kotlin"])
        }
    }
    repositories {
        mavenLocal()
    }
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(11)
}