# Day 5: 데크와 우선순위 큐 (Deque and Priority Queue)
**📖 교재**: 자바 알고리즘 인터뷰 Chapter 10

## 🎯 학습 목표
- **박상길 교재를 본격적으로 풀기 전 준비 단계**로 기본기 완전 정복
- 데크(Deque)의 양방향 특성과 ArrayDeque 활용법 체득
- 우선순위 큐(Priority Queue)와 힙(Heap) 구조 완전 이해
- **자주 까먹는 자바 문법**과 **컬렉션 프레임워크** 손에 익히기
- **핵심 개념과 패턴** 체득 후 실제 교재 102문제에 도전할 수 있는 실력 구축

## 📚 핵심 학습 내용
- **핵심 개념**: ArrayDeque, PriorityQueue, 힙 구조
- **자바 문법**: Comparator 작성, 람다식
- **메소드 활용**: addFirst/Last, Comparator.comparing
- **기본기 문제**: 슬라이딩 윈도우 최댓값, K번째 큰 수, Top K 빈도 (⭐ 쉬움)

## 🏗️ 파일 구조
```
day05/
├── README.md              # 📖 학습 가이드 (현재 파일)
├── Day05Concepts.java     # 🧠 핵심 개념 검증 (15문제)
├── Day05Syntax.java       # ⚙️ 자바 문법 연습 (17문제)
├── Day05Methods.java      # 🔧 메소드 활용 연습 (17문제)
├── Problem1.java          # 🎯 슬라이딩 윈도우 최댓값 (⭐ 쉬움)
├── Problem2.java          # 🎯 K번째 큰 요소 찾기 (⭐ 쉬움)
└── Problem3.java          # 🎯 Top K 빈도 요소 (⭐ 쉬움)
```

> 💡 **연습 문제 특징**: **모든 쉬운 기본기 문제**로만 구성
> - ⭐ 쉬움: 자바 문법과 기본 개념만 확인하는 수준
> - 어려운 문제는 **박상길 교재에서 별도로 진행**

## 📚 핵심 개념

### 1. 데크 (Deque) - Double-ended Queue
```java
// ArrayDeque 사용 (권장)
Deque<Integer> deque = new ArrayDeque<>();

// 앞쪽 삽입/제거
deque.addFirst(1);     // 앞에 추가
deque.removeFirst();   // 앞에서 제거
deque.peekFirst();     // 앞 요소 조회

// 뒤쪽 삽입/제거  
deque.addLast(2);      // 뒤에 추가
deque.removeLast();    // 뒤에서 제거
deque.peekLast();      // 뒤 요소 조회
```

### 2. 우선순위 큐 (Priority Queue)
```java
// 기본 (최소 힙)
PriorityQueue<Integer> minHeap = new PriorityQueue<>();

// 최대 힙
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

// 커스텀 Comparator
PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> a.length() - b.length());

// 기본 연산
pq.offer(element);     // 삽입
pq.poll();             // 최우선순위 제거
pq.peek();             // 최우선순위 조회
```

## ⏰ 학습 시간표 (총 2시간)
```
📚 30분: 개념 익히기
├── Day05Concepts.java 실행 (assert 검증)
├── Day05Syntax.java 실행 (문법 숙련)  
└── Day05Methods.java 실행 (메소드 체득)

🎯 90분: 쉬운 기본기 연습 문제 풀이
├── 60분: 개념 확인용 쉬운 문제 3개 해결
└── 30분: 자바 문법 복습 (부담 없는 난이도)

🔍 필수 확인 사항
├── javac -cp src/main/java src/main/java/day05/*.java (컴파일 에러 없는지 확인)
├── java -ea -cp src/main/java day05.Day05Concepts (assertion 통과)
├── java -ea -cp src/main/java day05.Day05Syntax (문법 테스트 통과)
└── java -ea -cp src/main/java day05.Day05Methods (메소드 테스트 통과)
```

## 🔥 기본기 연습 문제 (⭐ 쉬움)

### Problem1.java: 슬라이딩 윈도우 최댓값 (Sliding Window Maximum)
**🎯 목표**: Deque를 활용한 슬라이딩 윈도우 패턴 학습
- 크기가 k인 윈도우에서 각 위치의 최댓값 구하기
- ArrayDeque를 이용한 단조 큐 패턴 연습

### Problem2.java: K번째 큰 요소 (K-th Largest Element)  
**🎯 목표**: PriorityQueue를 활용한 상위 K개 패턴 학습
- 최소힙을 사용하여 K번째로 큰 요소 찾기
- 다양한 힙 활용법 비교 학습

### Problem3.java: Top K 빈도 요소 (Top K Frequent Elements)
**🎯 목표**: HashMap + PriorityQueue 조합 패턴 학습
- 빈도 계산 후 상위 K개 추출
- Map과 힙을 조합한 실용적 패턴 연습

## 🔧 실행 명령어

### 📋 일일 학습 루틴
```bash
# 1. 컴파일 에러 체크 (필수 첫 단계!)
javac -cp src/main/java src/main/java/day05/*.java

# 2. 개념 검증 (assertion 활성화 필수!)
java -ea -cp src/main/java day05.Day05Concepts
java -ea -cp src/main/java day05.Day05Syntax  
java -ea -cp src/main/java day05.Day05Methods

# 3. 기본기 연습 문제 풀이
java -cp src/main/java day05.Problem1
java -cp src/main/java day05.Problem2
java -cp src/main/java day05.Problem3

# 4. 전체 빌드 확인
./gradlew build

# 5. 다음 날 준비
ls src/main/java/day06/
```

## ✅ 체크리스트
- [ ] **컴파일 에러 0개**: `javac -cp src/main/java src/main/java/day05/*.java`
- [ ] **Day05Concepts.java**: 15개 개념 검증 문제 100% 통과
- [ ] **Day05Syntax.java**: 17개 자바 문법 문제 100% 통과  
- [ ] **Day05Methods.java**: 17개 메소드 활용 문제 100% 통과
- [ ] **Problem1.java**: 슬라이딩 윈도우 최댓값 구현 완료
- [ ] **Problem2.java**: K번째 큰 요소 찾기 구현 완료
- [ ] **Problem3.java**: Top K 빈도 요소 구현 완료
- [ ] **패키지 경로 통일**: `package day05;` 정확히 명시
- [ ] **실행 가능한 main 메소드**: 각 파일별로 독립 실행 가능

> ⚠️ **경고**: 컴파일 에러가 하나라도 있으면 해당 Day는 미완성으로 간주!

## 🚀 다음 단계
Day 6에서는 해시 테이블(Hash Tables)에 대해 학습합니다.

---

**🎉 Day 5 완주 후**: ArrayDeque와 PriorityQueue의 모든 핵심 메소드를 체득하고, 슬라이딩 윈도우와 Top K 패턴을 완전히 이해한 상태가 됩니다!