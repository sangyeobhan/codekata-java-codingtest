# Day 3: 연결 리스트 (Linked Lists)
**🎯 목표**: 포인터 조작과 연결 리스트 패턴 마스터  
**📖 교재**: 자바 알고리즘 인터뷰 Chapter 8 - 연결 리스트

---

## 📋 학습 구성 요소

### 📁 파일 구조
```
day03/
├── README.md              # 📖 학습 가이드 (현재 파일)
├── Day03Concepts.java      # 🧠 핵심 개념 검증 (20문제)
├── Day03Syntax.java        # ⚙️ 자바 문법 연습 (18문제)
├── Day03Methods.java       # 🔧 메소드 활용 연습 (18문제)
├── Problem1.java           # 🎯 리스트 뒤집기 (⭐ 쉬움)
├── Problem2.java           # 🎯 두 리스트 병합 (⭐ 쉬움)
└── Problem3.java           # 🎯 중간 노드 찾기 (⭐ 쉬움)
```

### ⏰ 학습 시간표 (총 2시간)
```
📚 30분: 개념 익히기
├── Day03Concepts.java 실행 (ListNode, 투 포인터, 순환 탐지)
├── Day03Syntax.java 실행 (클래스 정의, 참조 변수, null 처리)
└── Day03Methods.java 실행 (노드 생성, 삽입, 삭제, 순회)

🎯 90분: 쉬운 기본기 연습 문제 풀이
├── Problem1.java - 연결 리스트 뒤집기 (40분)
├── Problem2.java - 두 정렬된 리스트 병합 (30분)  
└── Problem3.java - 중간 노드 찾기 (20분)
```

---

## 🧠 핵심 개념

### 1. ListNode 구조 완전 이해
```java
static class ListNode {
    int val;
    ListNode next;
    
    // 다양한 생성자 패턴
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
```

### 2. 투 포인터(Slow-Fast) 패턴
```java
// 중간 노드 찾기, 순환 탐지의 핵심
ListNode slow = head, fast = head;
while (fast != null && fast.next != null) {
    slow = slow.next;        // 1칸씩
    fast = fast.next.next;   // 2칸씩
}
// slow가 중간 지점
```

### 3. 순환 탐지 (Floyd's Algorithm)
```java
boolean hasCycle(ListNode head) {
    ListNode slow = head, fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) return true;  // 순환 발견!
    }
    return false;
}
```

---

## ⚙️ 자바 문법 포인트

### 1. 참조 변수와 null 처리
```java
ListNode node = new ListNode(5);
ListNode ref = node;        // 참조 복사
ListNode copy = new ListNode(node.val); // 새 객체

// 안전한 null 체크
if (node != null && node.next != null) {
    int val = node.next.val;  // NPE 방지
}
```

### 2. 클래스와 생성자
```java
// this 키워드 활용
ListNode(int val, ListNode next) {
    this.val = val;    // 필드와 매개변수 구분
    this.next = next;
}
```

### 3. 가변 인자(varargs) 활용
```java
static ListNode createList(int... values) {
    // values.length로 길이 확인
    // for-each로 순회 가능
}
```

---

## 🔧 메소드 활용 패턴

### 1. 기본 연산 메소드들
```java
// 생성과 조회
static ListNode createNode(int val)
static int getLength(ListNode head)
static boolean contains(ListNode head, int target)

// 삽입과 삭제
static ListNode append(ListNode head, int val)
static ListNode removeFirst(ListNode head)
static ListNode insertAt(ListNode head, int index, int val)

// 고급 연산
static ListNode reverse(ListNode head)
static ListNode findMiddle(ListNode head)
```

### 2. 더미 노드(Dummy Node) 패턴
```java
ListNode dummy = new ListNode(0);
ListNode current = dummy;
// ... 작업 수행
return dummy.next;  // 실제 결과 반환
```

---

## 🎯 기본기 연습 문제 (⭐ 쉬움)

### Problem1: 연결 리스트 뒤집기
- **개념**: 포인터 방향 바꾸기
- **패턴**: prev, current, next 세 포인터 활용
- **예시**: [1,2,3,4,5] → [5,4,3,2,1]

### Problem2: 두 정렬된 리스트 병합
- **개념**: 더미 노드와 투 포인터
- **패턴**: 작은 값을 먼저 연결
- **예시**: [1,2,4] + [1,3,4] → [1,1,2,3,4,4]

### Problem3: 중간 노드 찾기
- **개념**: Slow-Fast 포인터
- **패턴**: fast가 끝에 도달하면 slow가 중간
- **예시**: [1,2,3,4,5] → 3부터 반환

---

## 🔍 실행 명령어

### 📋 일일 학습 루틴
```bash
# 1. 컴파일 에러 체크
javac -cp src/main/java src/main/java/day03/*.java

# 2. 개념 검증 (assertion 필수!)
java -ea -cp src/main/java day03.Day03Concepts
java -ea -cp src/main/java day03.Day03Syntax  
java -ea -cp src/main/java day03.Day03Methods

# 3. 기본기 연습 문제
java -cp src/main/java day03.Problem1
java -cp src/main/java day03.Problem2
java -cp src/main/java day03.Problem3
```

### 🔧 문제 해결 팁
```bash
# NullPointerException 발생 시
- null 체크 로직 확인
- head == null 케이스 처리

# 무한 루프 발생 시  
- while 조건문 재검토
- 포인터 이동 로직 확인

# 순환 리스트 테스트 시
- Floyd's Algorithm 정확히 구현
- slow == fast 비교 조건 확인
```

---

## ✅ 학습 체크리스트

### 🧠 핵심 개념 마스터
- [✅] ListNode 클래스 정의와 생성자 활용
- [✅] 참조 변수와 null 처리 완벽 이해
- [✅] 투 포인터(slow-fast) 패턴 체득
- [✅] 순환 탐지 알고리즘 구현
- [✅] 더미 노드 패턴 활용

### ⚙️ 자바 문법 숙련
- [✅] 클래스 정의와 this 키워드
- [✅] 생성자 오버로딩
- [✅] 가변 인자(varargs) 활용
- [✅] 객체 비교 vs 값 비교
- [✅] 안전한 연쇄 접근(chaining)

### 🔧 메소드 활용 완료
- [✅] 기본 CRUD 연산 메소드
- [✅] 리스트 길이와 인덱스 접근
- [✅] 삽입/삭제/검색 메소드
- [✅] 고급 연산(뒤집기, 병합, 중간 찾기)
- [✅] 테스트용 헬퍼 메소드들

### 🎯 기본기 문제 완료
- [✅] Problem1: 리스트 뒤집기 구현
- [✅] Problem2: 두 리스트 병합 구현  
- [✅] Problem3: 중간 노드 찾기 구현
- [✅] 모든 테스트 케이스 통과
- [✅] 에러 없이 컴파일 및 실행

---

## 🚀 다음 단계

### 🎓 Day 3 완료 후 습득 능력
- ✅ 연결 리스트 자료구조 완전 이해
- ✅ 포인터 조작 기법 마스터
- ✅ 투 포인터 패턴 체득
- ✅ **Day 4: 스택과 큐 학습 준비 완료**

### 📈 다음 학습 계획  
**Day 4: 스택과 큐 (Stacks and Queues)**
- LIFO/FIFO 자료구조 이해
- Stack, Queue, Deque 인터페이스
- 괄호 검증, 스택 계산기 등 응용

---

**🎉 수고하셨습니다! Day 3 연결 리스트 마스터 완료!**