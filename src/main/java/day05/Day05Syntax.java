package day05;

import java.util.*;
import java.util.concurrent.ConcurrentLinkedDeque;

/**
 * Day 5 - 데크와 우선순위 큐 자바 문법 연습
 * ArrayDeque, PriorityQueue 관련 자바 문법을 실습하며 학습
 */
public class Day05Syntax {
    
    public static void main(String[] args) {
        System.out.println("=== Day 5 데크와 우선순위 큐 문법 연습 ===");
        
        // 1. Deque 인터페이스 선언 문법
        assert testDequeDeclarationSyntax() : "문제 1 실패: Deque 선언 문법";
        System.out.println("✓ 문제 1: Deque 인터페이스 선언");
        
        // 2. ArrayDeque 생성자 문법
        assert testArrayDequeConstructors() : "문제 2 실패: ArrayDeque 생성자";
        System.out.println("✓ 문제 2: ArrayDeque 생성자 문법");
        
        // 3. PriorityQueue 생성자 변형
        assert testPriorityQueueConstructors() : "문제 3 실패: PriorityQueue 생성자";
        System.out.println("✓ 문제 3: PriorityQueue 생성자 문법");
        
        // 4. Comparator 람다식 문법
        assert testComparatorLambdaSyntax() : "문제 4 실패: Comparator 람다식";
        System.out.println("✓ 문제 4: Comparator 람다식 문법");
        
        // 5. 메소드 참조 문법
        assert testMethodReferenceSyntax() : "문제 5 실패: 메소드 참조";
        System.out.println("✓ 문제 5: 메소드 참조 문법");
        
        // 6. 익명 클래스 Comparator 문법
        assert testAnonymousComparatorSyntax() : "문제 6 실패: 익명 클래스 Comparator";
        System.out.println("✓ 문제 6: 익명 클래스 문법");
        
        // 7. 제네릭 와일드카드 문법
        assert testGenericWildcardSyntax() : "문제 7 실패: 제네릭 와일드카드";
        System.out.println("✓ 문제 7: 제네릭 와일드카드");
        
        // 8. 컬렉션 변환 문법
        assert testCollectionConversionSyntax() : "문제 8 실패: 컬렉션 변환";
        System.out.println("✓ 문제 8: 컬렉션 변환 문법");
        
        // 9. 예외 처리 문법
        assert testExceptionHandlingSyntax() : "문제 9 실패: 예외 처리";
        System.out.println("✓ 문제 9: 예외 처리 문법");
        
        // 10. 다이아몬드 연산자 문법
        assert testDiamondOperatorSyntax() : "문제 10 실패: 다이아몬드 연산자";
        System.out.println("✓ 문제 10: 다이아몬드 연산자");
        
        // 11. 스택/큐 방식 문법 비교
        assert testStackQueueSyntaxComparison() : "문제 11 실패: 스택/큐 문법 비교";
        System.out.println("✓ 문제 11: 스택/큐 방식 문법");
        
        // 12. 정적 팩토리 메소드 문법
        assert testStaticFactoryMethodSyntax() : "문제 12 실패: 정적 팩토리 메소드";
        System.out.println("✓ 문제 12: 정적 팩토리 메소드");
        
        // 13. 스트림과의 연동 문법
        assert testStreamIntegrationSyntax() : "문제 13 실패: 스트림 연동";
        System.out.println("✓ 문제 13: 스트림 연동 문법");
        
        // 14. 동시성 컬렉션 문법
        assert testConcurrentCollectionSyntax() : "문제 14 실패: 동시성 컬렉션";
        System.out.println("✓ 문제 14: 동시성 컬렉션 문법");
        
        // 15. 커스텀 객체 제네릭 문법
        assert testCustomObjectGenericSyntax() : "문제 15 실패: 커스텀 객체 제네릭";
        System.out.println("✓ 문제 15: 커스텀 객체 제네릭");
        
        // 16. Null 안전성 문법
        assert testNullSafetySyntax() : "문제 16 실패: Null 안전성";
        System.out.println("✓ 문제 16: Null 안전성 문법");
        
        // 17. 타입 추론 var 문법
        assert testVarTypeSyntax() : "문제 17 실패: var 타입 추론";
        System.out.println("✓ 문제 17: var 타입 추론");
        
        System.out.println("\n🎉 모든 데크와 우선순위 큐 문법 테스트 통과! 🎉");
    }
    
