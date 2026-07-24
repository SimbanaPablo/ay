plugins {
    id("java")
    id("io.quarkus") version "3.37.2"
    id("io.freefair.lombok") version "9.2.0"
}
group = "com.programacion.taller3"
version = "unspecified"
repositories {
    mavenCentral()
}
java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}
val quarkusVersion = "3.37.2"

dependencies {
    implementation(enforcedPlatform("io.quarkus.platform:quarkus-bom:${quarkusVersion}"))
    // CDI
    implementation("io.quarkus:quarkus-arc")
    // REST
    implementation("io.quarkus:quarkus-rest")
    implementation("io.quarkus:quarkus-rest-jsonb")
    // Persistencia y BD
    implementation("io.quarkus:quarkus-hibernate-orm")
    implementation("io.quarkus:quarkus-hibernate-orm-panache")
    implementation("io.quarkus:quarkus-jdbc-postgresql")

    implementation("org.modelmapper:modelmapper:3.2.6")
    // REST Client + Stork
    implementation("io.quarkus:quarkus-rest-client-jsonb")
    implementation("io.quarkus:quarkus-rest-client")
    implementation("io.quarkus:quarkus-smallrye-stork")
    //-- Service discovery Registro dinamico con CONSUL
    implementation("io.smallrye.reactive:smallrye-mutiny-vertx-consul-client")
    implementation("io.smallrye.stork:stork-service-discovery-consul")
    // Telemetria // Observabilidad (Métricas y Health)
    implementation("io.quarkus:quarkus-micrometer-registry-prometheus")
    implementation("io.quarkus:quarkus-jackson")
    // Health
    implementation("io.quarkus:quarkus-smallrye-health")
    // Resiliencia
    implementation("io.quarkus:quarkus-smallrye-fault-tolerance")

    // Trazas Jaeger
    implementation("io.quarkus:quarkus-opentelemetry")

}
tasks.test {
    useJUnitPlatform()
}
tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    options.compilerArgs.add("-parameters")
}