# groupware-back

Java 17 + Spring Boot 기반 그룹웨어 백엔드.  
프론트: [groupware-builder](../groupware-builder) (React + Vite).

## 기술 스택

- Java 17
- Spring Boot 3.2 (MVC, Security, JPA, WebSocket, Mail, Redis)
- Gradle 8.7
- MySQL (스키마: `groupware`)
- Redis (선택, 로컬 미사용 시 설정에서 비활성화 가능)

## 패키지 구조

```
com.company.groupware
├── common          # 공통 설정, 예외 처리, BaseEntity
├── org             # 조직도 (Department, User)
├── approval        # 전자결재 (Approval, ApprovalLine)
├── vacation        # 휴가 (Vacation)
├── attendance      # 출퇴근 (Attendance) + 휴가 API 통합
├── schedule        # 스케줄/캘린더 (Schedule)
├── board           # 게시판 (BoardPost)
├── chat            # 메신저 (WebSocket STOMP)
└── mail            # 메일 (MailService)
```

## 사전 요구 사항

- JDK 17
- MySQL: 스키마 `groupware` 생성, 사용자 `hyunwoo`@`localhost` 권한 부여
- (선택) Redis: 로컬에서 미사용 시 아래 로컬 설정에서 비활성화

## DB 설정

비밀번호는 **저장소에 올리지 않습니다.** 다음 중 하나로 설정하세요.

1. **환경변수**
   ```bash
   export SPRING_DATASOURCE_PASSWORD='tnldnsqlqjs1!'
   ./gradlew bootRun
   ```

2. **로컬 설정 파일 (권장)**
   - `src/main/resources/application-local.example.yml` 내용 참고
   - `application-local.yml` 파일을 만들고 `spring.datasource.password` 설정
   - 해당 파일은 `.gitignore`에 포함되어 있음

최초 실행 시 테이블이 없으면 JPA가 생성하도록 로컬에서만 다음을 오버라이드하세요.

```yaml
# application-local.yml
spring:
  datasource:
    password: '비밀번호'
  jpa:
    hibernate:
      ddl-auto: update
```

## Redis 로컬 비활성화

Redis를 쓰지 않을 경우 `application-local.yml`에서 자동 구성 제외:

```yaml
spring:
  autoconfigure:
    exclude:
      - org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration
```

그 후 `RedisAutoConfiguration`을 참조하는 설정이 있다면 제거하거나 조건부로 변경해야 할 수 있습니다. 현재 기본 설정은 Redis 호스트/포트만 지정되어 있어, Redis 미기동 시 부팅 실패할 수 있음. 로컬에서 Redis를 띄우거나 위 exclude로 비활성화하세요.

## DB 스키마 및 더미 데이터

1. **스키마 생성** (최초 1회)  
   `src/main/resources/db/schema.sql` 을 `groupware` DB에 실행.

2. **더미 데이터 삽입** (선택)  
   `src/main/resources/db/data.sql` 을 실행.  
   - 부서/사용자/전자결재/휴가/출퇴근/일정/게시판 샘플 데이터가 들어갑니다.  
   - 사용자 비밀번호는 모두 `password` (BCrypt 해시 포함).

```bash
mysql -u hyunwoo -p groupware < src/main/resources/db/schema.sql
mysql -u hyunwoo -p groupware < src/main/resources/db/data.sql
```

## 실행

```bash
# 래퍼 생성 (최초 1회, 시스템에 Gradle 설치된 경우)
gradle wrapper

./gradlew bootRun
```

기본 포트: `8080` (환경변수 `SERVER_PORT`로 변경 가능).

## API prefix

- 조직도: `GET /api/org/departments`, `GET /api/org/users`
- 전자결재: `GET /api/approval?requesterId=`, `GET /api/approval/{id}`
- 출퇴근/휴가: `GET /api/attendance/records`, `GET /api/attendance/vacations`
- 스케줄: `GET /api/schedule?ownerId=&start=&end=`
- 게시판: `GET /api/board?boardType=general`, `GET /api/board/{id}`
- WebSocket: `ws://localhost:8080/ws` (STOMP over SockJS)

인증은 아직 미구현. JWT 연동 시 `SecurityConfig`에서 `/api/**` 권한 및 필터 추가 예정.

## 참고

- 요구사항/스펙: `groupware_all_in_one.txt` 및 PDF 가이드
- 프론트 연동: groupware-builder의 API base URL을 `http://localhost:8080`으로 설정
