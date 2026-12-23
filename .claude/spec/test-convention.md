---
description: 테스트 종류, 실행 방식, 통합 테스트 작성 규칙. write-test가 읽는다
---

# 테스트 컨벤션

## 종류

- 단위 테스트: Spring과 DB를 띄우지 않는다. `test` 태스크로 돈다
- 통합 테스트: Spring이나 DB를 띄운다. 클래스에 `@Tag("integration")`을 붙인다. `test`에서는 빠지고 `integrationTest` 태스크로만 돈다
- 단위 테스트는 `harness run-tests`로, 통합 테스트는 `./gradlew integrationTest --tests {클래스}`로 실행한다. `harness run-tests`는 통합 테스트를 돌리지 않는다
- CI는 `dev` 대상 PR에서 단위 테스트를, `main` 대상 PR에서 통합 테스트까지 돌린다

## 통합 테스트

- DB는 Testcontainers PostgreSQL을 쓴다. `TestcontainersConfiguration`을 `@Import`한다

```java
@Tag("integration")
@Import(TestcontainersConfiguration.class)
@SpringBootTest
class GeulkApplicationTests {
```
