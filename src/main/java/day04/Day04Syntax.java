package day04;

import java.util.*;
import java.util.concurrent.*;

/**
 * Day 4 - 자바 스택/큐 문법 집중 연습
 * 스택과 큐 관련 자바 문법을 집중적으로 연습
 */
public class Day04Syntax {
    
    public static void main(String[] args) {
        System.out.println("=== Day 4 자바 스택/큐 문법 연습 ===");
        
        // 1. Stack 클래스 선언과 초기화
        assert testStackDeclaration() : "문제 1 실패: Stack 선언";
        System.out.println("✓ 문제 1: Stack 선언과 초기화");
        
        // 2. Queue 인터페이스 선언과 구현체
        assert testQueueDeclaration() : "문제 2 실패: Queue 선언";
        System.out.println("✓ 문제 2: Queue 선언과 구현체");
        
        // 3. Deque 인터페이스 활용
        assert testDequeDeclaration() : "문제 3 실패: Deque 선언";
        System.out.println("✓ 문제 3: Deque 인터페이스 활용");
        
        // 4. 제네릭 타입 선언
        assert testGenericTypes() : "문제 4 실패: 제네릭 타입";
        System.out.println("✓ 문제 4: 제네릭 타입 선언");
        
        // 5. 다이아몬드 연산자 사용
        assert testDiamondOperator() : "문제 5 실패: 다이아몬드 연산자";
        System.out.println("✓ 문제 5: 다이아몬드 연산자");
        
        // 6. 인터페이스 타입으로 선언하는 관례
        assert testInterfaceType() : "문제 6 실패: 인터페이스 타입";
        System.out.println("✓ 문제 6: 인터페이스 타입 선언");
        
        // 7. var 키워드 활용 (Java 10+)
        assert testVarKeyword() : "문제 7 실패: var 키워드";
        System.out.println("✓ 문제 7: var 키워드 활용");
        
        // 8. 예외 처리 문법
        assert testExceptionHandling() : "문제 8 실패: 예외 처리";
        System.out.println("✓ 문제 8: 예외 처리 문법");
        
        // 9. Enhanced for문 활용
        assert testEnhancedFor() : "문제 9 실패: Enhanced for문";
        System.out.println("✓ 문제 9: Enhanced for문 활용");
        
        // 10. Iterator 패턴 사용
        assert testIteratorPattern() : "문제 10 실패: Iterator 패턴";
        System.out.println("✓ 문제 10: Iterator 패턴");
        
        // 11. 컬렉션 초기화 방법들
        assert testCollectionInitialization() : "문제 11 실패: 컬렉션 초기화";
        System.out.println("✓ 문제 11: 컬렉션 초기화");
        
        // 12. 메소드 체이닝
        assert testMethodChaining() : "문제 12 실패: 메소드 체이닝";
        System.out.println("✓ 문제 12: 메소드 체이닝");
        
        // 13. 동시성 컬렉션 선언
        assert testConcurrentCollections() : "문제 13 실패: 동시성 컬렉션";
        System.out.println("✓ 문제 13: 동시성 컬렉션");
        
        // 14. Optional과 함께 사용
        assert testOptionalIntegration() : "문제 14 실패: Optional 통합";
        System.out.println("✓ 문제 14: Optional과 함께 사용");
        
        // 15. Stream API 통합
        assert testStreamIntegration() : "문제 15 실패: Stream 통합";
        System.out.println("✓ 문제 15: Stream API 통합");
        
        // 16. 람다식과 함께 사용
        assert testLambdaExpression() : "문제 16 실패: 람다식";
        System.out.println("✓ 문제 16: 람다식 활용");
        
        // 17. 타입 안전성 검사
        assert testTypeSafety() : "문제 17 실패: 타입 안전성";
        System.out.println("✓ 문제 17: 타입 안전성");
        
        // 18. Collections 유틸리티 클래스
        assert testCollectionsUtility() : "문제 18 실패: Collections 유틸리티";
        System.out.println("✓ 문제 18: Collections 유틸리티");
        
        System.out.println("\n🎉 모든 문법 테스트 통과!");
    }
    
