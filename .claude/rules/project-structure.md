---
description: 패키지 구조와 소스, 테스트, 설정 파일 위치
paths:
  - "src/**"
---

# 프로젝트 구조

## 위치

- 루트 패키지: `com.yapp.geulk` (진입점 `GeulkApplication`)
- 소스: `src/main/java/com/yapp/geulk`, 테스트: `src/test/java/com/yapp/geulk`. 테스트는 소스와 같은 패키지에 둔다
- 설정: `src/main/resources/application.yml`에 공통값, `application-{local|dev|prod}.yml`에 프로필별 값을 둔다
- 비밀값은 yml에 적지 않고 환경 변수(`${DB_URL}` 등)로 받는다. 기본값은 local 프로필에만 둔다
