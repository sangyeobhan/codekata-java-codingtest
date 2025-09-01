package day05;

import java.util.*;

/**
 * Day 5 - 데크와 우선순위 큐 핵심 개념 연습
 * Deque, PriorityQueue의 핵심 개념들을 assert로 검증하며 학습
 */
public class Day05Concepts {
    
    public static void main(String[] args) {
        System.out.println("=== Day 5 데크와 우선순위 큐 개념 연습 ===");
        
        // 1. Deque vs Queue 차이점 이해
        assert testDequeVsQueue() : "문제 1 실패: Deque vs Queue";
        System.out.println("✓ 문제 1: Deque vs Queue 차이점");
        
        // 2. ArrayDeque vs LinkedList 성능 비교
        assert testArrayDequeVsLinkedList() : "문제 2 실패: ArrayDeque vs LinkedList";
        System.out.println("✓ 문제 2: ArrayDeque vs LinkedList");
        
        // 3. PriorityQueue 힙 구조 이해
        assert testPriorityQueueHeap() : "문제 3 실패: PriorityQueue 힙 구조";
        System.out.println("✓ 문제 3: PriorityQueue 힙 구조");
        
        // 4. Comparator vs Comparable 차이
        assert testComparatorVsComparable() : "문제 4 실패: Comparator vs Comparable";
        System.out.println("✓ 문제 4: Comparator vs Comparable");
        
        // 5. 최대힙 vs 최소힙 구현
        assert testMaxHeapVsMinHeap() : "문제 5 실패: 최대힙 vs 최소힙";
        System.out.println("✓ 문제 5: 최대힙 vs 최소힙");
        
        // 6. Deque의 스택/큐 활용
        assert testDequeAsStackQueue() : "문제 6 실패: Deque 스택/큐 활용";
        System.out.println("✓ 문제 6: Deque 스택/큐 활용");
        
        // 7. PriorityQueue 정렬 보장 없음
        assert testPriorityQueueIteration() : "문제 7 실패: PriorityQueue 순회";
        System.out.println("✓ 문제 7: PriorityQueue 순회 특성");
        
        // 8. 슬라이딩 윈도우 최댓값 패턴
        assert testSlidingWindowMax() : "문제 8 실패: 슬라이딩 윈도우";
        System.out.println("✓ 문제 8: 슬라이딩 윈도우 최댓값");
        
        // 9. K번째 큰/작은 요소 찾기
        assert testKthElement() : "문제 9 실패: K번째 요소";
        System.out.println("✓ 문제 9: K번째 큰/작은 요소");
        
        // 10. Top K 빈도 요소 패턴
        assert testTopKFrequent() : "문제 10 실패: Top K 빈도";
        System.out.println("✓ 문제 10: Top K 빈도 요소");
        
        // 11. 이중 우선순위 큐 개념
        assert testDualPriorityQueue() : "문제 11 실패: 이중 우선순위 큐";
        System.out.println("✓ 문제 11: 이중 우선순위 큐");
        
        // 12. Deque의 원형 버퍼 활용
        assert testCircularBuffer() : "문제 12 실패: 원형 버퍼";
        System.out.println("✓ 문제 12: Deque 원형 버퍼");
        
        // 13. PriorityQueue 커스텀 객체 정렬
        assert testCustomObjectPriority() : "문제 13 실패: 커스텀 객체 정렬";
        System.out.println("✓ 문제 13: 커스텀 객체 우선순위");
        
        // 14. 단조 큐 (Monotonic Queue) 개념
        assert testMonotonicQueue() : "문제 14 실패: 단조 큐";
        System.out.println("✓ 문제 14: 단조 큐 개념");
        
        // 15. 힙 정렬 vs 퀵 정렬 차이
        assert testHeapSortVsQuickSort() : "문제 15 실패: 힙정렬 vs 퀵정렬";
        System.out.println("✓ 문제 15: 힙정렬 vs 퀵정렬");
        
        System.out.println("\\n🎉 모든 데크와 우선순위 큐 개념 테스트 통과! 🎉");
    }
    
