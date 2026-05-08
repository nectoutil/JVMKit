plugins {
    kotlin("jvm")
    id("maven-publish")
}

dependencies {
    testImplementation(kotlin("test"))
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            groupId    = "org.nectoutil"
            artifactId = "necto-cli"
            version    = project.version.toString()
            from(components["java"])
            pom {
                name.set("Necto CLI")
                description.set("CLI framework for JVM — idiomatic Java, Kotlin, and Groovy APIs")
                url.set("https://github.com/nectoutil/JVMKit")
            }
        }
    }
}
