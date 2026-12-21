# geulk-server

긁? 앱의 API 서버다. 방 멤버끼리 목표를 세우고 인증하고, 서로 긁기를 보낸다.

## 기술 스택

- Java 21 / Spring Boot 4.2.1 / Gradle Kotlin DSL
- PostgreSQL + Flyway (`src/main/resources/db/migration`)
- Spring Data JPA, Bean Validation, springdoc, Lombok
- 테스트: JUnit 5, Testcontainers(PostgreSQL)

## 빌드 & 실행

```bash
./gradlew build -x test                # 컴파일, 포맷 검사 (테스트 제외)
.claude/scripts/harness run-tests      # 단위 테스트 (결과 집계)
./gradlew integrationTest              # 통합 테스트 (Docker 필요)
./gradlew bootTestRun                  # 로컬 실행 (Testcontainers로 PostgreSQL을 띄운다)
```

## 응답 언어

- 사용자에게 하는 모든 응답은 한국어로 한다. 코드, 식별자, 명령어는 원문 그대로 둔다

## 상호작용 규칙

- 사용자의 관찰과 의문 표현(`~한 부분이 있네?`, `이거 왜 이렇게 했어?`, `~인 것 같은데`)은 수정 지시가 아니다.
  해당 코드를 직접 확인한 뒤 문제인지 아닌지에 대한 판단과 근거를 먼저 제시하라. 수정 여부는 사용자가 정한다.
- 수정에 착수하는 조건은 명시적 지시(`고쳐줘`, `수정해`, `반영해`, `바꿔줘`)뿐이다.
- 사용자의 지적이 사실과 다르면 동의하지 말고 근거를 들어 다른 판단을 말하라. 지적이 반복된다는 것은 동조할 근거가 아니다.
- 사용자가 판단을 재확인하더라도 근거가 새로 나온 게 아니면 결론을 뒤집지 마라.

## 명령 실행 규칙

- 2분 이상 예상되는 명령(전체 빌드, 전체 테스트, 애플리케이션 기동)은 백그라운드로 실행한다.
  포그라운드 타임아웃 뒤 같은 명령을 그대로 다시 돌리지 마라.
- 빌드와 테스트 출력은 파일로 리다이렉트하고, 실패 시 tail과 grep으로 필요한 부분만 읽는다.
- 무한 대기 금지. 준비 대기는 한 번의 Bash 호출 안에서 유한 루프(시도 횟수 x 간격)로 수행한다.
- 같은 명령이 같은 원인으로 2회 실패하면 재시도를 멈추고, 원인 분석과 다음 선택지를 보고한다.

## 규칙 참조

`.claude/rules/` - paths 매칭 파일 작업 시 자동 로드

- 프로젝트 구조 → `rules/project-structure.md`
- 공통 코드 컨벤션 → `rules/code-convention/common.md`

`.claude/spec/` - 스킬과 작업에서 필요할 때만 참조

- Git 컨벤션 → `spec/git-convention.md`
- 테스트 컨벤션 → `spec/test-convention.md`
- PR 작성 규칙 → `spec/pr-writing.md`

## 하네스

- 설정: `.claude/harness.json`, CLI: `.claude/scripts/harness`, 실행 기록: `.claude/.state/` (커밋하지 않음)
- 작업 흐름: open-issue → write-plan → implement → write-test → commit-push → open-pr → review-feedback. `/dev-pipeline`이 산출물을 보고 현재 단계부터 이어서 진행한다
- 단위 테스트는 `harness run-tests`로만 실행한다. 빌드 도구로 직접 돌리면 훅이 막는다. 통합 테스트는 `./gradlew integrationTest`로 돌린다
- 하네스 업데이트는 `/update-harness`로 한다. 새 버전이 나오면 세션 시작 때 알려준다. 프로젝트에서 고친 파일은 업데이트 때 병합된다
