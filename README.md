# 서울시립대 강의실 찾기 · 백엔드
JDK 17 이상과 Maven 3.9가 필요합니다. 이 폴더에서 실행합니다.

```sh
mvn package
java -jar target/uos-classroom-backend-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo
```

http://localhost:8080/api/health 에서 응답을 확인한 후 프론트를 시작합니다. demo는 메모리 DB를 사용하며 서버를 재시작하면 예시 데이터가 다시 생성됩니다. 시연 대상 날짜는 2026-12-07입니다. 해당 날짜 외의 조회는 등록된 예시 수업이 없어 빈방으로 계산됩니다.

실제 운영은 MySQL에 uos_classroom 데이터베이스를 준비하고 건물, 강의실, 날짜별 수업을 적재합니다. DB_USER와 DB_PASSWORD를 환경변수로 설정하고 demo 옵션 없이 실행합니다. 학교 API 조회 기능에는 UOS_API_KEY가 필요합니다. 학교 API 조회와 MySQL 시간표 적재는 별개입니다.

프론트 개발 서버는 /api 요청을 127.0.0.1:8080으로 전달합니다. 실제 공개 호스팅은 별도로 구성해야 합니다.
