-- =============================================================
-- FitDiary 전용 DB 계정 만들기
-- SQL Developer 에서 system(관리자) 계정으로 접속한 뒤 실행한다.
--
-- 수업 예제(hr 계정)에도 t_member 테이블이 있어서,
-- 같은 계정에 만들면 테이블 이름이 겹친다. 그래서 계정을 따로 만든다.
-- =============================================================

-- Oracle 23ai Free / 21c XE 의 기본 컨테이너(FREE, XE)에서
-- c## 없이 일반 계정을 만들 수 있게 해 주는 설정
alter session set "_ORACLE_SCRIPT" = true;

create user fitdiary identified by fitdiary
    default tablespace users
    quota unlimited on users;

grant connect, resource to fitdiary;

-- 확인
select username from all_users where username = 'FITDIARY';

-- -------------------------------------------------------------
-- 만약 위 계정 생성이 안 되는 환경이라면
--  1) 이 파일은 건너뛰고
--  2) ConnectionFactory.java 의 user, password 를 hr 로 바꾼 뒤
--  3) 01_테이블생성.sql 맨 위의 drop 문으로 기존 t_member 를 지우고 실행한다.
--     (수업 예제의 t_member 데이터가 사라지니 주의)
-- -------------------------------------------------------------
