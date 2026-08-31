# 예약 시스템 (Reservation System)

실제 운영 중인 PHP 기반 서비스([koreanplay.kr](https://koreanplay.kr))의 예약 로직을,
백엔드 실무 역량을 검증하기 위해 Spring Boot + JPA로 처음부터 다시 설계·구현한 프로젝트입니다.

## 프로젝트 소개

기존 PHP 프로젝트에서는 예약, 결제, 알림 연동 등을 직접 SQL과 함께 구현했습니다.
이 프로젝트는 같은 도메인(예약 시스템)을 Java/Spring 생태계로 재구현하며,
Entity-Repository-Service-Controller 계층 구조와 JPA 연관관계, 예외 처리를 직접 설계하는 데 집중했습니다.

## 기술 스택

- Java 17
- Spring Boot 4.1.0
- Spring Data JPA (Hibernate)
- MySQL 8.0
- Lombok

## 주요 기능

- **예약 생성**: 슬롯 정원 초과 여부를 검증하여 예약 생성 (`POST /reservations`)
- **예약 목록 조회**: 전체 예약 내역 조회 (`GET /reservations`)
- **예외 처리**: 존재하지 않는 리소스(404), 정원 초과(409) 등 상황별 응답 분리

## API 명세

### 예약 생성

**응답 예시 (200)**
```json
{
    "id": 1,
    "member": { "id": 1, "name": "정회창", "phone": "010-1234-5678", "email": "test@test.com" },
    "slot": {
        "id": 1,
        "date": "2026-09-01",
        "startTime": "10:00:00",
        "currentCount": 1,
        "program": { "id": 1, "title": "숲 체험", "capacityPerSlot": 2 }
    },
    "status": "PENDING",
    "createdAt": "2026-08-26T15:06:35.307521"
}
```

**에러 응답**
| 상황 | 상태코드 | 메시지 |
|---|---|---|
| 존재하지 않는 슬롯/회원 | 404 | "슬롯이 존재하지 않습니다" / "회원이 존재하지 않습니다" |
| 정원 초과 | 409 | "정원이 초과되었습니다" |

### 예약 목록 조회

전체 예약 목록을 배열로 반환합니다.

### 예약 승인

PATCH /reservations/{id}/confirm


예약 상태를 `PENDING` → `CONFIRMED`로 변경합니다.

### 예약 취소

PATCH /reservations/{id}/cancel


예약 상태를 `CANCELLED`로 변경하고, 연결된 슬롯의 현재 예약 인원(`currentCount`)을 1 감소시킵니다.
## ERD

- `Member`: 예약자 정보
- `Program`: 예약 가능한 프로그램(슬롯당 정원 보유)
- `ReservationSlot`: 날짜/시간 단위 예약 슬롯 (현재 예약 인원 관리)
- `Reservation`: 실제 예약 건 (상태: PENDING/CONFIRMED/CANCELLED)

## 실행 방법

1. MySQL에 `reservation_portfolio` 스키마 생성
2. `src/main/resources/application.properties`에 DB 접속 정보 입력
3. `./mvnw spring-boot:run` 또는 IDE에서 `ReservationPortportfolioApplication` 실행
4. `http://localhost:8080/reservations`로 API 호출

## 배운 점

- Spring Data JPA의 연관관계(`@ManyToOne`)와 `save()` 호출 시 실제 생성되는 SQL을 `show-sql`로 직접 확인하며 ORM 동작 원리를 학습
- 의존성 주입(생성자 기반 DI) 구조로 계층 간 결합도를 낮추는 방식을 체득
- 비즈니스 로직(정원 검증)을 Service 계층에 격리하고, 예외 타입에 따라 적절한 HTTP 상태코드로 응답하는 설계 연습
