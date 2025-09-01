package day04;

import java.util.*;

/**
 * Day 4 - 스택과 큐 핵심 개념 연습
 * 스택/큐의 핵심 개념들을 assert로 검증하며 학습
 */
public class Day04Concepts {
    
    public static void main(String[] args) {
        System.out.println("=== Day 4 스택과 큐 핵심 개념 연습 ===");
        
        // 1. Stack LIFO 특성 이해
        assert testStackLIFO() : "문제 1 실패: Stack LIFO 특성";
        System.out.println("✓ 문제 1: Stack LIFO 특성 이해");
        
        // 2. Queue FIFO 특성 이해
        assert testQueueFIFO() : "문제 2 실패: Queue FIFO 특성";
        System.out.println("✓ 문제 2: Queue FIFO 특성 이해");
        
        // 3. Stack vs Deque 성능 비교
        assert testStackVsDeque() : "문제 3 실패: Stack vs Deque";
        System.out.println("✓ 문제 3: Stack vs Deque 성능");
        
        // 4. ArrayDeque vs LinkedList 특성
        assert testArrayDequeVsLinkedList() : "문제 4 실패: ArrayDeque vs LinkedList";
        System.out.println("✓ 문제 4: ArrayDeque vs LinkedList 특성");
        
        // 5. Stack 예외 처리 이해
        assert testStackExceptions() : "문제 5 실패: Stack 예외 처리";
        System.out.println("✓ 문제 5: Stack 예외 처리");
        
        // 6. Queue 예외 처리 이해
        assert testQueueExceptions() : "문제 6 실패: Queue 예외 처리";
        System.out.println("✓ 문제 6: Queue 예외 처리");
        
        // 7. Deque 양방향 접근
        assert testDequeBidirectional() : "문제 7 실패: Deque 양방향 접근";
        System.out.println("✓ 문제 7: Deque 양방향 접근");
        
        // 8. 스택 깊이와 메모리
        assert testStackDepth() : "문제 8 실패: 스택 깊이";
        System.out.println("✓ 문제 8: 스택 깊이와 메모리");
        
        // 9. 큐 순환 구조 이해
        assert testCircularQueue() : "문제 9 실패: 순환 큐";
        System.out.println("✓ 문제 9: 순환 큐 구조");
        
        // 10. Iterator 순회 방향
        assert testIteratorDirection() : "문제 10 실패: Iterator 순회";
        System.out.println("✓ 문제 10: Iterator 순회 방향");
        
        // 11. Stack/Queue 크기 관리
        assert testSizeManagement() : "문제 11 실패: 크기 관리";
        System.out.println("✓ 문제 11: Stack/Queue 크기 관리");
        
        // 12. null 처리 방식
        assert testNullHandling() : "문제 12 실패: null 처리";
        System.out.println("✓ 문제 12: null 처리 방식");
        
        // 13. 동기화 vs 비동기화
        assert testSynchronization() : "문제 13 실패: 동기화";
        System.out.println("✓ 문제 13: 동기화 vs 비동기화");
        
        // 14. Stack clone 동작
        assert testStackClone() : "문제 14 실패: Stack clone";
        System.out.println("✓ 문제 14: Stack clone 동작");
        
        // 15. Queue 구현체별 특성
        assert testQueueImplementations() : "문제 15 실패: Queue 구현체";
        System.out.println("✓ 문제 15: Queue 구현체별 특성");
        
        // 16. peek vs element 차이
        assert testPeekVsElement() : "문제 16 실패: peek vs element";
        System.out.println("✓ 문제 16: peek vs element 차이");
        
        // 17. offer vs add 차이
        assert testOfferVsAdd() : "문제 17 실패: offer vs add";
        System.out.println("✓ 문제 17: offer vs add 차이");
        
        // 18. poll vs remove 차이
        assert testPollVsRemove() : "문제 18 실패: poll vs remove";
        System.out.println("✓ 문제 18: poll vs remove 차이");
        
        // 19. 제네릭 타입 안정성
        assert testGenericTypeSafety() : "문제 19 실패: 제네릭 타입";
        System.out.println("✓ 문제 19: 제네릭 타입 안정성");
        
        // 20. 메모리 효율성 비교
        assert testMemoryEfficiency() : "문제 20 실패: 메모리 효율성";
        System.out.println("✓ 문제 20: 메모리 효율성 비교");
        
        System.out.println("\n🎉 모든 개념 테스트 통과!");
    }
    
