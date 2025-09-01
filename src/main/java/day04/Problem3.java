package day04;

import java.util.*;

/**
 * 문제 3: 스택을 이용한 큐 구현 (Implement Queue using Stacks) ⭐
 * 
 * 스택 두 개를 사용해서 큐를 구현하세요.
 * 큐의 FIFO 특성을 스택의 LIFO 특성으로 구현하는 것이 핵심입니다.
 * 
 * 구현해야 할 메소드:
 * - void push(int x): 원소를 큐의 뒤에 추가
 * - int pop(): 큐의 앞에서 원소를 제거하고 반환
 * - int peek(): 큐의 앞 원소를 반환 (제거하지 않음)
 * - boolean empty(): 큐가 비어있는지 확인
 */
public class Problem3 {
    
    // TODO: 필요한 멤버 변수를 선언하세요
    // 힌트: 두 개의 Stack을 사용합니다
    //       stack1: push 연산용
    //       stack2: pop 연산용
    
    public Problem3() {
        // TODO: 생성자 구현
    }
    
    public void push(int x) {
        // TODO: 구현하세요
        // 힌트: 새 원소는 항상 stack1에 추가
    }
    
    public int pop() {
        // TODO: 구현하세요
        // 힌트: stack2가 비어있으면 stack1의 모든 원소를 stack2로 이동
        return -1;
    }
    
    public int peek() {
        // TODO: 구현하세요
        // 힌트: pop()과 비슷하지만 제거하지 않음
        return -1;
    }
    
    public boolean empty() {
        // TODO: 구현하세요
        return true;
    }
    
    // 해답: 두 개의 스택을 사용하는 방법
    /*
    static class MyQueue {
        private Stack<Integer> stack1; // push 연산용
        private Stack<Integer> stack2; // pop/peek 연산용
        
        public MyQueue() {
            stack1 = new Stack<>();
            stack2 = new Stack<>();
        }
        
        // push 연산: O(1)
        public void push(int x) {
            stack1.push(x);
        }
        
        // pop 연산: amortized O(1)
        public int pop() {
            // stack2가 비어있으면 stack1의 모든 원소를 이동
            if (stack2.isEmpty()) {
                while (!stack1.isEmpty()) {
                    stack2.push(stack1.pop());
                }
            }
            return stack2.pop();
        }
        
        // peek 연산: amortized O(1)
        public int peek() {
            // stack2가 비어있으면 stack1의 모든 원소를 이동
            if (stack2.isEmpty()) {
                while (!stack1.isEmpty()) {
                    stack2.push(stack1.pop());
                }
            }
            return stack2.peek();
        }
        
        // empty 연산: O(1)
        public boolean empty() {
            return stack1.isEmpty() && stack2.isEmpty();
        }
    }
    */
    
    // 더 효율적인 해답: helper 메소드 사용
    /*
    static class MyQueueOptimized {
        private Stack<Integer> stack1;
        private Stack<Integer> stack2;
        
        public MyQueueOptimized() {
            stack1 = new Stack<>();
            stack2 = new Stack<>();
        }
        
        public void push(int x) {
            stack1.push(x);
        }
        
        public int pop() {
            transferIfNeeded();
            return stack2.pop();
        }
        
        public int peek() {
            transferIfNeeded();
            return stack2.peek();
        }
        
        public boolean empty() {
            return stack1.isEmpty() && stack2.isEmpty();
        }
        
        // stack2가 비어있을 때만 stack1의 원소들을 이동
        private void transferIfNeeded() {
            if (stack2.isEmpty()) {
                while (!stack1.isEmpty()) {
                    stack2.push(stack1.pop());
                }
            }
        }
    }
    */
    
