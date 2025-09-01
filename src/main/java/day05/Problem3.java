package day05;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Problem 3: 상위 K개 빈도 요소 (Top K Frequent Elements) - Easy Version
 * 
 * 문제 설명:
 * 정수 배열에서 가장 빈번하게 나타나는 K개의 요소를 반환하는 프로그램을 작성하세요.
 * 답은 임의의 순서로 반환해도 됩니다.
 * 
 * 예시 1:
 * 입력: nums = [1, 1, 1, 2, 2, 3], k = 2
 * 출력: [1, 2]
 * 설명: 1은 3번, 2는 2번, 3은 1번 나타남. 상위 2개는 [1, 2]
 * 
 * 예시 2:
 * 입력: nums = [1], k = 1
 * 출력: [1]
 * 
 * 예시 3:
 * 입력: nums = [4, 1, -1, 2, -1, 2, 3], k = 2
 * 출력: [-1, 2] (또는 [2, -1])
 * 설명: -1과 2가 각각 2번씩 나타남
 */
public class Problem3 {
    
    public static void main(String[] args) {
        System.out.println("=== 상위 K개 빈도 요소 찾기 문제 ===");
        
        // 테스트 케이스 1: 기본 예시
        int[] nums1 = {1, 1, 1, 2, 2, 3};
        int k1 = 2;
        int[] result1 = topKFrequent(nums1, k1);
        Set<Integer> expected1 = Set.of(1, 2);
        Set<Integer> resultSet1 = Arrays.stream(result1).boxed().collect(Collectors.toSet());
        
        System.out.println("테스트 1:");
        System.out.println("입력: " + Arrays.toString(nums1) + ", k = " + k1);
        System.out.println("출력: " + Arrays.toString(result1));
        System.out.println("기댓값: " + expected1);
        assert resultSet1.equals(expected1) : "테스트 1 실패";
        System.out.println("✓ 테스트 1 통과");
        
        // 테스트 케이스 2: 단일 요소
        int[] nums2 = {1};
        int k2 = 1;
        int[] result2 = topKFrequent(nums2, k2);
        int[] expected2 = {1};
        
        System.out.println("\n테스트 2:");
        System.out.println("입력: " + Arrays.toString(nums2) + ", k = " + k2);
        System.out.println("출력: " + Arrays.toString(result2));
        System.out.println("기댓값: " + Arrays.toString(expected2));
        assert Arrays.equals(result2, expected2) : "테스트 2 실패";
        System.out.println("✓ 테스트 2 통과");
        
        // 테스트 케이스 3: 음수 포함
        int[] nums3 = {4, 1, -1, 2, -1, 2, 3};
        int k3 = 2;
        int[] result3 = topKFrequent(nums3, k3);
        Set<Integer> expected3 = Set.of(-1, 2);
        Set<Integer> resultSet3 = Arrays.stream(result3).boxed().collect(Collectors.toSet());
        
        System.out.println("\n테스트 3:");
        System.out.println("입력: " + Arrays.toString(nums3) + ", k = " + k3);
        System.out.println("출력: " + Arrays.toString(result3));
        System.out.println("기댓값: " + expected3);
        assert resultSet3.equals(expected3) : "테스트 3 실패";
        System.out.println("✓ 테스트 3 통과");
        
        // 테스트 케이스 4: 모든 요소의 빈도가 같은 경우
        int[] nums4 = {1, 2, 3, 4, 5};
        int k4 = 3;
        int[] result4 = topKFrequent(nums4, k4);
        
        System.out.println("\n테스트 4:");
        System.out.println("입력: " + Arrays.toString(nums4) + ", k = " + k4);
        System.out.println("출력: " + Arrays.toString(result4));
        assert result4.length == 3 : "테스트 4 실패: 결과 크기가 맞지 않음";
        System.out.println("✓ 테스트 4 통과");
        
        // 테스트 케이스 5: K가 고유 요소 수와 같음
        int[] nums5 = {1, 2, 3, 4, 5, 1, 2, 3, 1, 2, 1};
        int k5 = 5;
        int[] result5 = topKFrequent(nums5, k5);
        
        System.out.println("\n테스트 5:");
        System.out.println("입력: " + Arrays.toString(nums5) + ", k = " + k5);
        System.out.println("출력: " + Arrays.toString(result5));
        assert result5.length == 5 : "테스트 5 실패: 결과 크기가 맞지 않음";
        System.out.println("✓ 테스트 5 통과");
        
        System.out.println("\n🎉 모든 테스트 통과! 상위 K개 빈도 요소 찾기 완료! 🎉");
    }
    