    private static boolean testDequeDeclarationSyntax() {
        // 다양한 Deque 인터페이스 선언 방법
        Deque<String> deque1 = new ArrayDeque<>();
        Deque<String> deque2 = new LinkedList<>();
        Deque<Integer> deque3 = new ArrayDeque<>(16); // 초기 용량
        
        // 타입 체크
        return deque1 instanceof Deque && 
               deque2 instanceof Deque && 
               deque3 instanceof Deque;
    }
    
    private static boolean testArrayDequeConstructors() {
        // 기본 생성자
        Deque<Integer> deque1 = new ArrayDeque<>();
        
        // 초기 용량 지정
        Deque<Integer> deque2 = new ArrayDeque<>(20);
        
        // 다른 컬렉션으로부터 생성
        List<Integer> list = Arrays.asList(1, 2, 3);
        Deque<Integer> deque3 = new ArrayDeque<>(list);
        
        return deque1.isEmpty() && 
               deque2.isEmpty() && 
               deque3.size() == 3;
    }
    
    private static boolean testPriorityQueueConstructors() {
        // 기본 생성자 (자연 순서)
        PriorityQueue<Integer> pq1 = new PriorityQueue<>();
        
        // 초기 용량 지정
        PriorityQueue<Integer> pq2 = new PriorityQueue<>(20);
        
        // Comparator와 함께
        PriorityQueue<Integer> pq3 = new PriorityQueue<>(Collections.reverseOrder());
        
        // 다른 컬렉션으로부터
        List<Integer> list = Arrays.asList(3, 1, 4);
        PriorityQueue<Integer> pq4 = new PriorityQueue<>(list);
        
        pq1.offer(2); pq1.offer(1);
        pq3.offer(2); pq3.offer(1);
        
        return pq1.poll() == 1 &&  // 최소힙
               pq3.poll() == 2 &&  // 최대힙
               pq4.poll() == 1;    // 최소힙 (자연 순서)
    }
    
    private static boolean testComparatorLambdaSyntax() {
        // 람다식으로 Comparator 생성
        PriorityQueue<String> pq1 = new PriorityQueue<>((a, b) -> a.length() - b.length());
        PriorityQueue<String> pq2 = new PriorityQueue<>((s1, s2) -> s2.compareTo(s1)); // 역순
        
        pq1.addAll(Arrays.asList("cat", "elephant", "dog"));
        pq2.addAll(Arrays.asList("apple", "banana", "cherry"));
        
        return pq1.poll().equals("cat") &&      // 가장 짧은 길이
               pq2.poll().equals("cherry");     // 사전 역순
    }
    
    private static boolean testMethodReferenceSyntax() {
        // 메소드 참조 사용
        PriorityQueue<String> naturalOrder = new PriorityQueue<>(String::compareTo);
        PriorityQueue<Integer> reverseOrder = new PriorityQueue<>(Integer::compareTo);
        
        naturalOrder.addAll(Arrays.asList("zebra", "apple", "banana"));
        reverseOrder.addAll(Arrays.asList(3, 1, 2));
        
        return naturalOrder.poll().equals("apple") &&
               reverseOrder.poll() == 1;
    }
    
