package day04;

import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * Day 4 - 스택/큐 메소드 활용 연습
 * 스택과 큐의 주요 메소드들을 실전에서 활용하는 연습
 */
public class Day04Methods {
    
    public static void main(String[] args) {
        System.out.println("=== Day 4 스택/큐 메소드 활용 연습 ===");
        
        // 1. Stack의 push, pop, peek 메소드
        assert testStackBasicMethods() : "문제 1 실패: Stack 기본 메소드";
        System.out.println("✓ 문제 1: Stack 기본 메소드");
        
        // 2. Queue의 offer, poll, peek 메소드
        assert testQueueBasicMethods() : "문제 2 실패: Queue 기본 메소드";
        System.out.println("✓ 문제 2: Queue 기본 메소드");
        
        // 3. Deque의 addFirst, addLast 메소드
        assert testDequeAddMethods() : "문제 3 실패: Deque add 메소드";
        System.out.println("✓ 문제 3: Deque add 메소드");
        
        // 4. Deque의 removeFirst, removeLast 메소드
        assert testDequeRemoveMethods() : "문제 4 실패: Deque remove 메소드";
        System.out.println("✓ 문제 4: Deque remove 메소드");
        
        // 5. 스택으로 문자열 뒤집기
        assert testReverseString() : "문제 5 실패: 문자열 뒤집기";
        System.out.println("✓ 문제 5: 스택으로 문자열 뒤집기");
        
        // 6. 큐를 이용한 BFS 레벨 순회
        assert testLevelTraversal() : "문제 6 실패: BFS 레벨 순회";
        System.out.println("✓ 문제 6: 큐를 이용한 BFS 레벨 순회");
        
        // 7. 스택을 이용한 DFS 구현
        assert testDFSWithStack() : "문제 7 실패: DFS with Stack";
        System.out.println("✓ 문제 7: 스택을 이용한 DFS");
        
        // 8. 괄호 유효성 검사
        assert testValidParentheses() : "문제 8 실패: 괄호 유효성";
        System.out.println("✓ 문제 8: 괄호 유효성 검사");
        
        // 9. 원형 큐 구현
        assert testCircularQueue() : "문제 9 실패: 원형 큐";
        System.out.println("✓ 문제 9: 원형 큐 구현");
        
        // 10. 스택을 이용한 후위 표기법 계산
        assert testPostfixEvaluation() : "문제 10 실패: 후위 표기법";
        System.out.println("✓ 문제 10: 후위 표기법 계산");
        
        // 11. 큐를 이용한 최근 K개 요소 추적
        assert testRecentKElements() : "문제 11 실패: 최근 K개 요소";
        System.out.println("✓ 문제 11: 최근 K개 요소 추적");
        
        // 12. 데크를 이용한 슬라이딩 윈도우
        assert testSlidingWindow() : "문제 12 실패: 슬라이딩 윈도우";
        System.out.println("✓ 문제 12: 슬라이딩 윈도우");
        
        // 13. 스택을 이용한 히스토그램 최대 면적
        assert testHistogramArea() : "문제 13 실패: 히스토그램 면적";
        System.out.println("✓ 문제 13: 히스토그램 최대 면적");
        
        // 14. 큐를 이용한 캐시 구현 (LRU)
        assert testLRUCache() : "문제 14 실패: LRU 캐시";
        System.out.println("✓ 문제 14: LRU 캐시 구현");
        
        // 15. 스택을 이용한 함수 호출 시뮬레이션
        assert testFunctionCallStack() : "문제 15 실패: 함수 호출 스택";
        System.out.println("✓ 문제 15: 함수 호출 시뮬레이션");
        
        // 16. 데크를 이용한 팰린드롬 검사
        assert testPalindromeCheck() : "문제 16 실패: 팰린드롬 검사";
        System.out.println("✓ 문제 16: 팰린드롬 검사");
        
        // 17. 큐를 이용한 프로세스 스케줄링
        assert testProcessScheduling() : "문제 17 실패: 프로세스 스케줄링";
        System.out.println("✓ 문제 17: 프로세스 스케줄링");
        
        // 18. 스택을 이용한 표현식 파싱
        assert testExpressionParsing() : "문제 18 실패: 표현식 파싱";
        System.out.println("✓ 문제 18: 표현식 파싱");
        
        System.out.println("\n🎉 모든 메소드 활용 테스트 통과!");
    }
    
