plugins {
    id("io.github.fallow.java")
    id("io.github.fallow.publish")
}

dependencies {
    api(project(":fallow-codec-common"))
    api(project(":fallow-broker-common"))
    api(libs.lettuce.core)
    testImplementation(platform("org.junit:junit-bom:${libs.versions.junit.get()}"))
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

sourceSets {
    test {
        java.setSrcDirs(listOf("test"))
    }
}

tasks.test {
    useJUnitPlatform()
}

fallowPublish {
    artifactId = "fallow-broker-redis"
}