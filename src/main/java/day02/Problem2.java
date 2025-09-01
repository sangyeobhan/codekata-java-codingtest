package day02;

import java.util.*;

/**
 * 문제 2: 배열 회전 (Rotate Array) ⭐
 * 
 * 배열을 오른쪽으로 k만큼 회전시키는 문제입니다.
 * 
 * 예시:
 * 입력: nums = [1,2,3,4,5,6,7], k = 3
 * 출력: [5,6,7,1,2,3,4]
 * 
 * 제약 조건:
 * - 추가 공간을 최소화해야 함 (in-place 권장)
 * - k는 배열 길이보다 클 수 있음
 */
public class Problem2 {
    
    /**
     * 방법 1: 추가 배열 사용 O(n) 시간, O(n) 공간
     * 가장 직관적인 방법
     */
    public void rotateWithExtraArray(int[] nums, int k) {
        int n = nums.length;
        k = k % n; // k가 배열 길이보다 큰 경우 처리
        
        int[] temp = new int[n];
        
        // 회전 후의 위치에 원소들을 저장
        for (int i = 0; i < n; i++) {
            temp[(i + k) % n] = nums[i];
        }
        
        // 원본 배열에 복사
        System.arraycopy(temp, 0, nums, 0, n);
    }
    
    /**
     * 방법 2: 순환 교체 O(n) 시간, O(1) 공간
     * 각 원소를 최종 위치로 직접 이동
     */
    public void rotateCyclic(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        
        int count = 0; // 이동된 원소 개수
        
        for (int start = 0; count < n; start++) {
            int current = start;
            int prev = nums[start];
            
            do {
                int next = (current + k) % n;
                int temp = nums[next];
                nums[next] = prev;
                prev = temp;
                current = next;
                count++;
            } while (start != current);
        }
    }
    
    /**
     * 방법 3: 배열 뒤집기 O(n) 시간, O(1) 공간
     * 가장 우아하고 이해하기 쉬운 방법
     */
    public void rotateReverse(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        
        // 전체 배열 뒤집기
        reverse(nums, 0, n - 1);
        // 처음 k개 원소 뒤집기
        reverse(nums, 0, k - 1);
        // 나머지 원소들 뒤집기
        reverse(nums, k, n - 1);
    }
    
    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
    
    /**
     * 방법 4: 브루트 포스 O(n*k) 시간, O(1) 공간
     * k번 한 칸씩 회전 (비효율적이지만 이해하기 쉬움)
     */
    public void rotateBruteForce(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        
        for (int i = 0; i < k; i++) {
            rotateByOne(nums);
        }
    }
    
    private void rotateByOne(int[] nums) {
        int temp = nums[nums.length - 1];
        for (int i = nums.length - 1; i > 0; i--) {
            nums[i] = nums[i - 1];
        }
        nums[0] = temp;
    }
    
    // 배열을 왼쪽으로 회전시키는 메소드도 구현
    public void rotateLeft(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        
        // 왼쪽 k만큼 회전 = 오른쪽 (n-k)만큼 회전
        rotateReverse(nums, n - k);
    }
    
    public static void main(String[] args) {
        Problem2 solution = new Problem2();
        
        System.out.println("=== 배열 회전 문제 테스트 ===");
        
        // 테스트 케이스 1: 기본 케이스
        int[] nums1 = {1, 2, 3, 4, 5, 6, 7};
        int k1 = 3;
        int[] expected1 = {5, 6, 7, 1, 2, 3, 4};
        
        int[] test1 = nums1.clone();
        solution.rotateWithExtraArray(test1, k1);
        System.out.println("테스트 1 (추가 배열): " + Arrays.toString(test1));
        assert Arrays.equals(test1, expected1) : "테스트 1 실패";
        
        int[] test2 = nums1.clone();
        solution.rotateCyclic(test2, k1);
        System.out.println("테스트 1 (순환 교체): " + Arrays.toString(test2));
        assert Arrays.equals(test2, expected1) : "테스트 2 실패";
        
        int[] test3 = nums1.clone();
        solution.rotateReverse(test3, k1);
        System.out.println("테스트 1 (배열 뒤집기): " + Arrays.toString(test3));
        assert Arrays.equals(test3, expected1) : "테스트 3 실패";
        
        // 테스트 케이스 2: k가 배열 길이보다 큰 경우
        int[] nums2 = {1, 2, 3};
        int k2 = 4; // 4 % 3 = 1
        int[] expected2 = {3, 1, 2};
        
        int[] test4 = nums2.clone();
        solution.rotateReverse(test4, k2);
        System.out.println("테스트 2 (k > n): " + Arrays.toString(test4));
        assert Arrays.equals(test4, expected2) : "테스트 4 실패";
        
        // 테스트 케이스 3: 왼쪽 회전
        int[] nums3 = {1, 2, 3, 4, 5};
        int k3 = 2;
        int[] expected3 = {3, 4, 5, 1, 2};
        
        int[] test5 = nums3.clone();
        solution.rotateLeft(test5, k3);
        System.out.println("테스트 3 (왼쪽 회전): " + Arrays.toString(test5));
        assert Arrays.equals(test5, expected3) : "테스트 5 실패";
        
        // 테스트 케이스 4: 단일 원소
        int[] nums4 = {1};
        int[] test6 = nums4.clone();
        solution.rotateReverse(test6, 1);
        System.out.println("테스트 4 (단일 원소): " + Arrays.toString(test6));
        assert Arrays.equals(test6, new int[]{1}) : "테스트 6 실패";
        
        System.out.println("✅ 모든 테스트 통과!");
        System.out.println("\n📝 학습 포인트:");
        System.out.println("1. 추가 배열: O(n) 시간, O(n) 공간 - 가장 직관적");
        System.out.println("2. 순환 교체: O(n) 시간, O(1) 공간 - 복잡하지만 효율적");
        System.out.println("3. 배열 뒤집기: O(n) 시간, O(1) 공간 - 가장 우아한 해법");
        System.out.println("4. k % n 처리로 불필요한 회전 방지");
        System.out.println("5. 왼쪽 회전 = 오른쪽 (n-k) 회전");
    }
}