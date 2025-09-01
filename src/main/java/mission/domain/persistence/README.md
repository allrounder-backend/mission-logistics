# Persistence Layer 아키텍처

`domain/persistence` 디렉터리는  
**SQL-like (MapTable)** 과 **Graph-like (MapGraph)** 두 가지 데이터 표현 방식을 지원하는 저장 계층입니다.

---

## 🏗️ 계층 설명

### 1. `abstrct/`
- **공통 추상화 계층**
- SQL-like, Graph-like 모두 공통적으로 사용하는 스키마/레코드 기반 클래스 제공

#### 주요 클래스
- **RowSchemaWrapper**
    - 스키마(Enum)와 데이터(Row)를 연결하는 추상 Wrapper
- **ChildSchemaType**
    - 하나의 필드 정의 (ex: `ID`, `NAME`, `X`, `Y`)
    - 여러 CSV 헤더명을 가질 수 있음
- **ParentSchemaType**
    - ChildSchemaType + 실제 값(Object) 보관
- **SchemaTypeImplement (interface)**
    - 모든 스키마 Enum이 구현해야 할 인터페이스

### 2. `table/` (SQL-like 계층)
- 테이블(행/열) 기반 데이터 구조

#### 주요 클래스
- **MapRow**
    - 하나의 레코드(Row)를 표현
    - 내부적으로 `Map<String, MapRowSchema>` 관리
- **MapRowSchema**
    - 여러 스키마(Enum) 조합을 하나의 Row 단위로 통합
- **MapTable**
    - 전체 테이블 구조
    - 내부적으로 `Map<Object, MapRow>` 관리  
      (Key는 특정 필드값, ex: ID)

#### 특징
- SQL 테이블 유사한 정적 데이터 조회에 적합
- 특정 필드 기준으로 인덱싱/검색 최적화 가능

### 3. `graph/` (Graph-like 계층)
- 노드/간선 기반 데이터 구조

#### 주요 클래스
- **RouteRow**
    - CSV 한 줄을 파싱한 단위
    - 시작 노드, 종료 노드, 소요 시간 등의 필드를 보관
- **RouteSchema**
    - RouteRow를 위한 스키마 정의
- **MapGraph**
    - 전체 그래프 구조 (싱글턴)
    - `Map<Integer, MapNode>` 내부 관리
    - `createNodes`, `setNodeRelations`, `getNode` 등 제공
- **MapNode**
    - 그래프의 노드(Vertex)
    - 내부에 `Route (time + nextPlace)` 리스트 보관
    - `afterRoutes`, `prevRoutes` 양방향 연결 지원

#### 특징
- 경로 탐색, 연결 관계 분석 등 동적 연산에 적합
- SQL-like 계층(MapTable)과 달리 **노드 관계성** 중심

---

## ✅ 장점

1. **이중 데이터 표현**
    - `MapTable`: SQL 테이블과 유사 → 조회/정적 데이터 관리 강점
    - `MapGraph`: 노드/간선 관계 → 경로 탐색/동적 구조 강점

2. **스키마 기반 확장성**
    - Enum + Wrapper 설계로 스키마 변경에 유연 대응

3. **모듈화**
    - `abstrct`, `table`, `graph` 디렉토리로 관심사 분리
    - Graph/Table 계층이 독립적이면서도 추상 레이어로 연결됨

---

## ⚠️ 한계

- `Object` 기반 필드 값 관리 → 캐스팅 필요
- Enum 정의 변경 시 코드 수정 불가피, 그러나 그걸 의도하긴 함
- 테이블 + 그래프 병행 관리로 인한 메모리 사용 증가

---

## 🎯 요약

- **`abstrct`** → 공통 추상화 (Schema + Wrapper)
- **`table`** → SQL-like 데이터 구조
- **`graph`** → Graph-like 데이터 구조

즉,  
**정적 데이터 조회는 MapTable**,  
**동적 경로 탐색은 MapGraph**  
에서 담당하도록 설계된 이중 아키텍처입니다.

# 구성 요소만 직접 쓰고 나머지는 GPT로 작성되었습니다.
