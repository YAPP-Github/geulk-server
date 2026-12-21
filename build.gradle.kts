plugins {
	java
	id("org.springframework.boot") version "4.2.1"
	id("io.spring.dependency-management") version "1.1.7"
	id("com.diffplug.spotless") version "8.12.0"
}

group = "com.yapp"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")
	implementation("org.springframework.boot:spring-boot-starter-flyway")
	implementation("org.springframework.boot:spring-boot-starter-validation")
	implementation("org.springframework.boot:spring-boot-starter-webmvc")
	implementation("org.flywaydb:flyway-database-postgresql")
	implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:3.3.0")
	compileOnly("org.projectlombok:lombok")
	runtimeOnly("org.postgresql:postgresql")
	annotationProcessor("org.projectlombok:lombok")
	testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test")
	testImplementation("org.springframework.boot:spring-boot-starter-flyway-test")
	testImplementation("org.springframework.boot:spring-boot-starter-validation-test")
	testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
	testImplementation("org.springframework.boot:spring-boot-testcontainers")
	testImplementation("org.testcontainers:testcontainers-junit-jupiter")
	testImplementation("org.testcontainers:testcontainers-postgresql")
	testCompileOnly("org.projectlombok:lombok")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
	testAnnotationProcessor("org.projectlombok:lombok")
}

tasks.withType<Test> {
	useJUnitPlatform()
}

// Spring·DB를 띄우는 테스트는 @Tag("integration")으로 분리해 main 대상 PR에서만 돌린다
tasks.test {
	useJUnitPlatform { excludeTags("integration") }
}

tasks.register<Test>("integrationTest") {
	description = "Spring·DB를 띄우는 통합 테스트를 실행합니다."
	group = LifecycleBasePlugin.VERIFICATION_GROUP
	testClassesDirs = sourceSets.test.get().output.classesDirs
	classpath = sourceSets.test.get().runtimeClasspath
	useJUnitPlatform { includeTags("integration") }
	shouldRunAfter(tasks.test)
}

spotless {
	java {
		// Gradle을 띄우는 JDK에 따라 기본 버전이 달라져(17이면 1.x, 21이면 2.x) 로컬과 CI 포맷이 어긋나지 않게 고정한다
		googleJavaFormat("1.28.0")
		removeUnusedImports()
	}
}

// 클론 후 첫 빌드 때 .githooks를 훅 경로로 잡는다. 저장소가 아닌 곳(Docker 빌드, 소스 압축본)에서는 건너뛴다
val isGitRepository = file(".git").exists()
val installGitHooks = tasks.register<Exec>("installGitHooks") {
	onlyIf { isGitRepository }
	commandLine("git", "config", "core.hooksPath", ".githooks")
	isIgnoreExitValue = true
}

tasks.compileJava {
	dependsOn(installGitHooks)
}
