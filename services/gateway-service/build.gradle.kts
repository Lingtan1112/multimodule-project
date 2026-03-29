plugins {
    alias(libs.plugins.spring.boot)
    alias(libs.plugins.dependency.management)
}

dependencies {
    implementation(libs.spring.cloud.starter.gateway)
    implementation(libs.spring.boot.starter.webflux)
    implementation(libs.spring.cloud.starter.loadbalancer)

    // Flyway and DB
    implementation(libs.flyway.core)
    implementation(libs.flyway.database.postgresql)

    implementation(libs.spring.boot.starter.r2dbc)
    runtimeOnly(libs.r2dbc.pg)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)

    testCompileOnly(libs.lombok)
    testAnnotationProcessor(libs.lombok)
    implementation(libs.springdoc.webflux)

    implementation(libs.spring.boot.starter.security)
    implementation(libs.spring.boot.admin.client)

    implementation(project(":shared:common-security-reactive"))
    implementation(project(":shared:common-utils"))

}

dependencyManagement {
    imports {
        mavenBom(libs.spring.cloud.dependencies.get().toString())
    }
}