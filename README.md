# applyflow
구인 면접자 기록, 구직 활동 면접 준비 등 관리를 위한 spring boot 기반 프로젝트

tech stack
    - Java 17
    - Spring Boot
    - Spring Data JPA
    - MYSQL
    - Docker Compose
    - Gradle

Feature
    - 회사 등록
    - 회사 목록 조회
    - 회사 상세 조회


COMPANY
POST    | /api/companies       | 회사등록
GET     | /api/companies       | 회사 목록 조회
GET     | /api/companies/{id}  | 회사 상세 조회
DELETE  | /api/companies/{id}

JOB POSTING
POST    | /api/job-postings         | 채용공고 등록
GET     | /api/job-postings         | 채용공고 목록 조회
GET     | /api/job-postings/{id}    | 채용고옥 상세 조회

APPLICATION
POST    | /api/applications             | 지원내역 등록
GET     | /api/applications             | 지원내역 목록 조회
PATCH   | /api/applications/{id}/status | 지원상태