    // 1. Stack LIFO 특성
    private static boolean testStackLIFO() {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        
        return stack.pop() == 3 && stack.pop() == 2 && stack.pop() == 1;
    }
    
    // 2. Queue FIFO 특성
    private static boolean testQueueFIFO() {
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        
        return queue.poll() == 1 && queue.poll() == 2 && queue.poll() == 3;
    }
    
    // 3. Stack vs Deque 성능
    private static boolean testStackVsDeque() {
        // ArrayDeque가 Stack보다 빠름
        Deque<Integer> deque = new ArrayDeque<>();
        deque.push(1);
        deque.push(2);
        
        return deque.pop() == 2 && deque.pop() == 1;
    }
    
    // 4. ArrayDeque vs LinkedList 특성
    private static boolean testArrayDequeVsLinkedList() {
        // ArrayDeque는 resize 가능한 배열 기반
        Deque<Integer> arrayDeque = new ArrayDeque<>();
        arrayDeque.addFirst(1);
        arrayDeque.addLast(2);
        
        // LinkedList는 노드 기반
        Deque<Integer> linkedList = new LinkedList<>();
        linkedList.addFirst(1);
        linkedList.addLast(2);
        
        return arrayDeque.removeFirst() == 1 && linkedList.removeFirst() == 1;
    }
    
    // 5. Stack 예외 처리
    private static boolean testStackExceptions() {
        Stack<Integer> stack = new Stack<>();
        try {
            stack.pop(); // EmptyStackException
            return false;
        } catch (EmptyStackException e) {
            return true;
        }
    }
    
    // 6. Queue 예외 처리
    private static boolean testQueueExceptions() {
        Queue<Integer> queue = new LinkedList<>();
        
        // poll()은 null 반환, remove()는 예외 발생
        Integer result1 = queue.poll();
        try {
            queue.remove();
            return false;
        } catch (NoSuchElementException e) {
            return result1 == null;
        }
    }
    
    // 7. Deque 양방향 접근
    private static boolean testDequeBidirectional() {
        Deque<Integer> deque = new ArrayDeque<>();
        deque.addFirst(2);
        deque.addLast(3);
        deque.addFirst(1);
        deque.addLast(4);
        
        return deque.removeFirst() == 1 && deque.removeLast() == 4;
    }
    
