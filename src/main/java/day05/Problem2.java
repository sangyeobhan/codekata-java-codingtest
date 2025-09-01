package day05;

import java.util.*;

/**
 * Problem 2: K번째로 큰 요소 (K-th Largest Element) - Easy Version
 * 
 * 문제 설명:
 * 정수 배열에서 K번째로 큰 요소를 찾는 프로그램을 작성하세요.
 * 중복된 값이 있을 수 있으며, 고유한 값이 아닌 정렬된 순서에서의 K번째를 의미합니다.
 * 
 * 예시:
 * 입력: nums = [3, 2, 1, 5, 6, 4], k = 2
 * 출력: 5
 * 설명: 정렬하면 [6, 5, 4, 3, 2, 1]이므로 2번째로 큰 요소는 5
 * 
 * 입력: nums = [3, 2, 3, 1, 2, 4, 5, 5, 6], k = 4
 * 출력: 4
 * 설명: 정렬하면 [6, 5, 5, 4, 3, 3, 2, 2, 1]이므로 4번째로 큰 요소는 4
 */
public class Problem2 {
    
    public static void main(String[] args) {
        System.out.println("=== K번째로 큰 요소 찾기 문제 ===");
        
        // 테스트 케이스 1: 기본 예시
        int[] nums1 = {3, 2, 1, 5, 6, 4};
        int k1 = 2;
        int result1 = findKthLargest(nums1, k1);
        int expected1 = 5;
        
        System.out.println("테스트 1:");
        System.out.println("입력: " + Arrays.toString(nums1) + ", k = " + k1);
        System.out.println("출력: " + result1);
        System.out.println("기댓값: " + expected1);
        assert result1 == expected1 : "테스트 1 실패";
        System.out.println("✓ 테스트 1 통과");
        
        // 테스트 케이스 2: 중복 값이 있는 경우
        int[] nums2 = {3, 2, 3, 1, 2, 4, 5, 5, 6};
        int k2 = 4;
        int result2 = findKthLargest(nums2, k2);
        int expected2 = 4;
        
        System.out.println("\n테스트 2:");
        System.out.println("입력: " + Arrays.toString(nums2) + ", k = " + k2);
        System.out.println("출력: " + result2);
        System.out.println("기댓값: " + expected2);
        assert result2 == expected2 : "테스트 2 실패";
        System.out.println("✓ 테스트 2 통과");
        
        // 테스트 케이스 3: K = 1 (최댓값)
        int[] nums3 = {1, 2, 3, 4, 5};
        int k3 = 1;
        int result3 = findKthLargest(nums3, k3);
        int expected3 = 5;
        
        System.out.println("\n테스트 3:");
        System.out.println("입력: " + Arrays.toString(nums3) + ", k = " + k3);
        System.out.println("출력: " + result3);
        System.out.println("기댓값: " + expected3);
        assert result3 == expected3 : "테스트 3 실패";
        System.out.println("✓ 테스트 3 통과");
        
        // 테스트 케이스 4: K가 배열 크기와 같음 (최솟값)
        int[] nums4 = {7, 10, 4, 3, 20, 15};
        int k4 = 6;
        int result4 = findKthLargest(nums4, k4);
        int expected4 = 3;
        
        System.out.println("\n테스트 4:");
        System.out.println("입력: " + Arrays.toString(nums4) + ", k = " + k4);
        System.out.println("출력: " + result4);
        System.out.println("기댓값: " + expected4);
        assert result4 == expected4 : "테스트 4 실패";
        System.out.println("✓ 테스트 4 통과");
        
        // 테스트 케이스 5: 모든 값이 같은 경우
        int[] nums5 = {1, 1, 1, 1, 1};
        int k5 = 3;
        int result5 = findKthLargest(nums5, k5);
        int expected5 = 1;
        
        System.out.println("\n테스트 5:");
        System.out.println("입력: " + Arrays.toString(nums5) + ", k = " + k5);
        System.out.println("출력: " + result5);
        System.out.println("기댓값: " + expected5);
        assert result5 == expected5 : "테스트 5 실패";
        System.out.println("✓ 테스트 5 통과");
        
        System.out.println("\n🎉 모든 테스트 통과! K번째로 큰 요소 찾기 완료! 🎉");
    }
    
