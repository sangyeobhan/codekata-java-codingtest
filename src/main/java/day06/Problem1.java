package day06;

import java.util.*;

/**
 * Problem 1: Two Sum (⭐ 쉬움)
 * 
 * 문제: 정수 배열 nums와 정수 target이 주어졌을 때, 
 *      두 수의 합이 target이 되는 두 수의 인덱스를 반환하세요.
 * 
 * 제약사항:
 * - 각 입력에 대해 정확히 하나의 해답이 존재
 * - 같은 원소를 두 번 사용할 수 없음
 * - 답은 어떤 순서로 반환해도 됨
 * 
 * 예시:
 * Input: nums = [2,7,11,15], target = 9
 * Output: [0,1]
 * 설명: nums[0] + nums[1] = 2 + 7 = 9
 */
public class Problem1 {
    
    /**
     * HashMap을 사용한 O(n) 해결법
     * 핵심 아이디어: 각 원소에 대해 (target - 현재값)이 이미 맵에 있는지 확인
     */
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            
            // complement가 이미 맵에 있다면 해답 발견
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            
            // 현재 값과 인덱스를 맵에 저장
            map.put(nums[i], i);
        }
        
        // 문제에서 해답이 항상 존재한다고 보장했으므로 도달하지 않음
        throw new IllegalArgumentException("No two sum solution");
    }
    
    /**
     * 브루트 포스 해결법 (참고용) - O(n²)
     */
    public static int[] twoSumBruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        throw new IllegalArgumentException("No two sum solution");
    }
    
    /**
     * 모든 Two Sum 쌍을 찾는 변형 문제
     */
    public static List<int[]> findAllTwoSumPairs(int[] nums, int target) {
        List<int[]> result = new ArrayList<>();
        Map<Integer, List<Integer>> indexMap = new HashMap<>();
        
        // 각 값에 대해 인덱스 리스트 구성
        for (int i = 0; i < nums.length; i++) {
            indexMap.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        
        Set<Integer> visited = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            
            if (visited.contains(nums[i])) continue;
            
            if (complement == nums[i]) {
                // 같은 값 두 개가 필요한 경우
                List<Integer> indices = indexMap.get(nums[i]);
                if (indices.size() >= 2) {
                    result.add(new int[]{indices.get(0), indices.get(1)});
                }
            } else if (indexMap.containsKey(complement) && !visited.contains(complement)) {
                // 다른 값 두 개
                result.add(new int[]{i, indexMap.get(complement).get(0)});
            }
            
            visited.add(nums[i]);
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Two Sum 문제 테스트 ===");
        
        // 테스트 케이스 1
        int[] nums1 = {2, 7, 11, 15};
        int target1 = 9;
        int[] result1 = twoSum(nums1, target1);
        System.out.println("Test 1:");
        System.out.println("Input: " + Arrays.toString(nums1) + ", target = " + target1);
        System.out.println("Output: " + Arrays.toString(result1));
        System.out.println("Verification: " + nums1[result1[0]] + " + " + nums1[result1[1]] + " = " + 
                          (nums1[result1[0]] + nums1[result1[1]]));
        System.out.println();
        
        // 테스트 케이스 2
        int[] nums2 = {3, 2, 4};
        int target2 = 6;
        int[] result2 = twoSum(nums2, target2);
        System.out.println("Test 2:");
        System.out.println("Input: " + Arrays.toString(nums2) + ", target = " + target2);
        System.out.println("Output: " + Arrays.toString(result2));
        System.out.println("Verification: " + nums2[result2[0]] + " + " + nums2[result2[1]] + " = " + 
                          (nums2[result2[0]] + nums2[result2[1]]));
        System.out.println();
        
        // 테스트 케이스 3: 같은 값 두 개
        int[] nums3 = {3, 3};
        int target3 = 6;
        int[] result3 = twoSum(nums3, target3);
        System.out.println("Test 3:");
        System.out.println("Input: " + Arrays.toString(nums3) + ", target = " + target3);
        System.out.println("Output: " + Arrays.toString(result3));
        System.out.println("Verification: " + nums3[result3[0]] + " + " + nums3[result3[1]] + " = " + 
                          (nums3[result3[0]] + nums3[result3[1]]));
        System.out.println();
        
        // 성능 비교 테스트
        int[] largeArray = new int[10000];
        Random random = new Random(42);
        for (int i = 0; i < largeArray.length; i++) {
            largeArray[i] = random.nextInt(1000);
        }
        largeArray[5000] = 123;
        largeArray[7500] = 456;
        int targetLarge = 123 + 456;
        
        long startTime = System.nanoTime();
        int[] resultHashMap = twoSum(largeArray, targetLarge);
        long hashMapTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        int[] resultBruteForce = twoSumBruteForce(largeArray, targetLarge);
        long bruteForceTime = System.nanoTime() - startTime;
        
        System.out.println("성능 비교 (배열 크기: 10,000):");
        System.out.println("HashMap 방법: " + hashMapTime / 1000 + " μs");
        System.out.println("Brute Force 방법: " + bruteForceTime / 1000 + " μs");
        System.out.println("성능 차이: " + (bruteForceTime / hashMapTime) + "배");
        
        // 모든 쌍 찾기 테스트
        int[] nums4 = {1, 2, 3, 2, 4, 1};
        int target4 = 5;
        List<int[]> allPairs = findAllTwoSumPairs(nums4, target4);
        System.out.println("\\n모든 Two Sum 쌍 찾기:");
        System.out.println("Input: " + Arrays.toString(nums4) + ", target = " + target4);
        System.out.println("모든 쌍:");
        for (int[] pair : allPairs) {
            System.out.println("  인덱스 [" + pair[0] + ", " + pair[1] + "] -> " +
                             nums4[pair[0]] + " + " + nums4[pair[1]] + " = " +
                             (nums4[pair[0]] + nums4[pair[1]]));
        }
        
        System.out.println("\\n✅ Two Sum 문제 해결 완료!");
        System.out.println("📚 학습 포인트:");
        System.out.println("  - HashMap을 활용한 O(n) 시간복잡도 최적화");
        System.out.println("  - complement 패턴: target - current_value");
        System.out.println("  - 해시 테이블의 빠른 조회 특성 활용");
    }
}