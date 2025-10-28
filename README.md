# NaverNews 지식 수집 플랫폼 (Spring Boot 3 + JPA + MariaDB)

## 🌟 프로젝트 개요

본 프로젝트는 Spring Boot 3를 사용하여 인공지능 플랫폼 내 지식 관리 기능을 구현하는 과제의 결과물입니다. 외부 **Naver Open API (뉴스 검색)**를 통해 지식 데이터를 수집하고, 이를 MariaDB에 영구적으로 저장하는 시스템을 구축했습니다.

### 주요 기술 스택

* **백엔드 프레임워크:** Spring Boot 3.x
* **데이터베이스:** MariaDB
* **ORM:** Spring Data JPA (Hibernate)
* **외부 연동:** Spring WebFlux (WebClient 사용)
* **빌드 도구:** Gradle
* **개발 언어:** Java 17+ (권장 Java 21)

---

## 🏗️ 아키텍처 및 모듈 구성

프로젝트는 Controller, Service, Repository, Client 계층으로 명확히 분리되어 있습니다.

| 계층/모듈 | 역할 | 주요 컴포넌트 |
| :--- | :--- | :--- |
| **Controller** | 클라이언트 요청 처리 (API 엔드포인트) | `KnowledgeController.java` |
| **Service** | 핵심 비즈니스 로직 (데이터 가공, 트랜잭션 관리) | `KnowledgeService.java` |
| **Client** | Naver Open API 호출 및 응답 처리 | `NaverNewsApiClient.java` |
| **Repository** | MariaDB 데이터 접근 (CRUD) | `KnowledgeNewsRepository.java` (JPA) |
| **Domain** | DB 테이블 매핑 (Entity) | `KnowledgeNews.java` |

---

## 🚀 환경 설정 및 실행 방법

### 1. 데이터베이스 설정 (MariaDB)

`src/main/resources/application.properties` 파일을 열어 데이터베이스 접속 정보를 설정해야 합니다.

```properties
# MariaDB 설정
spring.datasource.url=jdbc:mariadb://localhost:3307/gogoon1?characterEncoding=utf8&useSSL=false
spring.datasource.username=root 
spring.datasource.password=1234 
# ...
