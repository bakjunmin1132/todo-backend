# [프로젝트 보고서] Spring Boot 기반 Todo & Auth 백엔드 시스템

## 1. 프로젝트 개요 및 깃허브 주소
* **프로젝트명:** Spring Boot 기반 Todo & Auth 백엔드 REST API 시스템
* **프로젝트 깃허브 주소:** `https://github.com/bakjunmin1132/todo-backend`
* **개발 기간:** 2026.08.05 ~ 2026.08.09
* **기술 스택:**
    * **Language:** Java 21
    * **Framework:** Spring Boot (3.3.2)
    * **Security & Auth:** Spring Security, JWT (JSON Web Token)
    * **Database & ORM:** H2 Database, Spring Data JPA
    * **Build Tool:** Gradle

---

## 2. 프로젝트 설명 (Project Description)
본 프로젝트는 **Spring Boot와 Java**를 활용하여 개발한 **회원 인증(Auth) 시스템과 할 일 관리(Todo) 도메인**을 다루는 백엔드 REST API 시스템입니다.

* **개발 배경 및 목적:**
  현대 웹 서비스의 표준인 **Stateless(무상태) 인증 구조**를 이해하고 구현하기 위해 제작되었습니다. 세션을 사용하는 전통적인 방식 대신 **JWT(JSON Web Token)**를 도입하여 클라이언트 인증 상태를 안전하고 효율적으로 관리하도록 설계했습니다.
* **핵심 기능:**
    1. **Auth 도메인:** 사용자 회원가입 시 비밀번호를 안전하게 단방향 해시 암호화(`BCrypt`)하며, 로그인 성공 시 사용자 고유 식별값을 담은 JWT 토큰을 발급합니다.
    2. **Todo 도메인:** 로그인된 사용자에 한해 할 일(Todo)의 생성, 조회, 수정, 삭제(CRUD) 기능을 제공하여 개인화된 데이터 관리가 가능하도록 구현했습니다.

---

## 3. 기능 명세서 (Feature Specifications)

| 도메인 | 기능명 (Feature) | HTTP Method | Endpoint | 설명 |
| :--- | :--- | :---: | :--- | :--- |
| **Auth** | 회원가입 | `POST` | `/api/auth/signup` | 사용자 아이디(username)와 비밀번호를 받아 암호화 후 회원 정보 저장 |
| **Auth** | 로그인 (토큰 발급) | `POST` | `/api/auth/login` | 아이디/비밀번호 검증 성공 시 인증용 **JWT 토큰** 생성 및 발급 |
| **Todo** | Todo 생성 | `POST` | `/api/todos` | 로그인된 사용자의 새로운 할 일 항목 생성 (인증 필요) |
| **Todo** | Todo 목록 조회 | `GET` | `/api/todos` | 로그인된 사용자의 전체 할 일 목록 조회 (인증 필요) |
| **Todo** | Todo 수정 | `PUT` | `/api/todos/{id}` | 특정 ID의 할 일 내용 또는 완료 여부 수정 |
| **Todo** | Todo 삭제 | `DELETE` | `/api/todos/{id}` | 특정 ID의 할 일 항목 삭제 |

---

## 4. Auth System 구조 (Spring Security + JWT)

본 시스템은 **Spring Security**와 **JWT**를 결합하여 보안성과 확장성을 높인 인증 구조를 채택했습니다.

* **인증 및 인가 처리 흐름:**
    1. **회원가입 및 로그인:** 사용자가 `/api/auth/login`으로 로그인을 요청하면, 서버는 DB 정보와 대조하여 인증을 수행합니다. 인증 성공 시 `JwtUtil`을 통해 사용자 정보가 포함된 **JWT 토큰**을 발행합니다.
    2. **토큰 기반 요청:** 클라이언트는 이후 API 요청 시 HTTP 헤더에 `Authorization: Bearer <토큰>` 값을 담아 전송합니다.
    3. **필터 검증 (`JwtFilter`):** 들어오는 모든 요청은 `UsernamePasswordAuthenticationFilter` 이전에 실행되는 커스텀 필터인 `JwtFilter`를 거칩니다. 이 필터는 토큰의 유효성을 검증(`validateToken`)합니다.
    4. **SecurityContext 등록:** 토큰이 유효한 경우, 토큰에서 추출한 사용자 정보를 바탕으로 인증 객체(`Authentication`)를 생성하여 Spring Security의 `SecurityContext`에 저장합니다. 이를 통해 서버는 세션 없이도 현재 요청을 보낸 사용자를 식별할 수 있습니다.
    5. **접근 제어 (`SecurityConfig`):** `/api/auth/**` 경로는 인증 없이 누구나 접근(`permitAll`)할 수 있도록 열어두고, 그 외의 모든 API 요청은 유효한 인증 정보가 있을 때만 접근(`authenticated`)하도록 보안 설정이 적용되어 있습니다.