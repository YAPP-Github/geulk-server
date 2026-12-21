plugins {
	// 로컬에 JDK 21이 없어도 toolchain이 자동으로 받아 오게 한다
	id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "geulk"
