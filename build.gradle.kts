plugins {
    java
    `java-library`
    signing
    id("com.vanniktech.maven.publish") version "0.36.0"
}

group = "io.github.lumine1909"
version = "0.7.1-java17"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks {
    withType<JavaCompile> {
        options.encoding = "UTF-8"
    }
    test {
        useJUnitPlatform()
    }
    withType<Javadoc> {
        isFailOnError = false
        options.encoding = "UTF-8"
    }
    named<JavaCompile>("compileTestJava") {
        sourceCompatibility = "21"
        targetCompatibility = "21"
    }
}

mavenPublishing {
    coordinates(
        groupId = group as String,
        artifactId = "reflexion",
        version = version as String
    )
    pom {
        name.set("reflexion")
        description.set("A \"fast\" and \"powerful\" lightweight Java reflection library.")
        url.set("https://github.com/Lumine1909/Reflexion")
        licenses {
            license {
                name.set("LGPL License")
                url.set("https://github.com/Lumine1909/Reflexion/blob/main/LICENSE")
            }
        }
        developers {
            developer {
                id.set("Lumine1909")
                name.set("Lumine1909")
                email.set("133463833+Lumine1909@users.noreply.github.com")
            }
        }
        scm {
            connection.set("scm:git:git://github.com/Lumine1909/Reflexion.git")
            developerConnection.set("scm:git:ssh://github.com/Lumine1909/Reflexion.git")
            url.set("https://github.com/Lumine1909/Reflexion")
        }
    }
    signing.useGpgCmd()
    publishToMavenCentral(true)
    signAllPublications()
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(21)
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}
