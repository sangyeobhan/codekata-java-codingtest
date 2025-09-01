package day05;

import java.util.*;

/**
 * Problem 1: 슬라이딩 윈도우 최댓값 (Sliding Window Maximum) - Easy Version
 * 
 * 문제 설명:
 * 정수 배열과 윈도우 크기 k가 주어질 때,
 * 크기가 k인 슬라이딩 윈도우가 배열을 왼쪽에서 오른쪽으로 이동하면서
 * 각 위치에서 윈도우 내의 최댓값을 구하는 프로그램을 작성하세요.
 * 
 * 예시:
 * 입력: nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 3
 * 출력: [3, 3, 5, 5, 6, 7]
 * 
 * 설명:
 * Window position                Max
 * ---------------               -----
 * [1  3  -1] -3  5  3  6  7       3
 *  1 [3  -1  -3] 5  3  6  7       3
 *  1  3 [-1  -3   5] 3  6  7      5
 *  1  3  -1 [-3   5  3] 6  7      5
 *  1  3  -1  -3  [5  3  6] 7      6
 *  1  3  -1  -3   5 [3  6  7]     7
 */
public class Problem1 {
    
    public static void main(String[] args) {
        System.out.println("=== 슬라이딩 윈도우 최댓값 문제 ===");
        
        // 테스트 케이스 1: 기본 예시
        int[] nums1 = {1, 3, -1, -3, 5, 3, 6, 7};
        int k1 = 3;
        int[] result1 = slidingWindowMaximum(nums1, k1);
        int[] expected1 = {3, 3, 5, 5, 6, 7};
        
        System.out.println("테스트 1:");
        System.out.println("입력: " + Arrays.toString(nums1) + ", k = " + k1);
        System.out.println("출력: " + Arrays.toString(result1));
        System.out.println("기댓값: " + Arrays.toString(expected1));
        assert Arrays.equals(result1, expected1) : "테스트 1 실패";
        System.out.println("✓ 테스트 1 통과");
        
        // 테스트 케이스 2: 작은 배열
        int[] nums2 = {1, -1};
        int k2 = 1;
        int[] result2 = slidingWindowMaximum(nums2, k2);
        int[] expected2 = {1, -1};
        
        System.out.println("\n테스트 2:");
        System.out.println("입력: " + Arrays.toString(nums2) + ", k = " + k2);
        System.out.println("출력: " + Arrays.toString(result2));
        System.out.println("기댓값: " + Arrays.toString(expected2));
        assert Arrays.equals(result2, expected2) : "테스트 2 실패";
        System.out.println("✓ 테스트 2 통과");
        
        // 테스트 케이스 3: 윈도우 크기가 배열 크기와 같음
        int[] nums3 = {1, 3, 1, 2, 0, 5};
        int k3 = 6;
        int[] result3 = slidingWindowMaximum(nums3, k3);
        int[] expected3 = {5};
        
        System.out.println("\n테스트 3:");
        System.out.println("입력: " + Arrays.toString(nums3) + ", k = " + k3);
        System.out.println("출력: " + Arrays.toString(result3));
        System.out.println("기댓값: " + Arrays.toString(expected3));
        assert Arrays.equals(result3, expected3) : "테스트 3 실패";
        System.out.println("✓ 테스트 3 통과");
        
        // 테스트 케이스 4: 단조 증가 배열
        int[] nums4 = {1, 2, 3, 4, 5};
        int k4 = 3;
        int[] result4 = slidingWindowMaximum(nums4, k4);
        int[] expected4 = {3, 4, 5};
        
        System.out.println("\n테스트 4:");
        System.out.println("입력: " + Arrays.toString(nums4) + ", k = " + k4);
        System.out.println("출력: " + Arrays.toString(result4));
        System.out.println("기댓값: " + Arrays.toString(expected4));
        assert Arrays.equals(result4, expected4) : "테스트 4 실패";
        System.out.println("✓ 테스트 4 통과");
        
        System.out.println("\n🎉 모든 테스트 통과! 슬라이딩 윈도우 최댓값 구현 완료! 🎉");
    }
    
    /**
     * 슬라이딩 윈도우 최댓값을 구하는 메소드
     * Deque를 사용한 단조 큐(Monotonic Queue) 접근법
     * 
     * 시간 복잡도: O(n)
     * 공간 복잡도: O(k)
     * 
     * @param nums 입력 배열
     * @param k 윈도우 크기
     * @return 각 윈도우의 최댓값 배열
     */
    public static int[] slidingWindowMaximum(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
        
        if (k == 1) {
            return nums.clone();
        }
        
        int n = nums.length;
        int[] result = new int[n - k + 1];
        
        // Deque에 배열의 인덱스를 저장 (값이 아닌 인덱스!)
        // 단조 감소 순서를 유지 (앞쪽이 가장 큰 값)
        Deque<Integer> deque = new ArrayDeque<>();
        
        for (int i = 0; i < n; i++) {
            // 1. 윈도우 범위를 벗어난 인덱스 제거
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            
            // 2. 현재 값보다 작거나 같은 값들의 인덱스를 뒤에서 제거
            // (단조 감소 순서 유지를 위해)
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }
            
            // 3. 현재 인덱스를 deque에 추가
            deque.offerLast(i);
            
            // 4. 윈도우 크기가 k에 도달하면 최댓값을 결과에 추가
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        
        return result;
    }
    
    /**
     * 간단한 브루트 포스 접근법 (Easy 버전을 위한 직관적인 해법)
     * 작은 배열에서 사용하기 좋음
     * 
     * 시간 복잡도: O(n * k)
     * 공간 복잡도: O(1)
     */
    public static int[] slidingWindowMaximumBruteForce(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
        
        int n = nums.length;
        int[] result = new int[n - k + 1];
        
        for (int i = 0; i <= n - k; i++) {
            int max = nums[i];
            for (int j = i + 1; j < i + k; j++) {
                max = Math.max(max, nums[j]);
            }
            result[i] = max;
        }
        
        return result;
    }
    
    /**
     * PriorityQueue를 사용한 해법
     * 직관적이지만 로그 시간이 소요됨
     * 
     * 시간 복잡도: O(n * log k)
     * 공간 복잡도: O(k)
     */
    public static int[] slidingWindowMaximumWithPriorityQueue(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
        
        int n = nums.length;
        int[] result = new int[n - k + 1];
        
        // 최대힙: 값과 인덱스를 함께 저장
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        
        for (int i = 0; i < n; i++) {
            // 현재 값을 힙에 추가
            maxHeap.offer(new int[]{nums[i], i});
            
            // 윈도우 범위를 벗어난 요소들을 제거
            while (!maxHeap.isEmpty() && maxHeap.peek()[1] <= i - k) {
                maxHeap.poll();
            }
            
            // 윈도우 크기가 k에 도달하면 최댓값을 결과에 추가
            if (i >= k - 1) {
                result[i - k + 1] = maxHeap.peek()[0];
            }
        }
        
        return result;
    }
}