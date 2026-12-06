-- =============================================================
-- 시연용 샘플 데이터
-- 날짜를 sysdate 기준으로 넣어서, 언제 실행해도 이번 달 캘린더에 기록이 보인다.
--
--  관리자 : admin  / admin1234
--  회원   : user01 / user1234  (기록 있음)
--  회원   : user02 / user1234  (기록 없음 → "기록이 없습니다" 안내 확인용)
-- =============================================================

insert into t_member(id, password, name, email, phone, type)
values('admin', 'admin1234', '관리자', 'admin@fitdiary.com', null, 'A');

insert into t_member(id, password, name, email, phone, type)
values('user01', 'user1234', '김민욱', 'user01@fitdiary.com', '010-1111-2222', 'U');

insert into t_member(id, password, name, email, phone, type)
values('user02', 'user1234', '이하늘', 'user02@fitdiary.com', null, 'U');

-- ---------------- 운동 (오늘 : 벤치프레스, 풀업 / 2일 전 : 스쿼트) ----------------
insert into t_workout(no, member_id, workout_date, name)
values(seq_t_workout_no.nextval, 'user01', trunc(sysdate), '벤치프레스');
insert into t_workout_set(no, workout_no, set_no, weight, reps) values(seq_t_workout_set_no.nextval, seq_t_workout_no.currval, 1, 40, 12);
insert into t_workout_set(no, workout_no, set_no, weight, reps) values(seq_t_workout_set_no.nextval, seq_t_workout_no.currval, 2, 50, 10);
insert into t_workout_set(no, workout_no, set_no, weight, reps) values(seq_t_workout_set_no.nextval, seq_t_workout_no.currval, 3, 55, 8);

insert into t_workout(no, member_id, workout_date, name)
values(seq_t_workout_no.nextval, 'user01', trunc(sysdate), '풀업');
insert into t_workout_set(no, workout_no, set_no, weight, reps) values(seq_t_workout_set_no.nextval, seq_t_workout_no.currval, 1, 0, 8);
insert into t_workout_set(no, workout_no, set_no, weight, reps) values(seq_t_workout_set_no.nextval, seq_t_workout_no.currval, 2, 0, 6);

insert into t_workout(no, member_id, workout_date, name)
values(seq_t_workout_no.nextval, 'user01', trunc(sysdate) - 2, '스쿼트');
insert into t_workout_set(no, workout_no, set_no, weight, reps) values(seq_t_workout_set_no.nextval, seq_t_workout_no.currval, 1, 60, 10);
insert into t_workout_set(no, workout_no, set_no, weight, reps) values(seq_t_workout_set_no.nextval, seq_t_workout_no.currval, 2, 70, 8);

insert into t_workout(no, member_id, workout_date, name)
values(seq_t_workout_no.nextval, 'user01', trunc(sysdate) - 5, '벤치프레스');
insert into t_workout_set(no, workout_no, set_no, weight, reps) values(seq_t_workout_set_no.nextval, seq_t_workout_no.currval, 1, 45, 10);
insert into t_workout_set(no, workout_no, set_no, weight, reps) values(seq_t_workout_set_no.nextval, seq_t_workout_no.currval, 2, 50, 8);

-- ---------------- 식단 ----------------
insert into t_diet(no, member_id, diet_date, meal_type, food_name, calorie, image_name)
values(seq_t_diet_no.nextval, 'user01', trunc(sysdate), '아침', '삶은 계란 2개', 150, null);
insert into t_diet(no, member_id, diet_date, meal_type, food_name, calorie, image_name)
values(seq_t_diet_no.nextval, 'user01', trunc(sysdate), '아침', '바나나', 90, null);
insert into t_diet(no, member_id, diet_date, meal_type, food_name, calorie, image_name)
values(seq_t_diet_no.nextval, 'user01', trunc(sysdate), '점심', '닭가슴살 샐러드', 420, 'salad.png');
insert into t_diet(no, member_id, diet_date, meal_type, food_name, calorie, image_name)
values(seq_t_diet_no.nextval, 'user01', trunc(sysdate), '저녁', '닭가슴살 스테이크', 380, 'chicken.png');
insert into t_diet(no, member_id, diet_date, meal_type, food_name, calorie, image_name)
values(seq_t_diet_no.nextval, 'user01', trunc(sysdate) - 2, '점심', '현미밥 정식', 650, null);

-- ---------------- 눈바디 (비교 기능 확인용 2건) ----------------
insert into t_body(no, member_id, body_date, weight, memo, image_name)
values(seq_t_body_no.nextval, 'user01', trunc(sysdate) - 5, 72.4, '운동 시작 첫 주', 'body_sample1.png');
insert into t_body(no, member_id, body_date, weight, memo, image_name)
values(seq_t_body_no.nextval, 'user01', trunc(sysdate), 71.6, '식단 조절 중', 'body_sample2.png');

commit;

select * from t_member;