    // 1. Stack 기본 메소드
    private static boolean testStackBasicMethods() {
        Stack<Integer> stack = new Stack<>();
        
        // push 메소드
        stack.push(10);
        stack.push(20);
        stack.push(30);
        
        // peek 메소드 (제거하지 않고 조회)
        int top = stack.peek();
        
        // pop 메소드 (제거하고 반환)
        int popped = stack.pop();
        
        return top == 30 && popped == 30 && stack.size() == 2;
    }
    
    // 2. Queue 기본 메소드
    private static boolean testQueueBasicMethods() {
        Queue<String> queue = new LinkedList<>();
        
        // offer 메소드
        queue.offer("first");
        queue.offer("second");
        queue.offer("third");
        
        // peek 메소드
        String front = queue.peek();
        
        // poll 메소드
        String polled = queue.poll();
        
        return "first".equals(front) && "first".equals(polled) && queue.size() == 2;
    }
    
    // 3. Deque add 메소드
    private static boolean testDequeAddMethods() {
        Deque<Character> deque = new ArrayDeque<>();
        
        // addFirst, addLast
        deque.addFirst('b');
        deque.addLast('c');
        deque.addFirst('a');
        deque.addLast('d');
        
        // 결과: a-b-c-d
        return deque.peekFirst() == 'a' && deque.peekLast() == 'd' && deque.size() == 4;
    }
    
    // 4. Deque remove 메소드
    private static boolean testDequeRemoveMethods() {
        Deque<Integer> deque = new ArrayDeque<>(Arrays.asList(1, 2, 3, 4, 5));
        
        // removeFirst, removeLast
        int first = deque.removeFirst();
        int last = deque.removeLast();
        
        return first == 1 && last == 5 && deque.size() == 3;
    }
    
    // 5. 스택으로 문자열 뒤집기
    private static boolean testReverseString() {
        String input = "hello";
        Stack<Character> stack = new Stack<>();
        
        // 문자들을 스택에 푸시
        for (char c : input.toCharArray()) {
            stack.push(c);
        }
        
        // 스택에서 팝하여 뒤집기
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        
        return "olleh".equals(reversed.toString());
    }
    
    // 6. BFS 레벨 순회 (트리 시뮬레이션)
    private static boolean testLevelTraversal() {
        // 이진트리 노드 시뮬레이션
        class TreeNode {
            int val;
            TreeNode left, right;
            TreeNode(int val) { this.val = val; }
        }
        
        // 트리 구성: 1(root) - 2,3 - 4,5,6,7
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        
        // BFS로 레벨 순회
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        
        StringBuilder result = new StringBuilder();
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            result.append(node.val);
            
            if (node.left != null) queue.offer(node.left);
            if (node.right != null) queue.offer(node.right);
        }
        