    // 8. 스택 깊이와 메모리
    private static boolean testStackDepth() {
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < 1000; i++) {
            stack.push(i);
        }
        return stack.size() == 1000 && stack.peek() == 999;
    }
    
    // 9. 순환 큐 개념
    private static boolean testCircularQueue() {
        // 순환 큐의 기본 개념: 고정 크기에서 head/tail 포인터 이동
        int[] circularArray = new int[5];
        int head = 0, tail = 0, size = 0;
        
        // 삽입
        for (int i = 1; i <= 3; i++) {
            circularArray[tail] = i;
            tail = (tail + 1) % circularArray.length;
            size++;
        }
        
        // 삭제
        int first = circularArray[head];
        head = (head + 1) % circularArray.length;
        size--;
        
        return first == 1 && size == 2;
    }
    
    // 10. Iterator 순회 방향
    private static boolean testIteratorDirection() {
        Deque<Integer> deque = new ArrayDeque<>();
        deque.addFirst(2);
        deque.addFirst(1);
        deque.addLast(3);
        
        Iterator<Integer> iter = deque.iterator();
        return iter.next() == 1 && iter.next() == 2 && iter.next() == 3;
    }
    
    // 11. 크기 관리
    private static boolean testSizeManagement() {
        Stack<Integer> stack = new Stack<>();
        Queue<Integer> queue = new LinkedList<>();
        
        stack.push(1);
        queue.offer(1);
        
        return stack.size() == 1 && queue.size() == 1 && 
               !stack.isEmpty() && !queue.isEmpty();
    }
    
    // 12. null 처리
    private static boolean testNullHandling() {
        // LinkedList는 null 허용, ArrayDeque는 null 불허
        Queue<Integer> linkedQueue = new LinkedList<>();
        linkedQueue.offer(null);
        
        Deque<Integer> arrayDeque = new ArrayDeque<>();
        try {
            arrayDeque.offer(null);
            return false;
        } catch (NullPointerException e) {
            return linkedQueue.poll() == null;
        }
    }
    
    // 13. 동기화
    private static boolean testSynchronization() {
        // Vector 기반 Stack은 동기화됨
        Stack<Integer> stack = new Stack<>();
        
        // ArrayDeque는 비동기화
        Deque<Integer> deque = new ArrayDeque<>();
        
        stack.push(1);
        deque.push(1);
        
        return stack.pop() == 1 && deque.pop() == 1;
    }
    
    // 14. Stack clone
    private static boolean testStackClone() {
        Stack<Integer> original = new Stack<>();
        original.push(1);
        original.push(2);
        
        @SuppressWarnings("unchecked")
        Stack<Integer> cloned = (Stack<Integer>) original.clone();
        
        return cloned.pop() == 2 && original.pop() == 2;
    }
    
    // 15. Queue 구현체별 특성
    private static boolean testQueueImplementations() {
        // LinkedList: 노드 기반, null 허용
        Queue<Integer> linkedQueue = new LinkedList<>();
        linkedQueue.offer(null);
        
        // ArrayDeque: 배열 기반, null 불허, 빠른 양방향 접근
        Deque<Integer> arrayQueue = new ArrayDeque<>();
        arrayQueue.offer(1);
        
        return linkedQueue.poll() == null && arrayQueue.poll() == 1;
    }
    
    // 16. peek vs element
    private static boolean testPeekVsElement() {
        Queue<Integer> queue = new LinkedList<>();
        
        // peek()은 null 반환
        Integer peekResult = queue.peek();
        
        // element()는 예외 발생
        try {
            queue.element();
            return false;
        } catch (NoSuchElementException e) {
            return peekResult == null;
        }
    }
    
    // 17. offer vs add
    private static boolean testOfferVsAdd() {
        // 일반적으로 동일하게 동작하지만, 제한된 큐에서 차이 발생 가능
        Queue<Integer> queue = new LinkedList<>();
        
        boolean offerResult = queue.offer(1);
        boolean addResult = queue.add(2);
        
        return offerResult && addResult && queue.size() == 2;
    }
    
    // 18. poll vs remove
    private static boolean testPollVsRemove() {
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(1);
        
        // poll()로 제거
        Integer pollResult = queue.poll();
        
        // remove()로 빈 큐에서 제거 시도
        try {
            queue.remove();
            return false;
        } catch (NoSuchElementException e) {
            return pollResult == 1;
        }
    }
    
    // 19. 제네릭 타입 안정성
    private static boolean testGenericTypeSafety() {
        Stack<String> stringStack = new Stack<>();
        Queue<Integer> intQueue = new LinkedList<>();
        
        stringStack.push("hello");
        intQueue.offer(42);
        
        return stringStack.pop().equals("hello") && intQueue.poll() == 42;
    }
    
    // 20. 메모리 효율성
    private static boolean testMemoryEfficiency() {
        // ArrayDeque는 배열 기반으로 메모리 효율적
        Deque<Integer> arrayDeque = new ArrayDeque<>();
        
        // LinkedList는 각 노드마다 추가 메모리 필요
        Deque<Integer> linkedDeque = new LinkedList<>();
        
        for (int i = 0; i < 100; i++) {
            arrayDeque.offer(i);
            linkedDeque.offer(i);
        }
        
        return arrayDeque.size() == 100 && linkedDeque.size() == 100;
    }
}