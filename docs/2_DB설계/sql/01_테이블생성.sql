-- =============================================================
-- FitDiary 테이블, 시퀀스 생성
-- fitdiary 계정으로 접속해서 실행한다. (00_계정생성.sql 먼저)
-- 다시 만들고 싶을 때는 아래 drop 문의 주석을 풀고 먼저 실행
-- =============================================================

/*
drop table t_workout_set;
drop table t_workout;
drop table t_diet;
drop table t_body;
drop table t_member;
drop sequence seq_t_workout_no;
drop sequence seq_t_workout_set_no;
drop sequence seq_t_diet_no;
drop sequence seq_t_body_no;
*/

-- 1. 회원 (U:일반회원, A:관리자)
create table t_member(
    id        varchar2(20)  primary key
    , password  varchar2(100) not null
    , name      varchar2(60)  not null
    , email     varchar2(100) not null
    , phone     varchar2(20)  unique
    , type      char(1)       default 'U' not null
    , reg_date  date          default sysdate
    , constraint ck_t_member_type check (type in ('U', 'A'))
);

-- 2. 운동 종목 (하루에 여러 종목 가능)
create table t_workout(
    no            number(10)    primary key
    , member_id     varchar2(20)  not null
    , workout_date  date          not null
    , name          varchar2(150) not null
    , constraint fk_t_workout_member foreign key(member_id)
        references t_member(id) on delete cascade
);

-- 3. 운동 세트 (종목 하나에 세트 여러 개)
create table t_workout_set(
    no          number(10)  primary key
    , workout_no  number(10)  not null
    , set_no      number(3)   not null
    , weight      number(4,1) default 0 not null
    , reps        number(4)   not null
    , constraint fk_t_workout_set_workout foreign key(workout_no)
        references t_workout(no) on delete cascade
    , constraint ck_t_workout_set_weight check (weight >= 0)
    , constraint ck_t_workout_set_reps check (reps >= 1)
);

-- 4. 식단 (image_name 이 null 이면 화면에 기본 이미지)
create table t_diet(
    no          number(10)    primary key
    , member_id   varchar2(20)  not null
    , diet_date   date          not null
    , meal_type   varchar2(10)  not null
    , food_name   varchar2(150) not null
    , calorie     number(5)     not null
    , image_name  varchar2(100)
    , constraint fk_t_diet_member foreign key(member_id)
        references t_member(id) on delete cascade
    , constraint ck_t_diet_meal check (meal_type in ('아침', '점심', '저녁', '간식'))
    , constraint ck_t_diet_calorie check (calorie >= 0)
);

-- 5. 눈바디 (하루에 한 건 : member_id + body_date 유니크)
create table t_body(
    no          number(10)    primary key
    , member_id   varchar2(20)  not null
    , body_date   date          not null
    , weight      number(4,1)   default 0
    , memo        varchar2(600)
    , image_name  varchar2(100) not null
    , constraint fk_t_body_member foreign key(member_id)
        references t_member(id) on delete cascade
    , constraint uq_t_body_day unique(member_id, body_date)
);

-- 시퀀스
create sequence seq_t_workout_no nocache;
create sequence seq_t_workout_set_no nocache;
create sequence seq_t_diet_no nocache;
create sequence seq_t_body_no nocache;

-- 확인
select table_name from user_tables order by table_name;
