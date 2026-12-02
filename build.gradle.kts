plugins {
    kotlin("jvm") version "2.5.0" apply false
}

tasks {
    delete {
        delete("jar")
    }
}