        return "1245".equals(result.toString());
    }
    
    // 7. DFS with Stack
    private static boolean testDFSWithStack() {
        // 그래프 인접리스트 시뮬레이션
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(1, Arrays.asList(2, 3));
        graph.put(2, Arrays.asList(4, 5));
        graph.put(3, Arrays.asList());
        graph.put(4, Arrays.asList());
        graph.put(5, Arrays.asList());
        
        // DFS 순회
        Stack<Integer> stack = new Stack<>();
        Set<Integer> visited = new HashSet<>();
        StringBuilder result = new StringBuilder();
        
        stack.push(1);
        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (!visited.contains(node)) {
                visited.add(node);
                result.append(node);
                
                // 역순으로 푸시 (오른쪽부터 먼저)
                List<Integer> neighbors = graph.get(node);
                for (int i = neighbors.size() - 1; i >= 0; i--) {
                    stack.push(neighbors.get(i));
                }
            }
        }
        
        return "12453".equals(result.toString()) || "12534".equals(result.toString());
    }
    
    // 8. 괄호 유효성 검사
    private static boolean testValidParentheses() {
        String valid = "({[]})";
        String invalid = "([)]";
        
        return isValidParentheses(valid) && !isValidParentheses(invalid);
    }
    
    private static boolean isValidParentheses(String s) {
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> pairs = new HashMap<>();
        pairs.put(')', '(');
        pairs.put(']', '[');
        pairs.put('}', '{');
        
        for (char c : s.toCharArray()) {
            if (pairs.containsValue(c)) {
                stack.push(c);
            } else if (pairs.containsKey(c)) {
                if (stack.isEmpty() || stack.pop() != pairs.get(c)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
    
    // 9. 원형 큐 구현
    private static boolean testCircularQueue() {
        class MyCircularQueue {
            private int[] queue;
            private int head, tail, size, capacity;
            
            public MyCircularQueue(int k) {
                this.queue = new int[k];
                this.capacity = k;
                this.head = 0;
                this.tail = 0;
                this.size = 0;
            }
            
            public boolean enQueue(int value) {
                if (isFull()) return false;
                queue[tail] = value;
                tail = (tail + 1) % capacity;
                size++;
                return true;
            }
            
            public boolean deQueue() {
                if (isEmpty()) return false;
                head = (head + 1) % capacity;
                size--;
                return true;
            }
            
            public int Front() {
                return isEmpty() ? -1 : queue[head];
            }
            
            public int Rear() {
                return isEmpty() ? -1 : queue[(tail - 1 + capacity) % capacity];
            }
            
            public boolean isEmpty() { return size == 0; }
            public boolean isFull() { return size == capacity; }
        }
        
        MyCircularQueue queue = new MyCircularQueue(3);
        queue.enQueue(1);
        queue.enQueue(2);
        queue.enQueue(3);
        
        return queue.isFull() && queue.Front() == 1 && queue.Rear() == 3;
    }
    
    // 10. 후위 표기법 계산
    private static boolean testPostfixEvaluation() {
        String postfix = "23+4*"; // (2+3)*4 = 20
        Stack<Integer> stack = new Stack<>();
        
        for (char c : postfix.toCharArray()) {
            if (Character.isDigit(c)) {
                stack.push(c - '0');
            } else {
                int b = stack.pop();
                int a = stack.pop();
                switch (c) {
                    case '+': stack.push(a + b); break;
                    case '-': stack.push(a - b); break;
                    case '*': stack.push(a * b); break;
                    case '/': stack.push(a / b); break;
                }
            }
        }
        
        return stack.pop() == 20;
    }
    
    // 11. 최근 K개 요소 추적
    private static boolean testRecentKElements() {
        class RecentKElements {
            private Queue<Integer> queue;
            private int k;
            
            public RecentKElements(int k) {
                this.k = k;
                this.queue = new LinkedList<>();
            }
            
            public void add(int value) {
                if (queue.size() == k) {
                    queue.poll();
                }
                queue.offer(value);
            }
            
            public List<Integer> getRecent() {
                return new ArrayList<>(queue);
            }
        }
        
        RecentKElements tracker = new RecentKElements(3);
        tracker.add(1);
        tracker.add(2);
        tracker.add(3);
        tracker.add(4); // 1이 제거되어야 함
        
        return tracker.getRecent().equals(Arrays.asList(2, 3, 4));
    }
    
    // 12. 슬라이딩 윈도우 최댓값
    private static boolean testSlidingWindow() {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        
        Deque<Integer> deque = new ArrayDeque<>(); // 인덱스 저장
        List<Integer> result = new ArrayList<>();
        
        for (int i = 0; i < nums.length; i++) {
            // 윈도우 범위 벗어난 인덱스 제거
            while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }
            
            // 현재 원소보다 작은 원소들 제거
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            
            deque.offerLast(i);
            
            // 윈도우가 완성되면 최댓값 추가
            if (i >= k - 1) {
                result.add(nums[deque.peekFirst()]);
            }
        }
        
        return result.equals(Arrays.asList(3, 3, 5, 5, 6, 7));
    }
    
    // 13. 히스토그램 최대 면적 (단순화)
    private static boolean testHistogramArea() {
        int[] heights = {2, 1, 5, 6, 2, 3};
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        
        for (int i = 0; i <= heights.length; i++) {
            int h = (i == heights.length) ? 0 : heights[i];
            
            while (!stack.isEmpty() && heights[stack.peek()] > h) {
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        
        return maxArea == 10; // height=5, width=2
    }
    
    // 14. 간단한 LRU 캐시
    private static boolean testLRUCache() {
        class SimpleLRUCache {
            private LinkedList<Integer> cache;
            private int capacity;
            
            public SimpleLRUCache(int capacity) {
                this.capacity = capacity;
                this.cache = new LinkedList<>();
            }
            
            public void put(int key) {
                cache.remove((Integer) key);
                if (cache.size() == capacity) {
                    cache.pollFirst();
                }
                cache.offerLast(key);
            }
            
            public List<Integer> getCache() {
                return new ArrayList<>(cache);
            }
        }
        
        SimpleLRUCache cache = new SimpleLRUCache(2);
        cache.put(1);
        cache.put(2);
        cache.put(3); // 1이 제거되어야 함
        
        return cache.getCache().equals(Arrays.asList(2, 3));
    }
    
    // 15. 함수 호출 스택 시뮬레이션
    private static boolean testFunctionCallStack() {
        Stack<String> callStack = new Stack<>();
        
        // 함수 호출 시뮬레이션
        callStack.push("main()");
        callStack.push("funcA()");
        callStack.push("funcB()");
        
        // 함수 반환 시뮬레이션
        String returned = callStack.pop(); // funcB 반환
        
        return "funcB()".equals(returned) && callStack.peek().equals("funcA()");
    }
    
    // 16. 팰린드롬 검사
    private static boolean testPalindromeCheck() {
        String s = "racecar";
        Deque<Character> deque = new ArrayDeque<>();
        
        for (char c : s.toCharArray()) {
            deque.offerLast(c);
        }
        
        while (deque.size() > 1) {
            if (deque.pollFirst() != deque.pollLast()) {
                return false;
            }
        }
        
        return true;
    }
    
    // 17. 프로세스 스케줄링 (Round Robin)
    private static boolean testProcessScheduling() {
        Queue<String> processQueue = new LinkedList<>();
        processQueue.offer("P1");
        processQueue.offer("P2");
        processQueue.offer("P3");
        
        // 첫 번째 프로세스 실행 후 다시 큐에 추가
        String firstProcess = processQueue.poll();
        processQueue.offer(firstProcess);
        
        return "P2".equals(processQueue.peek());
    }
    
    // 18. 표현식 파싱 (중위 → 후위)
    private static boolean testExpressionParsing() {
        String infix = "2+3*4";
        Stack<Character> operatorStack = new Stack<>();
        StringBuilder postfix = new StringBuilder();
        
        Map<Character, Integer> precedence = new HashMap<>();
        precedence.put('+', 1);
        precedence.put('-', 1);
        precedence.put('*', 2);
        precedence.put('/', 2);
        
        for (char c : infix.toCharArray()) {
            if (Character.isDigit(c)) {
                postfix.append(c);
            } else {
                while (!operatorStack.isEmpty() && 
                       precedence.getOrDefault(operatorStack.peek(), 0) >= precedence.get(c)) {
                    postfix.append(operatorStack.pop());
                }
                operatorStack.push(c);
            }
        }
        
        while (!operatorStack.isEmpty()) {
            postfix.append(operatorStack.pop());
        }
        
        return "234*+".equals(postfix.toString());
    }
}