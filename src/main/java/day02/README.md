# Day 2: 배열 (Arrays)
**📖 교재**: 자바 알고리즘 인터뷰 Chapter 7

## 🎯 학습 목표
- 자바에서 배열의 기본 개념과 활용법 완전 정복
- Arrays 클래스의 모든 주요 메소드 실전 활용
- 투 포인터, 슬라이딩 윈도우 등 배열 알고리즘 패턴 습득

## 📚 핵심 개념

### 1. 배열 기초
```java
// 배열 선언과 초기화
int[] arr1 = new int[5];           // 크기 5, 기본값 0
int[] arr2 = {1, 2, 3, 4, 5};      // 리터럴 초기화
int[] arr3 = new int[]{1, 2, 3};   // new 키워드 사용

// 다차원 배열
int[][] matrix = new int[3][4];
int[][] matrix2 = {{1, 2}, {3, 4}};
```

### 2. 투 포인터 (Two Pointers) 패턴
```java
// 정렬된 배열에서 두 수의 합 찾기
public boolean twoSum(int[] arr, int target) {
    int left = 0, right = arr.length - 1;
    
    while (left < right) {
        int sum = arr[left] + arr[right];
        if (sum == target) return true;
        else if (sum < target) left++;
        else right--;
    }
    return false;
}
```

### 3. 슬라이딩 윈도우 (Sliding Window) 패턴
```java
// 크기 k인 부분 배열의 최대 합
public int maxSumSubarray(int[] arr, int k) {
    int maxSum = 0, currentSum = 0;
    
    // 첫 번째 윈도우
    for (int i = 0; i < k; i++) {
        currentSum += arr[i];
    }
    maxSum = currentSum;
    
    // 슬라이딩 윈도우
    for (int i = k; i < arr.length; i++) {
        currentSum += arr[i] - arr[i - k];
        maxSum = Math.max(maxSum, currentSum);
    }
    
    return maxSum;
}
```

### 4. Arrays 클래스 주요 메소드
- `Arrays.sort(arr)`: 배열 정렬
- `Arrays.binarySearch(arr, key)`: 이진 탐색
- `Arrays.equals(arr1, arr2)`: 배열 내용 비교
- `Arrays.fill(arr, value)`: 배열 채우기
- `Arrays.copyOf(arr, length)`: 배열 복사
- `Arrays.toString(arr)`: 문자열 변환

## 🏗️ 파일 구성

### 📋 학습 파일
- **Day02Concepts.java**: 배열 핵심 개념 20문제 (투 포인터, 슬라이딩 윈도우, 배열 회전 등)
- **Day02Syntax.java**: 자바 배열 문법 18문제 (선언, 다차원 배열, 참조 vs 복사)
- **Day02Methods.java**: Arrays 클래스 메소드 18문제 (sort, binarySearch, copyOf, fill)

### 🎯 기본기 연습 문제 (⭐ 쉬움)
- **Problem1.java**: 두 수의 합 (Two Sum) - HashMap 활용
- **Problem2.java**: 배열 회전 (Rotate Array) - 3가지 방법 구현
- **Problem3.java**: 중복 제거 (Remove Duplicates) - 투 포인터 활용

## ⚡ 실행 방법

### 1. 컴파일
```bash
javac -cp src/main/java src/main/java/day02/*.java
```

### 2. 개념 검증 (assertion 활성화 필수!)
```bash
java -ea -cp src/main/java day02.Day02Concepts
java -ea -cp src/main/java day02.Day02Syntax
java -ea -cp src/main/java day02.Day02Methods
```

### 3. 기본기 연습 문제 풀이
```bash
java -cp src/main/java day02.Problem1
java -cp src/main/java day02.Problem2
java -cp src/main/java day02.Problem3
```

## 📝 주요 알고리즘 패턴

### 1. 투 포인터 (Two Pointers)
- **사용 시기**: 정렬된 배열, 양끝에서 조건 확인
- **시간 복잡도**: O(n)
- **활용**: 두 수의 합, 팰린드롬 검사, 배열 병합