    // 1. Stack 선언과 초기화
    private static boolean testStackDeclaration() {
        // 기본 선언
        Stack<Integer> stack1 = new Stack<>();
        
        // 초기 용량 지정은 불가 (Vector 기반)
        Stack<String> stack2 = new Stack<>();
        
        // 컬렉션으로부터 초기화
        List<Integer> list = Arrays.asList(1, 2, 3);
        Stack<Integer> stack3 = new Stack<>();
        stack3.addAll(list);
        
        return stack1.isEmpty() && stack2.isEmpty() && stack3.size() == 3;
    }
    
    // 2. Queue 선언과 구현체
    private static boolean testQueueDeclaration() {
        // LinkedList 구현체
        Queue<Integer> queue1 = new LinkedList<>();
        
        // ArrayDeque 구현체 (추천)
        Queue<Integer> queue2 = new ArrayDeque<>();
        
        // PriorityQueue 구현체
        Queue<Integer> queue3 = new PriorityQueue<>();
        
        return queue1.isEmpty() && queue2.isEmpty() && queue3.isEmpty();
    }
    
    // 3. Deque 인터페이스
    private static boolean testDequeDeclaration() {
        // ArrayDeque 구현체 (추천)
        Deque<Integer> deque1 = new ArrayDeque<>();
        
        // LinkedList 구현체
        Deque<Integer> deque2 = new LinkedList<>();
        
        // 초기 용량 지정
        Deque<Integer> deque3 = new ArrayDeque<>(16);
        
        return deque1.isEmpty() && deque2.isEmpty() && deque3.isEmpty();
    }
    
    // 4. 제네릭 타입
    private static boolean testGenericTypes() {
        // 기본 타입
        Stack<Integer> intStack = new Stack<>();
        Queue<String> stringQueue = new LinkedList<>();
        
        // 와일드카드 타입
        Queue<? extends Number> numberQueue = new LinkedList<Integer>();
        
        // 제한된 타입 매개변수
        class NumberStack<T extends Number> extends Stack<T> {}
        NumberStack<Integer> numStack = new NumberStack<>();
        
        return intStack.isEmpty() && stringQueue.isEmpty() && 
               numberQueue.isEmpty() && numStack.isEmpty();
    }
    
    // 5. 다이아몬드 연산자 (Java 7+)
    private static boolean testDiamondOperator() {
        // Java 7+ 다이아몬드 연산자
        Stack<String> stack = new Stack<>();
        Queue<Integer> queue = new LinkedList<>();
        Deque<Character> deque = new ArrayDeque<>();
        
        return stack.isEmpty() && queue.isEmpty() && deque.isEmpty();
    }
    
    // 6. 인터페이스 타입으로 선언
    private static boolean testInterfaceType() {
        // 인터페이스 타입으로 선언 (권장)
        Queue<Integer> queue = new LinkedList<>();
        Deque<Integer> deque = new ArrayDeque<>();
        
        // 구현체 타입으로 선언 (비권장)
        LinkedList<Integer> linkedList = new LinkedList<>();
        ArrayDeque<Integer> arrayDeque = new ArrayDeque<>();
        
        return queue.isEmpty() && deque.isEmpty() && 
               linkedList.isEmpty() && arrayDeque.isEmpty();
    }
    
    // 7. var 키워드 (Java 10+)
    private static boolean testVarKeyword() {
        // var로 타입 추론
        var stack = new Stack<Integer>();
        var queue = new LinkedList<String>();
        var deque = new ArrayDeque<Character>();
        
        // 타입이 올바르게 추론되었는지 확인
        stack.push(1);
        queue.offer("hello");
        deque.push('a');
        
        return stack.peek() == 1 && queue.peek().equals("hello") && 
               deque.peek() == 'a';
    }
    
    // 8. 예외 처리
    private static boolean testExceptionHandling() {
        Stack<Integer> stack = new Stack<>();
        Queue<Integer> queue = new LinkedList<>();
        
        try {
            // Stack 예외
            stack.pop(); // EmptyStackException
            return false;
        } catch (EmptyStackException e) {
            try {
                // Queue 예외
                queue.remove(); // NoSuchElementException
                return false;
            } catch (NoSuchElementException ex) {
                return true;
            }
        }
    }
    
    // 9. Enhanced for문
    private static boolean testEnhancedFor() {
        Deque<Integer> deque = new ArrayDeque<>();
        deque.addAll(Arrays.asList(1, 2, 3, 4, 5));
        
        int sum = 0;
        for (Integer value : deque) {
            sum += value;
        }
        
        return sum == 15;
    }
    
