plugins {
    java
    id("org.springframework.boot") version "4.1.0"
    id("io.spring.dependency-management") version "1.1.7"
    id("io.freefair.lombok") version "9.2.0"
}

group = "com.programacion.distribuida"
version = "unspecified"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

extra["springCloudVersion"] = "2025.1.2"

dependencies {
    // REST
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    // Persistencia y BD
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    // PostgreSQL
    implementation("org.postgresql:postgresql")
    runtimeOnly("org.flywaydb:flyway-database-postgresql:12.5.0")
    // CONSUL
    implementation("org.springframework.cloud:spring-cloud-starter-consul-discovery")
    // Load Balancer
    implementation("org.springframework.cloud:spring-cloud-starter-loadbalancer")
    // Rest Client
    implementation("org.springframework.cloud:spring-cloud-starter-openfeign")
    // Resiliencia
    implementation("org.springframework.cloud:spring-cloud-starter-circuitbreaker-resilience4j")
    // Observabilidad Health
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    // Metricas
    runtimeOnly("io.micrometer:micrometer-registry-prometheus")
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.cloud:spring-cloud-dependencies:${property("springCloudVersion")}")
    }
}
tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    options.compilerArgs.add("-parameters")
}