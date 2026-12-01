# Spring MVC 오후 자습(2) 모범 답안

SB 17기 "Spring MVC: 비지니스 로직" 토픽의 12. 오후 자습(2) "Controller에 수정과 삭제 API 추가하기" 모범 답안입니다.
실습 저장소 [spring-homework-controller](https://github.com/AydenCha/spring-homework-controller)에 아래 네 핸들러 메서드를 더했습니다. Spring Boot 4.1.2, Java 21로 확인했습니다.

| 요청 | 결과 |
|---|---|
| `PATCH /v1/members/1` (Body: x-www-form-urlencoded, `phone=010-1111-2222`) | 200, 수정된 회원 정보 |
| `DELETE /v1/members/1` | 204, 본문 없음 |
| `PATCH /v1/coffees/1` (Body: x-www-form-urlencoded, `korName=바닐라 빈 라떼`, `price=5000`) | 200, 수정된 커피 정보 |
| `DELETE /v1/coffees/1` | 204, 본문 없음 |
