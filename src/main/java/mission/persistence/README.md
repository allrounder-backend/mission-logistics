# Schema 기반 MapTable 아키텍처

이 디렉토리는 데이터 스키마를 코드 레벨에서 구조화해 개발 시 일관성을 확보하고,
**유연한 필드 정의와 조회 방식**을 제공하기 위해 설계된 아키텍처를 담고 있습니다.  
전반적인 목표는 **SQL 테이블과 유사한 필드-값 매핑을 메모리 객체로 재현**하는 것입니다.

---

## 🏗️ 구성 요소

### 1. Helper Class
- **ChildSchemaType**
    - 스키마의 **필드 정의**를 표현
    - 하나의 ChildSchemaType은 **여러 헤더 명**을 가질 수 있음
    - 예: `id`, `place_id` 등

- **ParentSchemaType**
    - `ChildSchemaType`과 실제 데이터를 연결
    - `fieldValue`를 보관하여 런타임 시점의 데이터와 매핑됨

---

### 2. Schema Enum
- **PlaceSchema**, **PositionSchema**
    - 각각의 도메인에 맞는 **스키마 Enum**
    - 내부적으로 Helper class(`ChildSchemaType`)를 사용해 필드 정의를 가짐

- **MapRowSchema**
    - 여러 개의 Schema(Enum) 조합 (예: `PlaceSchema + PositionSchema`)
    - 각 Enum의 필드들을 통합적으로 관리

---

### 3. 데이터 컨테이너
- **MapRow**
    - 하나의 "레코드(Row)" 역할
    - `Map<String, MapRowSchema>` 구조
        - **Key**: 헤더 이름
        - **Value**: `MapRowSchema` 객체
    - Getter/Setter를 통해 값 접근

- **MapTable**
    - 여러 `MapRow`를 모은 "테이블(Table)" 역할
    - `Map<Object, MapRow>` 구조
        - **Key**: `MapRowSchema`의 특정 `fieldValue` (예: ID, NAME)
        - **Value**: `MapRow` 객체

---

## ✅ 장점

1. **유연한 스키마 정의**
    - Enum + Helper Class 조합으로, 동일한 구조를 다양한 스키마에 적용 가능
    - 필드명(`id`, `place_id` 등)이 여러 개여도 자연스럽게 대응 가능

2. **SQL 테이블 유사 모델링**
    - MapRow = 레코드
    - MapTable = 테이블
    - 스키마를 기반으로 데이터를 다루기 때문에 RDB 테이블과 유사한 조작 가능

3. **확장성**
    - 새로운 스키마(예: `UserSchema`, `OrderSchema`) 추가 시 기존 구조를 그대로 활용 가능
    - 비즈니스 로직을 스키마 중심으로 깔끔히 분리 가능

4. **조회 편의성**
    - `Map` 기반이므로 특정 필드(`ID`, `NAME`) 기준 빠른 조회 가능
    - 다양한 Key를 기반으로 인덱싱 전략을 바꿀 수 있음

---

## ⚠️ 한계점

2. **Enum 의존도 증가**
    - 스키마 정의가 Enum에 종속되므로, **동적 스키마** 변경에는 유연하지 않음
    - (예: DB에서 스키마가 바뀌면 코드 수정 필요)
    - **그러나 동적 스키마 변경 필요성이 전혀 없는 미션이라 괜찮다고 판단함**

3. **메모리 사용량**
    - 동일한 객체를 여러 Map에 인덱싱하므로 참조는 공유되지만,  
      Map 계층이 깊어지면 관리 오버헤드가 존재

4. **복잡성 증가**
    - 작은 규모의 데이터 처리에는 다소 과한 구조일 수 있음
    - 단순한 DTO/POJO보다 접근 과정이 길어짐

---

## 🎯 이 아키텍처를 선택한 이유

- **스키마 주도적 설계**: 필드 정의와 데이터를 분리해 관리하고 싶었음
- **확장성 고려**: Place, Position뿐만 아니라 여러 Schema를 조합할 수 있도록 일반화
- **SQL-like 조작**: 메모리 상에서 테이블처럼 다룰 수 있어 직관적임
- **조회 최적화**: 특정 키(ID, NAME 등)를 기준으로 빠르게 검색 가능

---

## 🚀 결론

이 아키텍처는 **스키마 정의를 Enum + Helper class로 명확히 분리**하고,  
**Map 기반 자료구조**로 테이블/레코드 개념을 재현한 것이 특징입니다.

- 작은 규모에서는 다소 복잡할 수 있지만,
- **확장성, 일관성, SQL-like 조작**을 중요하게 여기는 환경에서는 효과적입니다.

# 구성 요소만 직접 쓰고 나머지는 GPT로 작성되었습니다.
