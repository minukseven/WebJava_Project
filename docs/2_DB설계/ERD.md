# ERD

GitHub 에서는 아래 그림이 바로 다이어그램으로 보입니다. (Mermaid)

```mermaid
erDiagram
    T_MEMBER ||--o{ T_WORKOUT : "기록한다"
    T_WORKOUT ||--|{ T_WORKOUT_SET : "세트를 가진다"
    T_MEMBER ||--o{ T_DIET : "기록한다"
    T_MEMBER ||--o{ T_BODY : "하루 1건 기록한다"

    T_MEMBER {
        varchar2 id PK "아이디"
        varchar2 password "비밀번호"
        varchar2 name "이름"
        varchar2 email "이메일"
        varchar2 phone UK "전화번호(선택)"
        char type "U 회원, A 관리자"
        date reg_date "가입일"
    }
    T_WORKOUT {
        number no PK
        varchar2 member_id FK
        date workout_date "운동 날짜"
        varchar2 name "종목명"
    }
    T_WORKOUT_SET {
        number no PK
        number workout_no FK
        number set_no "세트 번호"
        number weight "무게 kg"
        number reps "횟수"
    }
    T_DIET {
        number no PK
        varchar2 member_id FK
        date diet_date "식사 날짜"
        varchar2 meal_type "아침 점심 저녁 간식"
        varchar2 food_name "음식명"
        number calorie "kcal"
        varchar2 image_name "사진(없으면 기본 이미지)"
    }
    T_BODY {
        number no PK
        varchar2 member_id FK
        date body_date "기록 날짜"
        number weight "체중 kg(0이면 미입력)"
        varchar2 memo "메모"
        varchar2 image_name "눈바디 사진"
    }
```

## 관계 정리

| 부모 | 자식 | 관계 | 부모 삭제 시 |
|---|---|---|---|
| t_member | t_workout | 1 : N | 함께 삭제 (회원 탈퇴) |
| t_workout | t_workout_set | 1 : N (최소 1개) | 함께 삭제 (운동 기록 삭제) |
| t_member | t_diet | 1 : N | 함께 삭제 |
| t_member | t_body | 1 : N, (member_id, body_date) 유니크 | 함께 삭제 |

캘린더 화면은 별도 테이블 없이 t_workout, t_diet, t_body 를 날짜로 묶어서 조회합니다. (`DiaryDAOImpl`)
