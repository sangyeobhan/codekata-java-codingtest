# Day 6: 해시 테이블 (Hash Tables)
**📖 교재**: 자바 알고리즘 인터뷰 Chapter 11

## 🎯 학습 목표
- 해시 테이블의 동작 원리와 시간복잡도 이해
- HashMap, HashSet, TreeMap, TreeSet 차이점 학습
- 해시를 활용한 효율적인 알고리즘 패턴 습득

## 📚 핵심 개념

### 1. HashMap과 HashSet
```java
// HashMap - Key-Value 저장
Map<String, Integer> map = new HashMap<>();
map.put("key", 1);
map.get("key");
map.containsKey("key");
map.remove("key");

// HashSet - 중복 없는 값 저장
Set<Integer> set = new HashSet<>();
set.add(1);
set.contains(1);
set.remove(1);
```

### 2. TreeMap과 TreeSet (정렬된 자료구조)
```java
// TreeMap - 정렬된 Key-Value
Map<String, Integer> treeMap = new TreeMap<>();

// TreeSet - 정렬된 값들
Set<Integer> treeSet = new TreeSet<>();
```

## 🔥 실습 문제

### 문제 1: 해시맵 디자인 (Design HashMap) ⭐
해시맵을 직접 구현해보세요.

### 문제 2: 보석과 돌 (Jewels and Stones) ⭐
보석에 해당하는 돌의 개수를 세어보세요.

### 문제 3: 중복 문자 없는 가장 긴 부분 문자열 ⭐⭐
중복 문자가 없는 가장 긴 부분 문자열의 길이를 구하세요.

### 문제 4: 상위 K 빈도 요소 (Top K Frequent Elements) ⭐⭐
배열에서 가장 빈번하게 등장하는 k개의 요소를 반환하세요.

## 📊 시간복잡도 비교

| 연산 | HashMap | TreeMap |
|------|---------|---------|
| 삽입 | O(1) | O(log n) |
| 조회 | O(1) | O(log n) |
| 삭제 | O(1) | O(log n) |

## ✅ 체크리스트
- [ ] 해시 충돌 해결 방법 이해
- [ ] HashMap vs TreeMap 특성 파악
- [ ] 빈도 계산 패턴 구현
- [ ] 슬라이딩 윈도우와 해시 조합 활용

## 🚀 다음 단계
Day 7에서는 그래프(Graphs)에 대해 학습합니다.