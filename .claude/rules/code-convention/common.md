---
description: 모든 Java 소스에 적용되는 공통 규칙
paths:
  - "src/**/*.java"
---

# 공통 코드 컨벤션

## 포맷팅

- 포맷은 Spotless(google-java-format)가 강제한다. 손으로 맞추지 말고 `./gradlew spotlessApply`를 쓴다
- 커밋할 때 pre-commit 훅이 스테이징된 Java 파일을 자동으로 포맷한다

## JPA 설정

- 스키마는 Flyway 마이그레이션으로만 바꾼다. `ddl-auto`는 `validate`다
- `open-in-view`는 꺼져 있다. 지연 로딩은 트랜잭션 안에서 끝낸다
