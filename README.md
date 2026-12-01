
# StoreCRM — 다중 매장 고객 관리 시스템

![Java](https://img.shields.io/badge/Java-25-ED8B00)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.0-6DB33F)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1)
![AWS](https://img.shields.io/badge/AWS-EC2-FF9900)
![JUnit](https://img.shields.io/badge/JUnit-5-25A162)
![GitHub Actions](https://img.shields.io/badge/GitHub_Actions-CI-2088FF)

## 1. 프로젝트 소개

StoreCRM은 소상공인이 고객 정보, 방문 기록, 매출, 포인트 및 쿠폰을
통합적으로 관리하고 고객 분석 결과를 마케팅에 활용할 수 있도록
개발한 다중 매장 고객 관리 시스템입니다.

한 명의 사장님이 여러 매장을 관리할 수 있으며,
로그인한 회원의 매장 소유권을 기준으로 데이터를 조회하고 관리합니다.

플랫폼 관리자는 사장님 계정과 매장 연결 현황을 관리합니다.

본 저장소는 최종 팀 프로젝트를 기반으로
발표 이후 테스트 보강 및 오류 개선을 진행한 개인 포트폴리오 저장소입니다.

![StoreCRM 메인 대시보드](docs/images/dashboard.jpeg)

## 2. 프로젝트 개요

| 항목 | 내용 |
| --- | --- |
| 프로젝트명 | StoreCRM |
| 프로젝트 유형 | 최종 팀 프로젝트 |
| 개발 기간 | 2026.10.28 ~ 2026.11.30 |
| 개발 인원 | 5명 |
| 개인 개선 기간 | 2026.11.30 ~ 2026.12.01 |
| 담당 영역 | 회원 인증·인가, 회원 및 매장 관리 |
| 개발 환경 | IntelliJ IDEA, MySQL Workbench, GitHub |
| 배포 환경 | AWS EC2 |

- 팀 프로젝트 배포 주소: [StoreCRM](https://www.crm.n-e.kr/)
- [원본 팀 프로젝트 저장소](https://github.com/sm-k-dev/team1crm)
- [개인 개선 저장소](https://github.com/hhw098-bit/StoreCRM)

※ 배포 주소는 팀 프로젝트 운영 서버이며,
개인 저장소의 추가 개선 사항은 별도로 관리합니다.

## 3. 팀 구성 및 역할

| 담당 | 이름 | 주요 역할 |
| --- | --- | --- |
| 팀장 | 김순민 | 고객 관리, ADMIN, 공통 UI, 기능 통합 |
| 부팀장 | 배수환 | 인프라, 보안, AWS 배포 |
| 팀원 A | **황현우 (본인)** | **인증·인가, 회원 및 매장 관리** |
| 팀원 C | 이재준 | 방문, 포인트, 쿠폰 |
| 팀원 D | 한상희 | 매출 분석, RFM, AI 마케팅 |

## 4. 기술 스택

| 구분 | 사용 기술 |
| --- | --- |
| Language | Java 25 |
| Backend | Spring Boot 4.0.0, Spring MVC |
| Frontend | Thymeleaf, Bootstrap, HTML, CSS, JavaScript |
| Database | MySQL 8, Spring Data JPA |
| Security | Spring Security, Google OAuth2, JWT |
| Password | Argon2, SHA-256 |
| Email | JavaMailSender, Gmail SMTP |
| AI | Spring AI, OpenRouter API |
| Test | JUnit 5, Mockito, H2, Spring Boot Test |
| Build | Gradle |
| Infrastructure | AWS EC2, S3 관련 구성 |
| CI/CD | GitHub Actions |
| Collaboration | Git, GitHub |

## 5. 시스템 아키텍처

```mermaid
flowchart TD
    U["사용자 브라우저"] --> S["Spring Security"]
    A["API Client"] --> S
    S --> C["Spring MVC Controller"]
    C --> SV["Service"]
    SV --> R["Spring Data JPA"]
    R --> DB[("MySQL")]
    SV --> M["Gmail SMTP"]
    SV --> AI["OpenRouter API"]
    S --> G["Google OAuth2"]
    GH["GitHub Actions"] --> EC2["AWS EC2"]
    EC2 -. 서비스 호스팅 .-> S
```

팀 프로젝트에서는 GitHub Actions를 활용하여
빌드·테스트 및 AWS 배포 환경을 구성했습니다.

개인 저장소에서는 CI를 유지하고,
기존 팀 운영 서버에 영향을 주지 않도록 자동 배포(CD)는 비활성화했습니다.

## 6. 주요 서비스 기능

| 기능 | 상세 내용 |
| --- | --- |
| 회원 인증 | 회원가입, 일반 로그인, Google 로그인, 로그아웃 |
| 비밀번호 재설정 | 이메일 기반 일회용 재설정 링크 발급 |
| 매장 관리 | 다중 매장 등록, 선택, 수정, 소유권 검증 |
| 고객 관리 | 고객 등록, 수정, 삭제, 검색, 페이징 |
| 방문 관리 | 고객 방문 및 결제 기록 관리 |
| 포인트·쿠폰 | 포인트 적립 및 쿠폰 관리 |
| 매출 분석 | 기간별 매출 및 방문 현황 분석 |
| RFM 분석 | 고객 이용 패턴을 기반으로 고객 등급 분류 |
| AI 마케팅 | OpenRouter API 기반 마케팅 문구 생성 |
| 플랫폼 관리 | 관리자 계정 및 매장 연결 관리 |
| 개인정보 보호 | 전화번호 마스킹, 고객 정보 제거, 폐업 처리 |

### 주요 서비스 화면

![고객 등록 및 검색·관리](docs/images/customer.png)

![매출 및 고객 분석 대시보드](docs/images/analytics.jpeg)

## 7. 본인 담당 기능

### 7-1. 회원가입 및 로그인

- 일반 회원가입 및 로그인 처리
- 이메일 및 닉네임 중복 검증
- 공통 비밀번호 정책 적용
- Argon2 기반 비밀번호 해싱 정책 연동
- 로그인 상태에 따른 화면 접근 및 메뉴 제어

<table>
  <tr>
    <th>로그인</th>
    <th>회원가입 및 중복 검증</th>
  </tr>
  <tr>
    <td><img src="docs/images/login.png" width="400"></td>
    <td><img src="docs/images/signup.png" width="400"></td>
  </tr>
</table>

### 7-2. Google OAuth2 로그인

- Google 계정을 이용한 소셜 로그인 연동
- Google 인증 회원과 일반 회원의 정보 관리
- OAuth2 인증 성공 이후 로그인 상태 유지
- Spring Security 인증 정보 기반 접근 제어

### 7-3. JWT 인증

- API 로그인 요청을 통한 JWT 발급
- Authorization Bearer 헤더 기반 인증
- JWT 유효성 검증 및 인증 정보 처리
- 인증되지 않은 API 요청 접근 차단

### 7-4. 이메일 기반 비밀번호 재설정

- 이메일 정규화 및 일반 회원 확인
- Google 전용 회원 재설정 대상 제외
- SecureRandom을 활용한 일회용 토큰 생성
- SHA-256 해시 형태로 토큰 저장
- 30분 유효기간 및 5분 이내 재발급 제한
- Gmail SMTP를 활용한 HTML 재설정 메일 발송
- 비밀번호 변경 완료 후 기존 토큰 무효화

### 7-5. 회원 및 매장 접근 제어

- USER(매장 사장님), ADMIN(플랫폼 관리자) 권한 구분
- 본인 소유 매장을 기준으로 접근 권한 확인
- 다른 회원의 매장 접근 및 수정 차단
- 매장 설정 및 소유권 검증 기능 연동

## 8. 핵심 기능 구현

### 8-1. 세션과 JWT 기반 인증 구조

웹 화면과 API 요청의 인증 방식에 맞게
Spring Security의 세션 및 JWT 인증을 구성했습니다.

```mermaid
flowchart TD
    A["로그인 요청"] --> B{"요청 방식"}
    B -->|"웹 화면"| C["일반 로그인 / Google OAuth2"]
    B -->|"API"| D["POST /api/members/login"]
    C --> E["세션 기반 인증"]
    D --> F["JWT 발급"]
    E --> G["회원 전용 화면"]
    F --> H["Bearer Token"]
    H --> I["GET /api/members/me"]
```

| 구분 | 인증 방식 |
| --- | --- |
| 웹 화면 | Session |
| API 로그인 | JWT |
| 소셜 로그인 | Google OAuth2 |

최종 코드에서는 인증 경로에 따라
STATELESS와 IF_REQUIRED 세션 정책을 구분하여 사용합니다.

#### JWT 인증 검증 결과

검증 환경: AWS EC2 팀 배포 서버
검증일: 2026.12.01

| 검증 항목 | HTTP 상태 | 결과 |
| --- | --- | --- |
| JWT 발급 | 200 OK | 정상 발급 |
| 정상 JWT로 회원 조회 | 200 OK | 인증 성공 |
| 변조 JWT로 회원 조회 | 401 Unauthorized | 접근 차단 |
| JWT 없는 회원 조회 | 302 Redirect | 로그인 화면으로 이동 |

미인증 API 요청에서 회원 정보 접근은 차단되지만,
401 대신 302 응답이 반환되는 것을 확인했습니다.

개인 프로젝트의 SecurityConfig에서 API 인증 실패
응답을 분리하도록 수정했으며 컴파일 검증을 완료했습니다.
실제 동작 검증 및 운영 반영은 추후 진행할 예정입니다.

### 8-2. 비밀번호 재설정 토큰 보안

비밀번호 재설정 링크에 사용되는 원본 토큰을
DB에 그대로 저장하지 않고 SHA-256 해시 형태로 저장합니다.

```java
byte[] randomBytes = new byte[32];
secureRandom.nextBytes(randomBytes);

String rawToken = Base64.getUrlEncoder()
        .withoutPadding()
        .encodeToString(randomBytes);

tokens.save(
    new PasswordResetToken(
        member,
        sha256(rawToken),
        now
    )
);
```

```mermaid
flowchart TD
    A["비밀번호 재설정 요청"] --> B["회원 및 재발급 조건 확인"]
    B --> C["SecureRandom 토큰 생성"]
    C --> D["SHA-256 해싱"]
    D --> E[("토큰 해시 DB 저장")]
    E --> F["트랜잭션 커밋"]
    F --> G["원본 토큰이 포함된 이메일 발송"]
    G --> H["사용자 재설정 요청"]
    H --> I["토큰 형식·해시·만료·사용 여부 검증"]
    I --> J["새 비밀번호 해싱 및 변경"]
    J --> K["기존 재설정 토큰 무효화"]
```

토큰 생성 및 저장 단계에서 회원 단위 잠금을 사용하고,
트랜잭션 커밋 이후 재설정 메일을 발송하도록 구성했습니다.

![비밀번호 재설정 이메일](docs/images/password-reset-email.png)

<!-- 새 비밀번호 입력 화면 삽입 -->

### 8-3. 매장 소유권 검증

다중 매장 서비스에서 다른 회원의 매장 ID를 이용한
비인가 접근을 방지하기 위해 서버에서 매장 소유권을 확인합니다.

| HTTP 상태 | 처리 기준 |
| --- | --- |
| 401 Unauthorized | 인증되지 않은 API 요청 |
| 403 Forbidden | 다른 회원 소유 매장 수정 요청 |
| 404 Not Found | 존재하지 않는 매장 수정 요청 |
| 409 Conflict | 폐업 매장 수정 요청 |

화면에서 접근 메뉴를 숨기는 것뿐만 아니라
서버에서도 접근 권한과 매장 상태를 검증합니다.

![매장 정보 및 설정 관리](docs/images/store-settings.png)

## 9. 트러블슈팅

### 9-1. Google 로그인 이후 인증 상태 유지 실패

**문제**

Google 로그인 인증은 성공했지만 회원 전용 화면에 접근할 때
로그인하지 않은 사용자로 인식되는 문제가 발생했습니다.

**원인**

Spring Security의 세션 정책이 STATELESS로 설정되어
웹 로그인 이후 인증 상태를 유지하는 방식과 충돌했습니다.

**해결**

웹 인증에 필요한 세션을 생성할 수 있도록
세션 정책을 IF_REQUIRED로 변경하고 인증 흐름을 정비했습니다.

```java
// Before
SessionCreationPolicy.STATELESS

// After: 웹 인증 세션 정책
SessionCreationPolicy.IF_REQUIRED
```

**결과**

- Google 로그인 이후 인증 상태 유지
- 회원 전용 기능 정상 접근
- 로그인 상태에 따른 화면 메뉴 정상 표시

최종 코드에서는 웹 인증과 API 인증의 요구사항에 따라
세션 정책을 구분하여 적용했습니다.

### 9-2. AWS 환경에서 비밀번호 재설정 메일 발송 실패

**문제**

로컬 환경에서는 비밀번호 재설정 메일이 정상 발송되었지만,
AWS 배포 환경에서는 SMTP 인증 오류가 발생했습니다.

**원인 분석**

- 서버 로그에서 MailAuthenticationException 확인
- 로컬 및 운영 환경의 SMTP 설정 비교
- 운영 환경에 등록한 Gmail 앱 비밀번호의 입력 오류 확인

**해결**

AWS 서비스 실행 환경의 메일 인증 정보를 수정하고,
서비스 재실행 후 메일 발송 여부를 확인했습니다.

**결과**

운영 환경에서도 비밀번호 재설정 메일이
정상적으로 발송되는 것을 확인했습니다.

이 과정에서 동일한 코드라도 실행 환경과 환경변수에 따라
기능 동작에 차이가 발생할 수 있다는 점을 경험했습니다.

## 10. 프로젝트 종료 후 개인 개선

최종 프로젝트 발표 이후 받은 피드백을 바탕으로
인증 및 매장 설정 영역의 테스트를 추가하고
전체 회귀 테스트 과정에서 발견한 결함을 수정했습니다.

### 10-1. 비밀번호 재설정 테스트 12개 추가

파일: `PasswordResetServiceTest.java`

JUnit 5와 Mockito를 활용하여 다음 항목을 검증했습니다.

| 번호 | 검증 항목 |
| --- | --- |
| 1 | 정상적인 미사용 토큰 검증 |
| 2 | 만료된 토큰 사용 차단 |
| 3 | 이미 사용한 토큰 재사용 차단 |
| 4 | 잘못된 토큰 형식 차단 |
| 5 | 등록되지 않은 이메일 발급 차단 |
| 6 | Google 전용 회원 발급 차단 |
| 7 | 5분 이내 재발급 차단 |
| 8 | SHA-256 토큰 해시 저장 형식 검증 |
| 9 | 비밀번호 확인값 불일치 |
| 10 | 비밀번호 정책 위반 |
| 11 | 정상 비밀번호 변경 및 토큰 무효화 |
| 12 | 만료된 토큰으로 비밀번호 변경 차단 |

### 10-2. 매장 설정 테스트 6개 추가

파일: `MySettingsTest.java`

H2 데이터베이스와 JPA 테스트 환경을 활용하여
권한 검증 및 데이터 변경 결과를 확인했습니다.

| 번호 | 검증 항목 |
| --- | --- |
| 1 | 타인 매장 수정 실패 후 데이터 보존 |
| 2 | 존재하지 않는 매장 수정 차단 |
| 3 | 폐업 매장 수정 실패 후 데이터 보존 |
| 4 | 매장 이름 앞뒤 공백 제거 |
| 5 | 포인트 적립률 변경 |
| 6 | 다른 매장 정보 보존 |

`flush()`와 `clear()`를 활용하여 영속성 컨텍스트에
남아 있는 객체뿐만 아니라 DB에 반영된 데이터를 다시 조회하고 검증했습니다.

### 10-3. 월초 방문 데이터 누락 오류 수정

**발견일:** 2026.12.01

**문제**

프로젝트 전체 테스트 실행 중
FakeDataInitializerTest에서 테스트 실패가 발생했습니다.

```text
AssertionFailedError: expected: <6> but was: <5>
```

**원인**

현재 월을 포함한 6개월의 시연용 방문 데이터를 생성해야 하지만,
매월 1일에는 고객별 방문 제외 조건과 미래 날짜 제외 조건이 충돌하여
이번 달 방문 데이터가 생성되지 않았습니다.

**수정 전**

```java
LocalDate date = month.minusMonths(offset)
        .atDay(1 + i % 20);

if (date.isAfter(LocalDate.now(
        ZoneId.of("Asia/Seoul")))) continue;
```

**수정 후**

```java
LocalDate today = LocalDate.now(
        ZoneId.of("Asia/Seoul"));

LocalDate date = month.minusMonths(offset)
        .atDay(1 + i % 20);

if (date.isAfter(today)) {
    date = today;
}
```

**결과**

- 월초 방문 데이터 누락 문제 해결
- 기존 테스트 기대값 6개월 유지
- 실패했던 테스트 재실행 성공
- 전체 회귀 테스트 실패 0개 확인

해당 개선은 방문 날짜의 월초 경계 조건을 대상으로 하며,
방문 시각 및 다른 날짜 경계 조건의 독립적인 검증은 추가 과제로 남겨두었습니다.

[오류 수정 커밋](https://github.com/hhw098-bit/StoreCRM/commit/ed79caa)

## 11. 테스트 검증 결과

### 인증 및 매장 설정 테스트 개선

| 검증 항목 | 개선 전 | 개선 후 |
| --- | ---: | ---: |
| 비밀번호 재설정 전용 테스트 | 0 | 12 |
| 매장 설정 테스트 | 4 | 10 |
| 기타 인증 테스트 | 40 | 40 |
| 전체 인증 관련 테스트 | 44 | 62 |
| 실패 | 0 | 0 |
| 성공률 | 100% | 100% |

**인증 관련 테스트 18개 추가 — 테스트 개수 40.9% 증가**

![인증 및 매장 설정 테스트 62개 성공](docs/images/auth-test-result.png)

### 프로젝트 전체 회귀 테스트

검증일: 2026.12.01

| 항목 | 오류 수정 전 | 오류 수정 후 |
| --- | ---: | ---: |
| 전체 테스트 | 426 | 426 |
| 성공 | 416 | 417 |
| 실패 | 1 | 0 |
| 건너뜀 | 9 | 9 |

- 실행된 테스트 성공률: 100%
- GitHub Actions CI 검증 성공
- MySQL 전용 검증 테스트 9개는 별도 실행 환경이 필요하여 제외

![전체 회귀 테스트 검증 결과](docs/images/all-test-result.png)

※ 테스트 성공률은 실행된 테스트 기준이며,
코드 커버리지 또는 모든 운영 환경 검증 완료를 의미하지 않습니다.

## 12. 프로젝트 구조

```text
src/main/java/com/team1/crm/
  auth/              회원·인증·매장 관리
  customer/          고객 관리·개인정보 처리
  admin/             플랫폼 관리자
  home/              매장 현황 요약
  loyalty/           방문·포인트·쿠폰
  analytics/         매출 분석·RFM·AI
  common/            공통 설정·DTO
  infrastructure/    인프라 관련 구성

src/main/resources/
  templates/         Thymeleaf 화면
  static/            CSS·JavaScript

src/test/            자동화 테스트
docs/                설계·검증 문서
deploy/              배포 설정
```

## 13. 로컬 실행 방법

### 실행 환경

- JDK 25
- MySQL 8
- Gradle Wrapper

`.env.example` 및 환경설정 문서를 참고하여
로컬 개발 환경에 필요한 환경변수를 설정합니다.

실제 비밀키, DB 비밀번호 및 메일 앱 비밀번호는
Git 저장소에 포함하지 않습니다.

개발 프로필은 DB 스키마 변경을 시도할 수 있으므로
공유 또는 운영 DB가 아닌 별도의 로컬 DB를 사용합니다.

### Windows

```powershell
.\gradlew.bat bootRun
```

### macOS / Linux

```bash
./gradlew bootRun
```

### 인증 관련 테스트 실행

```powershell
.\gradlew.bat test --tests "com.team1.crm.auth.*"
```

### 전체 일반 테스트 실행

```powershell
$env:CRM_MYSQL_VERIFICATION = "false"
.\gradlew.bat cleanTest test
```

### 테스트 결과 확인

```powershell
start .\build\reports\tests\test\index.html
```

## 14. 설계 및 기술 문서

- [기존 팀 프로젝트 README](https://github.com/hhw098-bit/StoreCRM/blob/4eac132/README.md)
- [환경설정 안내](docs/ENVIRONMENT_SETUP.md)
- [개발·운영 환경](docs/개발_운영_환경.md)
- [통합 요구사항](docs/architecture/14_요구사항_통합_수정_20261123.md)
- [ERD](docs/architecture/04_SaaS_ERD.md)
- [API 명세](docs/architecture/05_SaaS_API.md)
- [본인 정보 및 매장 수정](docs/architecture/11_본인_정보와_매장_수정.md)
- [JWT 테스트 요청 예제](docs/examples/jwt-test.http)
- [배포 서비스 설정](deploy/crm.service)

## 15. 프로젝트 회고

이번 프로젝트를 통해 기능이 정상적으로 동작하는 것과
안전하게 동작하는 것은 다르다는 점을 경험했습니다.

Spring Security의 인증 흐름과 세션 정책을 확인하고,
JWT 인증, 비밀번호 재설정, 매장 소유권 검증을 구현하고
정비하는 과정에서 웹 서비스의 보안 중요성을 체감했습니다.

또한 프로젝트 종료 이후 피드백을 반영하여 테스트를 보강하고,
전체 회귀 테스트 과정에서 발견한 날짜 경계 조건 오류를
직접 분석하고 개선했습니다.

이를 통해 단순히 기능을 구현하는 데 그치지 않고
코드의 동작 원리와 예외 상황, 데이터 안정성까지
고려하는 개발 역량을 키울 수 있었습니다.

앞으로도 사용자의 관점에서 서비스를 고민하고,
문제의 원인을 이해하며 지속적으로 개선하는 개발자로 성장하고자 합니다.