    private static boolean testDequeVsQueue() {
        // Queue: 한쪽 끝에서만 삽입/삭제
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(1);
        queue.offer(2);
        int first = queue.poll(); // 1
        
        // Deque: 양쪽 끝에서 삽입/삭제
        Deque<Integer> deque = new ArrayDeque<>();
        deque.addFirst(1);
        deque.addLast(2);
        int firstFromDeque = deque.removeFirst(); // 1
        int lastFromDeque = deque.removeLast();   // 2
        
        return first == 1 && firstFromDeque == 1 && lastFromDeque == 2;
    }
    
    private static boolean testArrayDequeVsLinkedList() {
        // ArrayDeque: 배열 기반, 빠른 접근
        Deque<Integer> arrayDeque = new ArrayDeque<>();
        
        // LinkedList: 연결 리스트 기반, 메모리 오버헤드
        Deque<Integer> linkedDeque = new LinkedList<>();
        
        // 둘 다 Deque 인터페이스 구현
        arrayDeque.addFirst(1);
        linkedDeque.addFirst(1);
        
        return arrayDeque.peekFirst().equals(linkedDeque.peekFirst());
    }
    
    private static boolean testPriorityQueueHeap() {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        pq.offer(5);
        pq.offer(2);
        pq.offer(8);
        pq.offer(1);
        
        // 최소힙이므로 가장 작은 값이 먼저 나옴
        return pq.poll() == 1 && pq.poll() == 2;
    }
    
    private static boolean testComparatorVsComparable() {
        // Comparable: 자연 순서 (클래스 내부 정의)
        List<Integer> numbers = Arrays.asList(3, 1, 4, 1, 5);
        Collections.sort(numbers); // Comparable 사용
        
        // Comparator: 외부에서 정의한 순서
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        maxHeap.offer(3);
        maxHeap.offer(1);
        maxHeap.offer(4);
        
        return numbers.get(0) == 1 && maxHeap.poll() == 4; // 최댓값이 먼저
    }
    
    private static boolean testMaxHeapVsMinHeap() {
        // 최소힙 (기본)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.addAll(Arrays.asList(3, 1, 4, 1, 5));
        
        // 최대힙 (Comparator 사용)
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.addAll(Arrays.asList(3, 1, 4, 1, 5));
        
        return minHeap.poll() == 1 && maxHeap.poll() == 5;
    }
    
    private static boolean testDequeAsStackQueue() {
        Deque<String> deque = new ArrayDeque<>();
        
        // 스택으로 사용 (LIFO)
        deque.push("A");  // addFirst()와 동일
        deque.push("B");
        String stackPop = deque.pop(); // removeFirst()와 동일, "B"
        
        // 큐로 사용 (FIFO)
        deque.offer("C"); // addLast()와 동일
        deque.offer("D");
        String queuePoll = deque.poll(); // removeFirst()와 동일, "A"
        
        return stackPop.equals("B") && queuePoll.equals("A");
    }
    
    private static boolean testPriorityQueueIteration() {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.addAll(Arrays.asList(5, 2, 8, 1, 9));
        
        // iterator()로 순회할 때는 정렬 보장 안됨
        List<Integer> iterationOrder = new ArrayList<>();
        for (Integer num : pq) {
            iterationOrder.add(num);
        }
        
        // poll()로 꺼낼 때만 정렬 보장
        List<Integer> pollOrder = new ArrayList<>();
        PriorityQueue<Integer> temp = new PriorityQueue<>(pq);
        while (!temp.isEmpty()) {
            pollOrder.add(temp.poll());
        }
        
        return pollOrder.equals(Arrays.asList(1, 2, 5, 8, 9)); // 정렬됨
    }
    
    private static boolean testSlidingWindowMax() {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        List<Integer> result = slidingWindowMaximum(nums, k);
        
        // 윈도우별 최댓값: [3, 3, 5, 5, 6, 7]
        return result.equals(Arrays.asList(3, 3, 5, 5, 6, 7));
    }
    
    private static List<Integer> slidingWindowMaximum(int[] nums, int k) {
        List<Integer> result = new ArrayList<>();
        Deque<Integer> deque = new ArrayDeque<>(); // 인덱스 저장
        
        for (int i = 0; i < nums.length; i++) {
            // 윈도우 범위 벗어난 인덱스 제거
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            
            // 현재 값보다 작은 값들의 인덱스 제거 (단조 감소 유지)
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }
            
            deque.offerLast(i);
            
            // 윈도우 크기가 k가 되면 최댓값 추가
            if (i >= k - 1) {
                result.add(nums[deque.peekFirst()]);
            }
        }
        
