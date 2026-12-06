# 🏋️ FitDiary — 운동 · 식단 · 눈바디 기록 다이어리

오늘 몇 kg을 몇 번 들었는지, 무엇을 몇 kcal 먹었는지, 몸이 어떻게 변했는지를
**하루 단위로 기록하고 캘린더 한 장으로 돌아보는** 개인 웹 다이어리입니다.

JSP/Servlet MVC 구조(직접 만든 `DispatcherServlet` + `HandlerMapping`)와 Oracle DB(JDBC)로 구현한 수업 개인 프로젝트입니다.

---

## 1. 왜 만들었나

운동 기록 앱, 식단 앱, 사진첩을 따로 쓰다 보면 "그날 무엇을 했는지"가 흩어집니다.
FitDiary는 **날짜 하나를 기준으로 세 가지 기록을 한 화면에 모아** 보여주는 것을 목표로 했습니다.

## 2. 사용 흐름

```
 로그인 ──▶ 이번 달 캘린더 ──(날짜 클릭)──▶ 그날의 기록
                │                              ├─ 운동 : 종목별 세트(무게 × 횟수)
                │                              ├─ 식단 : 아침/점심/저녁/간식 + 칼로리 합계
                │                              └─ 눈바디 : 사진, 체중, 메모
                ├─▶ 운동 검색 (종목명으로 지난 기록 + 최고 무게)
                └─▶ 눈바디 목록 ──▶ 두 날짜 비교 (체중 변화)

 관리자 로그인 ──▶ 회원 목록 / 검색 ──▶ 회원 상세 ──▶ 탈퇴 처리
```

## 3. 기능 요약

| 구분 | 요구사항 ID | 할 수 있는 것 |
|---|---|---|
| 회원 | User-001 ~ 006 | 가입, 로그인/로그아웃, 내 정보 조회·수정, 탈퇴 |
| 관리자 | User-007 · 008 | 일반 회원 목록, 아이디/이름 검색, 회원 탈퇴 처리 |
| 캘린더 | Cal-001 · 002 | 월 이동(이전/다음/오늘), 기록 종류 표시, 날짜별 총 섭취 칼로리 |
| 운동 | Workout-001 ~ 004 | 종목 + 세트 여러 개 등록·수정·삭제, 종목명 검색 |
| 식단 | Diet-001 ~ 004 | 끼니별 음식·칼로리 기록, 끼니별/하루 합계 자동 계산 |
| 눈바디 | Body-001 ~ 005 | 하루 1장 사진 기록, 목록·상세, 두 기록 나란히 비교 |

요청 URI 전체 목록은 [`프로젝트URI정보.txt`](프로젝트URI정보.txt)에 있습니다.

## 4. 개발 환경

| 항목 | 버전 |
|---|---|
| IDE | Eclipse IDE for Enterprise Java and Web Developers |
| Java | JDK 21 |
| WAS | Apache Tomcat 11.0 (Jakarta Servlet 6.0) |
| DB | Oracle Database 23ai Free (JDBC `ojdbc11.jar`) |
| View | JSP + JSTL 3.0 (`jakarta.tags.core`), HTML/CSS/JavaScript |

## 5. 요청 처리 구조 (MVC)

```
브라우저 ─▶ *.do ─▶ DispatcherServlet ─▶ HandlerMapping(URI → Controller)
                                              │
                                   Controller.handleRequest()
                                              │
                               Service ─▶ DAO ─▶ Oracle (PreparedStatement)
                                              │
                             request.setAttribute(...) ─▶ JSP forward
```

| 계층 | 패키지 | 역할 |
|---|---|---|
| Controller | `kr.ac.kopo.controller` | 파라미터 꺼내기, 입력값 검사, 권한 확인, 화면 결정 |
| Service | `kr.ac.kopo.*.service` | 끼니별 합계, 캘린더 칸 만들기, 최고 무게 같은 계산 |
| DAO | `kr.ac.kopo.*.dao` | SQL 실행 (모든 조회·수정·삭제에 `member_id = ?` 조건) |
| VO | `kr.ac.kopo.*.vo` | 화면과 DB 사이에서 값 전달 |
| Util | `kr.ac.kopo.util` | DB 연결, 로그인 확인, 알림 메시지, 세트 입력 처리 |

