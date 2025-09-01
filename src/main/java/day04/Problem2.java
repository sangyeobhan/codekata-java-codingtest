package day04;

import java.util.*;

/**
 * 문제 2: 큐를 이용한 스택 구현 (Implement Stack using Queues) ⭐
 * 
 * 큐 두 개를 사용해서 스택을 구현하세요.
 * 스택의 LIFO 특성을 큐의 FIFO 특성으로 구현하는 것이 핵심입니다.
 * 
 * 구현해야 할 메소드:
 * - void push(int x): 원소를 스택 위에 추가
 * - int pop(): 스택의 맨 위 원소를 제거하고 반환
 * - int top(): 스택의 맨 위 원소를 반환 (제거하지 않음)
 * - boolean empty(): 스택이 비어있는지 확인
 */
public class Problem2 {
    
    // TODO: 필요한 멤버 변수를 선언하세요
    // 힌트: Queue 두 개를 사용하는 방법과 Queue 하나만 사용하는 방법이 있습니다
    
    public Problem2() {
        // TODO: 생성자 구현
    }
    
    public void push(int x) {
        // TODO: 구현하세요
        // 힌트: 새 원소를 추가한 후, 기존 원소들을 뒤에 추가하여 순서를 뒤집기
    }
    
    public int pop() {
        // TODO: 구현하세요
        // 힌트: 스택의 맨 위 원소(가장 최근에 추가된 원소)를 제거하고 반환
        return -1;
    }
    
    public int top() {
        // TODO: 구현하세요
        // 힌트: 스택의 맨 위 원소를 제거하지 않고 반환
        return -1;
    }
    
    public boolean empty() {
        // TODO: 구현하세요
        return true;
    }
    
    // 해답 1: 두 개의 큐를 사용하는 방법
    /*
    static class MyStackTwoQueues {
        private Queue<Integer> queue1;
        private Queue<Integer> queue2;
        private int topElement;
        
        public MyStackTwoQueues() {
            queue1 = new LinkedList<>();
            queue2 = new LinkedList<>();
        }
        
        // push 연산: O(1)
        public void push(int x) {
            queue1.offer(x);
            topElement = x;
        }
        
        // pop 연산: O(n)
        public int pop() {
            // queue1의 마지막 원소를 제외하고 모두 queue2로 이동
            while (queue1.size() > 1) {
                topElement = queue1.poll();
                queue2.offer(topElement);
            }
            
            int result = queue1.poll();
            
            // queue1과 queue2를 교환
            Queue<Integer> temp = queue1;
            queue1 = queue2;
            queue2 = temp;
            
            return result;
        }
        
        // top 연산: O(1)
        public int top() {
            return topElement;
        }
        
        public boolean empty() {
            return queue1.isEmpty();
        }
    }
    */
    
    // 해답 2: 하나의 큐를 사용하는 방법 (더 효율적)
    /*
    static class MyStackOneQueue {
        private Queue<Integer> queue;
        
        public MyStackOneQueue() {
            queue = new LinkedList<>();
        }
        
        // push 연산: O(n)
        public void push(int x) {
            int size = queue.size();
            queue.offer(x);
            
            // 새로 추가한 원소를 맨 앞으로 이동
            for (int i = 0; i < size; i++) {
                queue.offer(queue.poll());
            }
        }
        
        // pop 연산: O(1)
        public int pop() {
            return queue.poll();
        }
        
        // top 연산: O(1)
        public int top() {
            return queue.peek();
        }
        
        public boolean empty() {
            return queue.isEmpty();
        }
    }
    */
    
    public static void main(String[] args) {
        System.out.println("=== 큐를 이용한 스택 구현 테스트 ===");
        
        Problem2 myStack = new Problem2();
        
        // 테스트 시나리오
        System.out.println("1. push(1)");
        myStack.push(1);
        
        System.out.println("2. push(2)");
        myStack.push(2);
        
        System.out.println("3. top() = " + myStack.top());     // 2를 반환해야 함
        
        System.out.println("4. pop() = " + myStack.pop());     // 2를 반환해야 함
        
        System.out.println("5. empty() = " + myStack.empty()); // false를 반환해야 함
        
        System.out.println("6. top() = " + myStack.top());     // 1을 반환해야 함
        
        System.out.println("7. pop() = " + myStack.pop());     // 1을 반환해야 함
        
        System.out.println("8. empty() = " + myStack.empty()); // true를 반환해야 함
        
        System.out.println("\n💡 구현 힌트:");
        System.out.println("방법 1 - 두 개의 큐 사용:");
        System.out.println("  • push: O(1) - 새 원소를 queue1에 추가");
        System.out.println("  • pop: O(n) - queue1의 원소들을 queue2로 이동 후 마지막 원소 제거");
        
        System.out.println("\n방법 2 - 하나의 큐 사용 (추천):");
        System.out.println("  • push: O(n) - 새 원소 추가 후 기존 원소들을 뒤로 회전");
        System.out.println("  • pop: O(1) - 큐의 front에서 제거");
        
        System.out.println("\n📚 관련 개념:");
        System.out.println("- LIFO (Last In First Out) 스택의 특성");
        System.out.println("- FIFO (First In First Out) 큐의 특성");
        System.out.println("- 자료구조 간 상호 구현 (ADT 독립성)");
        System.out.println("- 시간복잡도 트레이드오프");
        
        // 추가 테스트: 여러 원소로 LIFO 확인
        System.out.println("\n=== 추가 LIFO 테스트 ===");
        testLIFOBehavior();
    }
    
    private static void testLIFOBehavior() {
        Problem2 stack = new Problem2();
        
        // 1, 2, 3, 4, 5 순서로 push
        System.out.println("Push: 1, 2, 3, 4, 5");
        for (int i = 1; i <= 5; i++) {
            stack.push(i);
        }
        
        // LIFO 순서로 pop: 5, 4, 3, 2, 1
        System.out.print("Pop 순서: ");
        while (!stack.empty()) {
            System.out.print(stack.pop());
            if (!stack.empty()) System.out.print(", ");
        }
        System.out.println();
        System.out.println("기대 순서: 5, 4, 3, 2, 1");
    }
    
    // 성능 비교 메소드
    /*
    private static void performanceComparison() {
        System.out.println("\n=== 성능 비교 ===");
        
        // 두 개의 큐 방법
        MyStackTwoQueues stack1 = new MyStackTwoQueues();
        long start = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            stack1.push(i);
            if (i % 2 == 0) stack1.pop();
        }
        long time1 = System.nanoTime() - start;
        
        // 하나의 큐 방법
        MyStackOneQueue stack2 = new MyStackOneQueue();
        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            stack2.push(i);
            if (i % 2 == 0) stack2.pop();
        }
        long time2 = System.nanoTime() - start;
        
        System.out.println("두 개 큐 방법: " + time1 + " ns");
        System.out.println("하나 큐 방법: " + time2 + " ns");
    }
    */
    
    // 시간복잡도 분석
    /*
    두 개의 큐를 사용하는 방법:
    - push: O(1)
    - pop: O(n) 
    - top: O(1)
    - empty: O(1)
    
    하나의 큐를 사용하는 방법:
    - push: O(n)
    - pop: O(1)
    - top: O(1) 
    - empty: O(1)
    
    공간복잡도: 두 방법 모두 O(n)
    */
}