### 2. 슬라이딩 윈도우 (Sliding Window)
- **사용 시기**: 연속된 부분 배열 처리
- **시간 복잡도**: O(n)
- **활용**: 최대/최소 부분 배열, 문자열 패턴 매칭

### 3. 배열 회전 (Array Rotation)
- **핵심**: 전체 뒤집기 → 부분 뒤집기 × 2
- **공간 복잡도**: O(1)
- **공식**: `rotate(arr, k)` = `reverse(전체)` + `reverse(0, k-1)` + `reverse(k, n-1)`

### 4. 중복 제거 (Remove Duplicates)
- **핵심**: Read/Write 포인터 분리
- **전제 조건**: 정렬된 배열
- **장점**: In-place 수정으로 메모리 효율성

## 🔧 Arrays 클래스 완전 정복

### 정렬 관련
```java
Arrays.sort(arr);                    // 오름차순 정렬
Arrays.sort(arr, Collections.reverseOrder()); // 내림차순 정렬
Arrays.sort(arr, 0, 5);             // 부분 정렬
Arrays.parallelSort(arr);           // 병렬 정렬 (큰 배열에 효과적)
```

### 검색 관련
```java
int index = Arrays.binarySearch(arr, key);        // 이진 탐색
int index = Arrays.binarySearch(arr, 2, 8, key); // 범위 지정 이진 탐색
```

### 복사 관련
```java
int[] copy = Arrays.copyOf(arr, length);          // 배열 복사
int[] range = Arrays.copyOfRange(arr, from, to); // 범위 복사
System.arraycopy(src, 0, dest, 0, length);      // 시스템 복사
```

### 비교 및 변환
```java
boolean equal = Arrays.equals(arr1, arr2);        // 1차원 배열 비교
boolean deepEqual = Arrays.deepEquals(arr1, arr2); // 다차원 배열 비교
String str = Arrays.toString(arr);                // 문자열 변환
List<Integer> list = Arrays.asList(1, 2, 3);     // 리스트 변환
```

## 💡 성능 최적화 팁

### 1. 메모리 효율성
- 가능한 경우 in-place 수정 사용
- 불필요한 배열 복사 최소화
- 적절한 초기 크기 설정

### 2. 시간 복잡도 최적화
- 정렬된 배열의 특성 활용 (이진 탐색)
- 투 포인터로 중첩 루프 회피
- 슬라이딩 윈도우로 반복 계산 제거

### 3. 가독성과 유지보수성
- Arrays 클래스 메소드 적극 활용
- 의미 있는 변수명 사용 (left, right, writeIndex 등)
- 경계 조건 명확히 처리

## ✅ 체크리스트

### 📚 학습 완료 확인
- [ ] 배열 선언과 초기화 방법 숙지
- [ ] 투 포인터 패턴 이해 및 활용
- [ ] 슬라이딩 윈도우 기법 완전 이해
- [ ] Arrays 클래스 모든 메소드 실습
- [ ] 다차원 배열 활용법 숙지

### 🎯 문제 해결 완료
- [ ] Problem1: 두 수의 합 (3가지 방법)
- [ ] Problem2: 배열 회전 (4가지 방법)
- [ ] Problem3: 중복 제거 (다양한 변형)

### ⚙️ 기술적 검증
- [ ] 모든 파일 컴파일 에러 0개
- [ ] Assertion 테스트 100% 통과
- [ ] 시간/공간 복잡도 분석 능력

## 🚀 다음 단계

Day 2를 완료했다면 다음으로:
1. **Day 3: 연결 리스트** - 포인터 조작과 재귀 패턴
2. **실전 연습**: LeetCode Array 문제들 도전
3. **성능 측정**: 다양한 알고리즘 방법의 실제 성능 비교

---

**💪 완주 목표**: 배열을 자유자재로 다룰 수 있는 수준까지 실력 향상!