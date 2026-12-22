
plugins {
    `maven-publish`
}

publishing {
    publications {

        create<MavenPublication>("spigot") {
            groupId = "de.steamwar"
            artifactId = "spigot"
            version = "1.8"

            artifact("libs/spigot-1.8.8.jar")
        }

        create<MavenPublication>("spigot") {
            groupId = "de.steamwar"
            artifactId = "spigot"
            version = "1.9"

            artifact("libs/spigot-1.9.4.jar")
        }

        create<MavenPublication>("spigot") {
            groupId = "de.steamwar"
            artifactId = "spigot"
            version = "1.10"

            artifact("libs/paper-1.10.2.jar")
        }

        create<MavenPublication>("spigot") {
            groupId = "de.steamwar"
            artifactId = "spigot"
            version = "1.12"

            artifact("libs/paper-1.12.2.jar")
        }        

        create<MavenPublication>("spigot") {
            groupId = "de.steamwar"
            artifactId = "spigot"
            version = "1.15"

            artifact("libs/paper-1.15.2.jar")
        }

        create<MavenPublication>("spigot") {
            groupId = "de.steamwar"
            artifactId = "spigot"
            version = "1.19"

            artifact("libs/paper-1.19.3.jar")
        }

        create<MavenPublication>("spigot") {
            groupId = "de.steamwar"
            artifactId = "spigot"
            version = "1.20"

            artifact("libs/paper-1.20.1.jar")
        }

        create<MavenPublication>("spigot") {
            groupId = "de.steamwar"
            artifactId = "spigot"
            version = "1.21.6"

            artifact("libs/paper-1.21.6.jar")
        }

        create<MavenPublication>("axiom") {
            groupId = "de.steamwar"
            artifactId = "axiompaper"
            version = "RELEASE"

            artifact("libs/axiompaper.jar")
        }

        create<MavenPublication>("fawe") {
            groupId = "de.steamwar"
            artifactId = "fastasyncworldedit"
            version = "1.21"

            artifact("libs/fastasyncworldedit-1.21.6.jar")
        }
        create<MavenPublication>("fawe") {
            groupId = "de.steamwar"
            artifactId = "fastasyncworldedit"
            version = "1.18"

            artifact("libs/fastasyncworldedit-1.19.3.jar")
        }

        create<MavenPublication>("we") {
            groupId = "de.steamwar"
            artifactId = "worldedit"
            version = "1.12"

            artifact("libs/worldedit-1.12.2.jar")
        }

                create<MavenPublication>("we") {
            groupId = "de.steamwar"
            artifactId = "worldedit"
            version = "1.15"

            artifact("libs/worldedit-1.15.2.jar")
        }
        

        create<MavenPublication>("velocity") {
            groupId = "de.steamwar"
            artifactId = "velocity"
            version = "RELEASE"

            artifact("libs/velocity.jar")
        }
    }

    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/Killerkuh/SWFAKE")

            credentials {
                username = System.getenv("GITHUB_ACTOR")
                password = System.getenv("GITHUB_TOKEN")
            }
        }
    }
}
