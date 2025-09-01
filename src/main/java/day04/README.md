# Day 4: 스택과 큐 (Stacks and Queues)
**📖 교재**: 자바 알고리즘 인터뷰 Chapter 9

## 🎯 학습 목표
- 스택(Stack)과 큐(Queue)의 특성과 차이점 이해
- 자바 컬렉션 프레임워크의 Stack, Queue 인터페이스 활용
- 스택/큐를 활용한 알고리즘 패턴 학습

## 📚 핵심 개념

### 1. 스택 (Stack) - LIFO (Last In First Out)
```java
// 자바에서 스택 사용법
Stack<Integer> stack = new Stack<>();
stack.push(1);        // 삽입
stack.pop();          // 제거 및 반환
stack.peek();         // 최상단 조회
stack.isEmpty();      // 비어있는지 확인

// Deque를 스택으로 사용 (권장)
Deque<Integer> stack = new ArrayDeque<>();
stack.push(1);
stack.pop();
```

### 2. 큐 (Queue) - FIFO (First In First Out)
```java
// 큐 인터페이스 사용
Queue<Integer> queue = new LinkedList<>();
queue.offer(1);       // 삽입 (add도 가능)
queue.poll();         // 제거 및 반환 (remove도 가능)
queue.peek();         // 맨 앞 요소 조회
queue.isEmpty();      // 비어있는지 확인
```

### 3. 원형 큐 (Circular Queue)
```java
class MyCircularQueue {
    private int[] queue;
    private int head, tail, size;
    
    public MyCircularQueue(int k) {
        this.queue = new int[k];
        this.head = 0;
        this.tail = -1;
        this.size = 0;
    }
}
```

## 🔥 실습 문제

### 문제 1: 유효한 괄호 (Valid Parentheses) ⭐
괄호 문자열이 올바르게 매칭되는지 확인하세요.

**예시:**
```
입력: "()[]{}"
출력: true
```

### 문제 2: 중복 문자 제거 (Remove Duplicate Letters) ⭐⭐⭐
문자열에서 중복 문자를 제거하되, 사전순으로 가장 작은 결과를 만드세요.

### 문제 3: 일일 온도 (Daily Temperatures) ⭐⭐
각 날짜에 대해 더 따뜻한 날이 며칠 후에 오는지 계산하세요.

### 문제 4: 큐를 이용한 스택 구현 (Implement Stack using Queues) ⭐
큐 두 개를 사용해서 스택을 구현하세요.

### 문제 5: 스택을 이용한 큐 구현 (Implement Queue using Stacks) ⭐
스택 두 개를 사용해서 큐를 구현하세요.

## 📊 시간복잡도 비교

| 자료구조 | 삽입 | 삭제 | 조회 | 공간복잡도 |
|----------|------|------|------|------------|
| Stack | O(1) | O(1) | O(1) | O(n) |
| Queue | O(1) | O(1) | O(1) | O(n) |
| Deque | O(1) | O(1) | O(1) | O(n) |

## ✅ 체크리스트
- [ ] Stack과 Queue의 기본 개념 이해
- [ ] 자바 컬렉션 Stack, Queue 인터페이스 활용
- [ ] 괄호 매칭 알고리즘 구현
- [ ] 스택을 이용한 역순 처리 구현
- [ ] 큐를 이용한 BFS 기초 이해
- [ ] 원형 큐 구현
- [ ] 스택과 큐의 상호 변환 구현

## 🚀 다음 단계
Day 5에서는 데크와 우선순위 큐(Deque and Priority Queue)에 대해 학습합니다.