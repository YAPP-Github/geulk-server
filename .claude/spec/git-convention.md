---
description: 커밋 메시지, 브랜치 이름, 브랜치 전략 규칙. commit-push, open-issue가 읽는다
---

# Git 컨벤션

## 커밋 메시지

- 형식: `{type}: {내용}(#{이슈번호})` (예: `feat: 방 생성 API 추가(#12)`)
- 내용은 한국어로 40자 이내, 명사형으로 끝낸다. 대상을 나열하지 않는다
- 가운데점 대신 콤마, 긴 대시 대신 짧은 대시를 쓴다
- 본문에는 왜 바꿨는지를 적는다
- 한 커밋에는 한 가지 변경만 담는다

| 타입 | 용도 | 이슈 라벨 |
|---|---|---|
| feat | 기능 추가 | Feat |
| fix | 버그 수정 | Fix |
| hotfix | 배포 중 긴급 수정 | HotFix |
| refactor | 동작 변경 없는 구조 개선 | Refactor |
| docs | 문서 | Docs |
| test | 테스트 추가, 수정 | Test |
| cicd | CI, 배포 설정 | CICD |
| chore | 빌드 설정, 의존성 등 기타 | Chore |
| analysis | 분석, 측정 기록 | Analysis |

## 브랜치

- 전략(1차 배포 전): `main` ← 작업 브랜치. 작업 브랜치는 `main`에서 따고 `main`으로 PR을 연다
- 전략(1차 배포 후): `main`(배포) ← `dev` ← 작업 브랜치. 이때 `dev`를 만들고 하네스 `baseBranch`를 `dev`로 바꾼다
- 보호 브랜치: `main`, `dev`. 직접 push하지 않는다
- 이름: `{type}/{이슈번호}-{slug}` (예: `feat/12-create-room`). slug는 영문 소문자 kebab-case
- 작업 브랜치는 squash merge로 합친다. 1차 배포 후 `dev` → `main`은 merge commit만 쓴다. 여기까지 squash하면 두 브랜치 이력이 갈라져 다음 릴리스 PR에서 충돌이 날 수 있다
- 머지된 작업 브랜치는 자동으로 지워진다