## 6. DB 테이블

| 테이블 | 내용 | 관계 |
|---|---|---|
| `t_member` | 회원 (type U/A) | - |
| `t_workout` | 운동 종목 (날짜, 종목명) | 회원 1 : N |
| `t_workout_set` | 세트 (세트번호, 무게, 횟수) | 종목 1 : N, 종목 삭제 시 함께 삭제 |
| `t_diet` | 식단 (끼니, 음식명, 칼로리, 사진) | 회원 1 : N |
| `t_body` | 눈바디 (체중, 메모, 사진) | 회원 1 : N, 회원·날짜당 1건 |

회원 탈퇴 시 외래키 `on delete cascade` 로 모든 기록이 함께 지워집니다.
관계도는 [ERD](docs/2_DB설계/ERD.md), 컬럼 단위 설명은 [테이블 정의서](docs/2_DB설계/테이블_정의서.md)에 있습니다.

## 7. 실행 방법

1. **DB 준비** (SQL Developer)
   - `system` 계정으로 [`00_계정생성.sql`](docs/2_DB설계/sql/00_계정생성.sql) 실행 → `fitdiary` 계정 생성
   - `fitdiary` 계정으로 접속해서 [`01_테이블생성.sql`](docs/2_DB설계/sql/01_테이블생성.sql) → [`02_샘플데이터.sql`](docs/2_DB설계/sql/02_샘플데이터.sql) 실행
2. **Eclipse로 가져오기**
   - `File > Import > General > Existing Projects into Workspace` → 이 폴더 선택
   - Servers 탭에서 Tomcat 11에 `FitDiary-WEB-MVC` 추가
3. **접속 정보 확인** : `src/main/java/kr/ac/kopo/util/ConnectionFactory.java` 의 url/user/password
4. **실행** : `http://localhost:8080/FitDiary-WEB-MVC/`

| 시연 계정 | 아이디 / 비밀번호 | 비고 |
|---|---|---|
| 관리자 | `admin` / `admin1234` | 회원 목록으로 이동 |
| 회원 | `user01` / `user1234` | 오늘 날짜에 운동·식단·눈바디 샘플 |
| 회원 | `user02` / `user1234` | 기록 없음 (빈 화면 안내 확인용) |

## 8. 개발 단계

기능 수가 많아서 아래 순서로 나눠서 완성했습니다. 각 단계가 끝날 때마다 화면 시연이 가능합니다.

| 단계 | 범위 | 확인 포인트 |
|---|---|---|
| 1단계 | 회원가입·로그인·로그아웃, 운동 기록 CRUD | MVC 흐름, 세션 로그인, 1:N(종목-세트) 저장 |
| 2단계 | 식단 CRUD, 칼로리 집계, 월별·일별 캘린더 | 여러 테이블을 날짜로 모아 보여주기 |
| 3단계 | 눈바디 기록·비교, 회원정보 수정·탈퇴, 관리자 기능 | 본인 기록 접근 제한, 관리자 권한 분리 |

## 9. 남은 과제

- 이미지 **파일 업로드** (현재는 `webapp/images` 폴더의 파일명을 입력하는 방식)
- 비밀번호 **해시 저장** (현재는 평문 저장, 화면에는 표시하지 않음)

자세한 내용은 [`구현 반영 현황`](docs/1_요구사항/05_구현_반영현황.md)에 정리했습니다.

## 10. 문서

요구사항 정의서부터 DB 설계, API, 개발 규칙까지 작성한 순서대로 [`docs/`](docs/README.md) 폴더에 번호를 붙여 정리했습니다.
