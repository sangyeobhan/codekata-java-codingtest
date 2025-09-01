package day02;

import java.util.*;

/**
 * 문제 1: 두 수의 합 (Two Sum) ⭐
 * 
 * 배열에서 두 수를 더해서 target이 되는 인덱스 쌍을 찾는 문제입니다.
 * 
 * 예시:
 * 입력: nums = [2, 7, 11, 15], target = 9
 * 출력: [0, 1] (nums[0] + nums[1] = 2 + 7 = 9)
 * 
 * 제약 조건:
 * - 같은 원소를 두 번 사용할 수 없음
 * - 정확히 하나의 해답이 존재함을 보장
 */
public class Problem1 {
    
    /**
     * 방법 1: 브루트 포스 O(n²)
     * 모든 쌍을 확인하는 직관적인 방법
     */
    public int[] twoSumBruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1}; // 해답이 없는 경우
    }
    
    /**
     * 방법 2: HashMap 활용 O(n)
     * 한 번의 순회로 해결하는 최적화된 방법
     */
    public int[] twoSumHashMap(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            
            map.put(nums[i], i);
        }
        
        return new int[]{-1, -1}; // 해답이 없는 경우
    }
    
    /**
     * 방법 3: 정렬 + 투 포인터 O(n log n)
     * 인덱스가 아닌 값만 필요한 경우 사용
     */
    public boolean twoSumExists(int[] nums, int target) {
        Arrays.sort(nums);
        int left = 0, right = nums.length - 1;
        
        while (left < right) {
            int sum = nums[left] + nums[right];
            if (sum == target) {
                return true;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        
        return false;
    }
    
    public static void main(String[] args) {
        Problem1 solution = new Problem1();
        
        System.out.println("=== 두 수의 합 문제 테스트 ===");
        
        // 테스트 케이스 1
        int[] nums1 = {2, 7, 11, 15};
        int target1 = 9;
        
        int[] result1 = solution.twoSumBruteForce(nums1, target1);
        System.out.println("테스트 1 (브루트 포스): " + Arrays.toString(result1));
        
        int[] result2 = solution.twoSumHashMap(nums1, target1);
        System.out.println("테스트 1 (HashMap): " + Arrays.toString(result2));
        
        boolean exists1 = solution.twoSumExists(nums1.clone(), target1);
        System.out.println("테스트 1 (존재 여부): " + exists1);
        
        // 테스트 케이스 2
        int[] nums2 = {3, 2, 4};
        int target2 = 6;
        
        int[] result3 = solution.twoSumHashMap(nums2, target2);
        System.out.println("테스트 2: " + Arrays.toString(result3));
        
        // 테스트 케이스 3
        int[] nums3 = {3, 3};
        int target3 = 6;
        
        int[] result4 = solution.twoSumHashMap(nums3, target3);
        System.out.println("테스트 3: " + Arrays.toString(result4));
        
        // 검증
        assert Arrays.equals(result1, new int[]{0, 1}) : "테스트 1 브루트 포스 실패";
        assert Arrays.equals(result2, new int[]{0, 1}) : "테스트 1 HashMap 실패";
        assert exists1 : "테스트 1 존재 여부 실패";
        assert Arrays.equals(result3, new int[]{1, 2}) : "테스트 2 실패";
        assert Arrays.equals(result4, new int[]{0, 1}) : "테스트 3 실패";
        
        System.out.println("✅ 모든 테스트 통과!");
        System.out.println("\n📝 학습 포인트:");
        System.out.println("1. 브루트 포스: O(n²) 시간, O(1) 공간 - 직관적이지만 느림");
        System.out.println("2. HashMap: O(n) 시간, O(n) 공간 - 가장 효율적");
        System.out.println("3. 투 포인터: O(n log n) 시간, O(1) 공간 - 정렬된 배열에 유용");
    }
}