    /**
     * PriorityQueue를 사용한 Top K 빈도 요소 찾기
     * 최소힙을 사용하여 크기를 K로 유지
     * 
     * 시간 복잡도: O(n log k)
     * 공간 복잡도: O(n)
     * 
     * @param nums 입력 배열
     * @param k 상위 k개
     * @return 상위 k개 빈도 요소 배열
     */
    public static int[] topKFrequent(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
        
        // 1. 빈도 계산
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }
        
        // 2. 최소힙을 사용하여 상위 k개 유지
        // Entry를 빈도순으로 정렬 (작은 빈도가 우선)
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = 
            new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());
        
        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            minHeap.offer(entry);
            
            // 힙 크기가 k를 초과하면 최소 빈도 요소 제거
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        
        // 3. 결과 배열 생성
        int[] result = new int[k];
        int index = 0;
        while (!minHeap.isEmpty()) {
            result[index++] = minHeap.poll().getKey();
        }
        
        return result;
    }
    
    /**
     * 정렬을 사용한 간단한 해법 (Easy 버전용)
     * 직관적이고 이해하기 쉬움
     * 
     * 시간 복잡도: O(n + m log m), m은 고유 요소 수
     * 공간 복잡도: O(n)
     */
    public static int[] topKFrequentBySorting(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
        
        // 1. 빈도 계산
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }
        
        // 2. 빈도순으로 정렬
        List<Map.Entry<Integer, Integer>> entryList = new ArrayList<>(frequencyMap.entrySet());
        entryList.sort((a, b) -> b.getValue() - a.getValue()); // 빈도 내림차순
        
        // 3. 상위 k개 추출
        int[] result = new int[Math.min(k, entryList.size())];
        for (int i = 0; i < result.length; i++) {
            result[i] = entryList.get(i).getKey();
        }
        
        return result;
    }
    
    /**
     * 최대힙을 사용한 해법
     * 모든 요소를 힙에 넣고 k개를 꺼냄
     * 
     * 시간 복잡도: O(n + m log m + k log m)
     * 공간 복잡도: O(n)
     */
    public static int[] topKFrequentWithMaxHeap(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
        
        // 1. 빈도 계산
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }
        
        // 2. 최대힙 생성 (빈도 기준)
        PriorityQueue<Map.Entry<Integer, Integer>> maxHeap = 
            new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());
        
        maxHeap.addAll(frequencyMap.entrySet());
        
        // 3. 상위 k개 추출
        int[] result = new int[Math.min(k, maxHeap.size())];
        for (int i = 0; i < result.length; i++) {
            result[i] = maxHeap.poll().getKey();
        }
        
        return result;
    }
    
    /**
     * 버킷 정렬을 사용한 최적 해법
     * 빈도를 인덱스로 사용하여 선형 시간에 해결
     * 
     * 시간 복잡도: O(n)
     * 공간 복잡도: O(n)
     */
    public static int[] topKFrequentBucketSort(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
        
        // 1. 빈도 계산
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }
        
        // 2. 버킷 생성 (인덱스 = 빈도, 값 = 해당 빈도를 가진 숫자들)
        @SuppressWarnings("unchecked")
        List<Integer>[] buckets = new List[nums.length + 1];
        for (int i = 0; i <= nums.length; i++) {
            buckets[i] = new ArrayList<>();
        }
        
        // 3. 빈도별로 버킷에 배치
        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            int frequency = entry.getValue();
            int number = entry.getKey();
            buckets[frequency].add(number);
        }
        
        // 4. 높은 빈도부터 k개 수집
        List<Integer> result = new ArrayList<>();
        for (int i = buckets.length - 1; i >= 0 && result.size() < k; i--) {
            for (int num : buckets[i]) {
                if (result.size() < k) {
                    result.add(num);
                }
            }
        }
        
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
    
    /**
     * 스트림을 사용한 함수형 프로그래밍 해법
     * Java 8+ 스트림 API 활용
     * 
     * 시간 복잡도: O(n + m log m)
     * 공간 복잡도: O(n)
     */
    public static int[] topKFrequentWithStream(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
        
        return Arrays.stream(nums)
            .boxed()
            .collect(Collectors.groupingBy(
                num -> num,
                Collectors.counting()
            ))
            .entrySet()
            .stream()
            .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())
            .limit(k)
            .mapToInt(Map.Entry::getKey)
            .toArray();
    }
    
    /**
     * 빈도 분포를 출력하는 유틸리티 메소드
     */
    public static void printFrequencyDistribution(int[] nums) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }
        
        System.out.println("빈도 분포:");
        frequencyMap.entrySet()
            .stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
            .forEach(entry -> 
                System.out.println("숫자 " + entry.getKey() + ": " + entry.getValue() + "번")
            );
    }
}