    public static void main(String[] args) {
        System.out.println("=== 스택을 이용한 큐 구현 테스트 ===");
        
        Problem3 myQueue = new Problem3();
        
        // 테스트 시나리오
        System.out.println("1. push(1)");
        myQueue.push(1);
        
        System.out.println("2. push(2)");
        myQueue.push(2);
        
        System.out.println("3. peek() = " + myQueue.peek());   // 1을 반환해야 함
        
        System.out.println("4. pop() = " + myQueue.pop());     // 1을 반환해야 함
        
        System.out.println("5. empty() = " + myQueue.empty()); // false를 반환해야 함
        
        System.out.println("6. peek() = " + myQueue.peek());   // 2를 반환해야 함
        
        System.out.println("7. pop() = " + myQueue.pop());     // 2를 반환해야 함
        
        System.out.println("8. empty() = " + myQueue.empty()); // true를 반환해야 함
        
        System.out.println("\n💡 구현 힌트:");
        System.out.println("• stack1 (input): push 연산 전용");
        System.out.println("• stack2 (output): pop/peek 연산 전용");
        System.out.println("• stack2가 비어있을 때만 stack1의 원소들을 뒤집어서 이동");
        System.out.println("• 이렇게 하면 FIFO 순서가 보장됩니다");
        
        System.out.println("\n📊 시간복잡도:");
        System.out.println("• push: O(1)");
        System.out.println("• pop: amortized O(1), worst case O(n)");
        System.out.println("• peek: amortized O(1), worst case O(n)");
        System.out.println("• empty: O(1)");
        
        System.out.println("\n📚 관련 개념:");
        System.out.println("- FIFO (First In First Out) 큐의 특성");
        System.out.println("- LIFO (Last In First Out) 스택의 특성");
        System.out.println("- Amortized Analysis (분할상환 분석)");
        System.out.println("- 자료구조 변환 기법");
        
        // 추가 테스트: 여러 원소로 FIFO 확인
        System.out.println("\n=== 추가 FIFO 테스트 ===");
        testFIFOBehavior();
        
        // 혼합 연산 테스트
        System.out.println("\n=== 혼합 연산 테스트 ===");
        testMixedOperations();
    }
    
    private static void testFIFOBehavior() {
        Problem3 queue = new Problem3();
        
        // 1, 2, 3, 4, 5 순서로 push
        System.out.println("Push: 1, 2, 3, 4, 5");
        for (int i = 1; i <= 5; i++) {
            queue.push(i);
        }
        
        // FIFO 순서로 pop: 1, 2, 3, 4, 5
        System.out.print("Pop 순서: ");
        while (!queue.empty()) {
            System.out.print(queue.pop());
            if (!queue.empty()) System.out.print(", ");
        }
        System.out.println();
        System.out.println("기대 순서: 1, 2, 3, 4, 5");
    }
    
    private static void testMixedOperations() {
        Problem3 queue = new Problem3();
        
        // 혼합 연산: push와 pop을 번갈아 실행
        System.out.println("혼합 연산 시나리오:");
        
        queue.push(1);
        System.out.println("push(1)");
        
        queue.push(2);
        System.out.println("push(2)");
        
        System.out.println("pop() = " + queue.pop()); // 1이 나와야 함
        
        queue.push(3);
        System.out.println("push(3)");
        
        System.out.println("peek() = " + queue.peek()); // 2가 나와야 함
        
        System.out.println("pop() = " + queue.pop()); // 2가 나와야 함
        
        System.out.println("pop() = " + queue.pop()); // 3이 나와야 함
        
        System.out.println("empty() = " + queue.empty()); // true가 나와야 함
    }
    
    // 내부 동작 시각화를 위한 디버그 버전
    /*
    static class MyQueueDebug {
        private Stack<Integer> stack1;
        private Stack<Integer> stack2;
        
        public MyQueueDebug() {
            stack1 = new Stack<>();
            stack2 = new Stack<>();
        }
        
        public void push(int x) {
            stack1.push(x);
            System.out.println("  stack1: " + stack1 + ", stack2: " + stack2);
        }
        
        public int pop() {
            transferIfNeeded();
            int result = stack2.pop();
            System.out.println("  stack1: " + stack1 + ", stack2: " + stack2);
            return result;
        }
        
        public int peek() {
            transferIfNeeded();
            return stack2.peek();
        }
        
        public boolean empty() {
            return stack1.isEmpty() && stack2.isEmpty();
        }
        
        private void transferIfNeeded() {
            if (stack2.isEmpty() && !stack1.isEmpty()) {
                System.out.println("  Transfer from stack1 to stack2");
                while (!stack1.isEmpty()) {
                    stack2.push(stack1.pop());
                }
            }
        }
    }
    */
    
    // 시간복잡도 분석
    /*
    Amortized Analysis 설명:
    
    n개의 원소에 대해 push와 pop을 각각 n번 수행한다고 가정하면:
    
    1. push 연산: 항상 O(1) - 총 O(n)
    2. pop 연산: 
       - 각 원소는 최대 한 번만 stack1에서 stack2로 이동됨
       - 따라서 모든 이동 비용을 합쳐도 O(n)
       - n번의 pop 연산에 대해 총 O(n) + O(n) = O(2n)
       - 분할상환하면 각 pop 연산은 평균 O(1)
    
    결론: 모든 연산이 amortized O(1)
    */
}