    private static boolean testAnonymousComparatorSyntax() {
        // 익명 클래스로 Comparator 구현
        PriorityQueue<Integer> pq = new PriorityQueue<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return b - a; // 역순 정렬
            }
        });
        
        pq.addAll(Arrays.asList(1, 3, 2));
        return pq.poll() == 3; // 최댓값 먼저
    }
    
    private static boolean testGenericWildcardSyntax() {
        // 와일드카드 사용
        List<Integer> numbers = Arrays.asList(1, 2, 3);
        PriorityQueue<? extends Number> pq1 = new PriorityQueue<>(numbers);
        
        PriorityQueue<? super Integer> pq2 = new PriorityQueue<Number>();
        pq2.offer(5);
        
        return pq1.poll().equals(1) && pq2.poll().equals(5);
    }
    
    private static boolean testCollectionConversionSyntax() {
        // 배열을 Deque로 변환
        Integer[] arr = {1, 2, 3, 4};
        Deque<Integer> deque = new ArrayDeque<>(Arrays.asList(arr));
        
        // List를 PriorityQueue로 변환
        List<String> list = Arrays.asList("c", "a", "b");
        PriorityQueue<String> pq = new PriorityQueue<>(list);
        
        // Set을 ArrayDeque로 변환
        Set<Integer> set = new HashSet<>(Arrays.asList(3, 1, 2));
        Deque<Integer> fromSet = new ArrayDeque<>(set);
        
        return deque.size() == 4 && 
               pq.poll().equals("a") && 
               fromSet.size() == 3;
    }
    
    private static boolean testExceptionHandlingSyntax() {
        Deque<Integer> emptyDeque = new ArrayDeque<>();
        PriorityQueue<String> emptyPQ = new PriorityQueue<>();
        
        try {
            // poll()은 빈 컬렉션에서 null 반환 (예외 안 던짐)
            Integer result1 = emptyDeque.poll();
            String result2 = emptyPQ.poll();
            
            // remove()는 예외 던짐
            emptyDeque.remove();
            return false; // 여기 도달하면 안됨
        } catch (NoSuchElementException e) {
            return true; // 예외가 발생해야 정상
        }
    }
    
    private static boolean testDiamondOperatorSyntax() {
        // 다이아몬드 연산자 사용 (Java 7+)
        Deque<String> deque = new ArrayDeque<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        // 타입 추론 확인
        deque.offer("test");
        pq.offer(42);
        
        return deque.poll().equals("test") && pq.poll() == 42;
    }
    
    private static boolean testStackQueueSyntaxComparison() {
        Deque<Integer> deque = new ArrayDeque<>();
        
        // 스택 방식 (LIFO)
        deque.push(1);    // addFirst()와 동일
        deque.push(2);
        int stackPop = deque.pop();    // removeFirst()와 동일
        
        // 큐 방식 (FIFO)
        deque.offer(3);   // addLast()와 동일  
        deque.offer(4);
        int queuePoll = deque.poll();  // removeFirst()와 동일
        
        return stackPop == 2 && queuePoll == 1;
    }
    
    private static boolean testStaticFactoryMethodSyntax() {
        // Collections 유틸리티 메소드
        List<Integer> list = new ArrayList<>();
        List<Integer> synchList = Collections.synchronizedList(list);
        PriorityQueue<String> reversePQ = new PriorityQueue<>(Collections.reverseOrder());
        
        synchList.add(1);
        reversePQ.addAll(Arrays.asList("a", "c", "b"));
        
        return synchList.get(0) == 1 && reversePQ.poll().equals("c");
    }
    
    private static boolean testStreamIntegrationSyntax() {
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9);
        
        // Stream으로 PriorityQueue 생성
        PriorityQueue<Integer> pq = numbers.stream()
            .filter(n -> n > 2)
            .collect(
                () -> new PriorityQueue<Integer>(),
                (queue, element) -> queue.offer(element),
                (queue1, queue2) -> { 
                    while (!queue2.isEmpty()) {
                        queue1.offer(queue2.poll());
                    }
                }
            );
        
        return pq.poll() == 5; // 필터된 값 중 최소값
    }
    
    private static boolean testConcurrentCollectionSyntax() {
        // 동시성 안전한 Deque
        Deque<String> concurrentDeque = new ConcurrentLinkedDeque<>();
        
        concurrentDeque.offerFirst("first");
        concurrentDeque.offerLast("last");
        
        return concurrentDeque.size() == 2 &&
               concurrentDeque.pollFirst().equals("first");
    }
    
    static class Person {
        String name;
        int age;
        
        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }
    
    private static boolean testCustomObjectGenericSyntax() {
        // 커스텀 객체의 제네릭 사용
        PriorityQueue<Person> peopleByAge = new PriorityQueue<>((p1, p2) -> p1.age - p2.age);
        Deque<Person> peopleDeque = new ArrayDeque<>();
        
        Person alice = new Person("Alice", 25);
        Person bob = new Person("Bob", 20);
        
        peopleByAge.offer(alice);
        peopleByAge.offer(bob);
        peopleDeque.offer(alice);
        
        return peopleByAge.poll().name.equals("Bob") && // 나이가 적은 사람 먼저
               peopleDeque.poll().name.equals("Alice");
    }
    
    private static boolean testNullSafetySyntax() {
        Deque<String> deque = new ArrayDeque<>();
        
        // Null 안전한 접근
        String result1 = deque.peekFirst(); // null 반환
        String result2 = deque.pollLast();  // null 반환
        
        // Optional을 사용한 안전한 처리
        Optional<String> safeResult = Optional.ofNullable(deque.peekFirst());
        
        return result1 == null && 
               result2 == null && 
               !safeResult.isPresent();
    }
    
    private static boolean testVarTypeSyntax() {
        // var를 사용한 타입 추론 (Java 10+)
        var deque = new ArrayDeque<String>();
        var pq = new PriorityQueue<Integer>();
        var maxHeap = new PriorityQueue<Integer>(Collections.reverseOrder());
        
        deque.offer("test");
        pq.offer(1);
        maxHeap.offer(1);
        maxHeap.offer(2);
        
        return deque instanceof ArrayDeque &&
               pq instanceof PriorityQueue &&
               maxHeap.poll() == 2; // 최댓값 먼저
    }
}