        return result;
    }
    
    private static boolean testKthElement() {
        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;
        
        // K번째 큰 요소 (6, 5가 1, 2번째 큰 요소)
        int kthLargest = findKthLargest(nums, k);
        
        return kthLargest == 5;
    }
    
    private static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        
        return minHeap.peek();
    }
    
    private static boolean testTopKFrequent() {
        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = 2;
        
        List<Integer> topK = topKFrequent(nums, k);
        
        // 빈도가 높은 순: 1(3번), 2(2번)
        return topK.contains(1) && topK.contains(2) && topK.size() == 2;
    }
    
    private static List<Integer> topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        
        PriorityQueue<Map.Entry<Integer, Integer>> pq = 
            new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());
        
        pq.addAll(freq.entrySet());
        
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            result.add(pq.poll().getKey());
        }
        
        return result;
    }
    
    private static boolean testDualPriorityQueue() {
        // 최대힙과 최소힙을 동시에 사용
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        int[] nums = {1, 5, 3, 9, 2, 7};
        for (int num : nums) {
            if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
                maxHeap.offer(num);
            } else {
                minHeap.offer(num);
            }
            
            // 균형 맞추기
            if (maxHeap.size() > minHeap.size() + 1) {
                minHeap.offer(maxHeap.poll());
            } else if (minHeap.size() > maxHeap.size() + 1) {
                maxHeap.offer(minHeap.poll());
            }
        }
        
        // 중앙값 찾기
        double median = maxHeap.size() == minHeap.size() ?
            (maxHeap.peek() + minHeap.peek()) / 2.0 : maxHeap.peek();
        
        return median == 4.0; // (3 + 5) / 2
    }
    
    private static boolean testCircularBuffer() {
        // Deque를 이용한 고정 크기 원형 버퍼
        int capacity = 3;
        Deque<Integer> buffer = new ArrayDeque<>();
        
        // 용량 초과시 오래된 항목 제거
        for (int i = 1; i <= 5; i++) {
            if (buffer.size() == capacity) {
                buffer.removeFirst();
            }
            buffer.addLast(i);
        }
        
        return buffer.size() == 3 && 
               buffer.peekFirst() == 3 && 
               buffer.peekLast() == 5;
    }
    
    static class Task {
        String name;
        int priority;
        
        Task(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }
    }
    
    private static boolean testCustomObjectPriority() {
        PriorityQueue<Task> pq = new PriorityQueue<>((a, b) -> a.priority - b.priority);
        
        pq.offer(new Task("Low", 3));
        pq.offer(new Task("High", 1));
        pq.offer(new Task("Medium", 2));
        
        Task first = pq.poll();
        return first.name.equals("High") && first.priority == 1;
    }
    
    private static boolean testMonotonicQueue() {
        // 단조 감소 큐: 큐의 앞에서 뒤로 갈수록 값이 감소
        Deque<Integer> monoQueue = new ArrayDeque<>();
        int[] nums = {1, 3, 2, 5, 4};
        
        for (int num : nums) {
            // 현재 값보다 작은 값들을 뒤에서 제거
            while (!monoQueue.isEmpty() && monoQueue.peekLast() < num) {
                monoQueue.pollLast();
            }
            monoQueue.offerLast(num);
        }
        
        // 최댓값이 앞에 있어야 함
        return monoQueue.peekFirst() == 5;
    }
    
    private static boolean testHeapSortVsQuickSort() {
        int[] arr1 = {3, 6, 8, 10, 1, 2, 1};
        int[] arr2 = arr1.clone();
        
        // 힙정렬: 항상 O(n log n), 안정적
        heapSort(arr1);
        
        // 배열의 정렬 라이브러리 (보통 퀵정렬 변형)
        Arrays.sort(arr2);
        
        return Arrays.equals(arr1, arr2); // 결과는 동일
    }
    
    private static void heapSort(int[] arr) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        // 모든 요소를 힙에 삽입
        for (int num : arr) {
            pq.offer(num);
        }
        
        // 정렬된 순서로 다시 배열에 넣기
        for (int i = 0; i < arr.length; i++) {
            arr[i] = pq.poll();
        }
    }
}