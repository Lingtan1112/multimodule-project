plugins {
    alias(libs.plugins.spring.boot)
    alias(libs.plugins.dependency.management)
}

dependencies {
    implementation(libs.spring.boot.admin.server)
    implementation(libs.spring.boot.starter.web)

//    implementation(project(":shared:common-security"))
//    implementation(project(":shared:common-utils"))

}

