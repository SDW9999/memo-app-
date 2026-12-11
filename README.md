# 메모 앱

Spring Boot로 만든 메모 앱입니다. 이 저장소에는 Git으로 기록을 남기는 것부터 Docker, 쿠버네티스, AWS 배포, GitHub Actions 자동화까지 하나씩 적용해 가는 과정이 담겨 있습니다.

## 주요 기능

- 메모를 저장하고 최신순으로 봅니다.
- 검색어가 들어간 메모만 골라 봅니다.
- 같은 기능을 REST API로도 제공합니다.

| 요청 | 하는 일 |
|---|---|
| `GET /api/memos` | 메모 목록 |
| `GET /api/memos?q=검색어` | 메모 검색 |
| `POST /api/memos` | 메모 저장 |

## 기술 스택

| 구분 | 사용 기술 |
|---|---|
| 언어 | Java 21 |
| 프레임워크 | Spring Boot 4.2, Spring Data JPA, Thymeleaf |
| DB | H2(기본 실행), MySQL(`mysql` 프로필) |
| 빌드 | Gradle |
| 협업 | Git, GitHub(이슈, Pull Request, 브랜치 보호 규칙) |

## 실행 방법

JDK 21이 설치되어 있어야 합니다.

```
./gradlew bootRun
```

Windows PowerShell에서는 `.\gradlew bootRun`으로 실행합니다. 실행 후 브라우저에서 http://localhost:8080 에 접속합니다.

## 작업 방식

- `main` 브랜치는 보호 규칙으로 직접 push를 막고, 모든 변경은 기능 브랜치와 Pull Request를 거쳐 합칩니다.
- 할 일은 이슈로 먼저 기록하고, Pull Request 본문에 `Closes #번호`를 적어 이슈와 연결합니다.
- 커밋 메시지는 `feat`, `fix`, `docs` 같은 접두어로 시작합니다.

## 배운 점

- 같은 줄을 두 브랜치에서 고쳐 충돌을 만들고, 충돌 표시를 읽어 직접 해결했습니다.
- Pull Request에 줄 단위 코멘트를 남기고 수정 커밋으로 반영하는 흐름을 익혔습니다.