    /**
     * PriorityQueue를 사용한 K번째로 큰 요소 찾기
     * 최소힙을 사용하여 크기를 K로 유지
     * 
     * 시간 복잡도: O(n log k)
     * 공간 복잡도: O(k)
     * 
     * @param nums 입력 배열
     * @param k 찾고자 하는 순서 (1부터 시작)
     * @return K번째로 큰 요소
     */
    public static int findKthLargest(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid input");
        }
        
        // 최소힙을 사용하여 크기를 k로 유지
        // 힙의 루트가 k번째로 큰 요소가 됨
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        for (int num : nums) {
            minHeap.offer(num);
            
            // 힙 크기가 k를 초과하면 최솟값 제거
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        
        return minHeap.peek(); // k번째로 큰 요소
    }
    
    /**
     * 배열 정렬을 사용한 간단한 해법 (Easy 버전용)
     * 직관적이고 구현이 쉬움
     * 
     * 시간 복잡도: O(n log n)
     * 공간 복잡도: O(1) - 정렬할 때 추가 공간 사용 안함
     */
    public static int findKthLargestBySorting(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid input");
        }
        
        // 배열을 복사하여 원본을 보존
        int[] sortedNums = nums.clone();
        
        // 내림차순 정렬
        Arrays.sort(sortedNums);
        
        // k번째로 큰 요소 반환 (배열은 0부터 시작하므로 n-k 인덱스)
        return sortedNums[nums.length - k];
    }
    
    /**
     * Collections와 List를 사용한 해법
     * 자바 컬렉션 프레임워크 활용
     * 
     * 시간 복잡도: O(n log n)
     * 공간 복잡도: O(n)
     */
    public static int findKthLargestWithCollections(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid input");
        }
        
        // 배열을 List로 변환
        List<Integer> numList = new ArrayList<>();
        for (int num : nums) {
            numList.add(num);
        }
        
        // 내림차순 정렬
        Collections.sort(numList, Collections.reverseOrder());
        
        // k번째로 큰 요소 반환
        return numList.get(k - 1);
    }
    
    /**
     * 최대힙을 사용한 해법
     * k개의 요소를 빼내어 k번째 요소를 찾음
     * 
     * 시간 복잡도: O(n + k log n)
     * 공간 복잡도: O(n)
     */
    public static int findKthLargestWithMaxHeap(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid input");
        }
        
        // 최대힙 생성
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        
        // 모든 요소를 힙에 추가
        for (int num : nums) {
            maxHeap.offer(num);
        }
        
        // k-1번 최댓값을 제거
        for (int i = 0; i < k - 1; i++) {
            maxHeap.poll();
        }
        
        // k번째로 큰 요소 반환
        return maxHeap.poll();
    }
    
    /**
     * Quick Select 알고리즘을 사용한 최적 해법
     * 평균적으로 선형 시간 복잡도
     * 
     * 시간 복잡도: 평균 O(n), 최악 O(n²)
     * 공간 복잡도: O(1)
     */
    public static int findKthLargestQuickSelect(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid input");
        }
        
        // k번째로 큰 요소는 정렬된 배열에서 (length - k) 인덱스에 위치
        int targetIndex = nums.length - k;
        
        return quickSelect(nums, 0, nums.length - 1, targetIndex);
    }
    
    private static int quickSelect(int[] nums, int left, int right, int targetIndex) {
        if (left == right) {
            return nums[left];
        }
        
        // 파티션 수행
        int pivotIndex = partition(nums, left, right);
        
        if (pivotIndex == targetIndex) {
            return nums[pivotIndex];
        } else if (pivotIndex < targetIndex) {
            return quickSelect(nums, pivotIndex + 1, right, targetIndex);
        } else {
            return quickSelect(nums, left, pivotIndex - 1, targetIndex);
        }
    }
    
    private static int partition(int[] nums, int left, int right) {
        int pivot = nums[right];
        int i = left;
        
        for (int j = left; j < right; j++) {
            if (nums[j] <= pivot) {
                swap(nums, i, j);
                i++;
            }
        }
        
        swap(nums, i, right);
        return i;
    }
    
    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}