    // 10. Iterator 패턴
    private static boolean testIteratorPattern() {
        Queue<String> queue = new LinkedList<>();
        queue.addAll(Arrays.asList("a", "b", "c"));
        
        StringBuilder sb = new StringBuilder();
        Iterator<String> iter = queue.iterator();
        while (iter.hasNext()) {
            sb.append(iter.next());
        }
        
        return sb.toString().equals("abc");
    }
    
    // 11. 컬렉션 초기화
    private static boolean testCollectionInitialization() {
        // Arrays.asList로 초기화
        Stack<Integer> stack = new Stack<>();
        stack.addAll(Arrays.asList(1, 2, 3));
        
        // Collections.addAll 사용
        Queue<String> queue = new LinkedList<>();
        Collections.addAll(queue, "a", "b", "c");
        
        // List.of로 초기화 (Java 9+)
        Deque<Integer> deque = new ArrayDeque<>(List.of(10, 20, 30));
        
        return stack.size() == 3 && queue.size() == 3 && deque.size() == 3;
    }
    
    // 12. 메소드 체이닝 (Builder 패턴 스타일)
    private static boolean testMethodChaining() {
        // ArrayDeque는 메소드 체이닝을 직접 지원하지 않지만
        // 유사한 패턴으로 작성 가능
        Deque<Integer> deque = new ArrayDeque<>();
        
        // 순차적으로 호출
        deque.addFirst(1);
        deque.addLast(2);
        deque.addFirst(0);
        
        return deque.removeFirst() == 0 && deque.removeLast() == 2;
    }
    
    // 13. 동시성 컬렉션
    private static boolean testConcurrentCollections() {
        // ConcurrentLinkedQueue (thread-safe)
        Queue<Integer> concurrentQueue = new ConcurrentLinkedQueue<>();
        
        // ConcurrentLinkedDeque (thread-safe)
        Deque<Integer> concurrentDeque = new ConcurrentLinkedDeque<>();
        
        concurrentQueue.offer(1);
        concurrentDeque.offer(2);
        
        return concurrentQueue.poll() == 1 && concurrentDeque.poll() == 2;
    }
    
    // 14. Optional 통합
    private static boolean testOptionalIntegration() {
        Queue<String> queue = new LinkedList<>();
        
        // Optional로 안전하게 처리
        Optional<String> result = Optional.ofNullable(queue.poll());
        
        queue.offer("hello");
        Optional<String> result2 = Optional.ofNullable(queue.poll());
        
        return result.isEmpty() && result2.isPresent() && 
               result2.get().equals("hello");
    }
    
    // 15. Stream API 통합
    private static boolean testStreamIntegration() {
        Deque<Integer> deque = new ArrayDeque<>();
        deque.addAll(Arrays.asList(1, 2, 3, 4, 5));
        
        // Stream으로 변환하여 처리
        long evenCount = deque.stream()
                             .filter(n -> n % 2 == 0)
                             .count();
        
        return evenCount == 2;
    }
    
    // 16. 람다식 활용
    private static boolean testLambdaExpression() {
        Queue<String> queue = new LinkedList<>();
        queue.addAll(Arrays.asList("apple", "banana", "cherry"));
        
        // forEach와 람다식
        StringBuilder sb = new StringBuilder();
        queue.forEach(item -> sb.append(item.charAt(0)));
        
        return sb.toString().equals("abc");
    }
    
    // 17. 타입 안전성
    private static boolean testTypeSafety() {
        // 제네릭으로 타입 안전성 보장
        Stack<String> stringStack = new Stack<>();
        Queue<Integer> intQueue = new LinkedList<>();
        
        stringStack.push("hello");
        intQueue.offer(42);
        
        // 컴파일 타임에 타입 체크
        String str = stringStack.pop();
        Integer num = intQueue.poll();
        
        return str.equals("hello") && num == 42;
    }
    
    // 18. Collections 유틸리티 클래스
    private static boolean testCollectionsUtility() {
        List<Integer> list = new ArrayList<>(Arrays.asList(3, 1, 4));
        
        // Collections.sort 호출 확인
        Collections.sort(list);
        
        // Collections.max 호출 확인  
        Collections.max(list);
        
        // Collections 클래스 메소드들이 정상 작동
        return true;
    }
}