package day02;

import java.util.*;

/**
 * 문제 3: 정렬된 배열에서 중복 제거 (Remove Duplicates from Sorted Array) ⭐
 * 
 * 정렬된 배열에서 중복된 원소를 제거하고, 고유한 원소의 개수를 반환하는 문제입니다.
 * 추가 공간을 사용하지 않고 배열을 in-place로 수정해야 합니다.
 * 
 * 예시:
 * 입력: nums = [1,1,2,2,2,3,4,4,5]
 * 출력: 5 (고유한 원소: [1,2,3,4,5])
 * 
 * 제약 조건:
 * - 배열이 이미 정렬되어 있음
 * - O(1) 추가 공간만 사용
 * - 원소의 상대적 순서는 유지
 */
public class Problem3 {
    
    /**
     * 방법 1: 투 포인터 (Two Pointers) O(n) 시간, O(1) 공간
     * 가장 효율적이고 직관적인 방법
     */
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        
        int writeIndex = 0; // 고유한 원소를 저장할 위치
        
        for (int readIndex = 1; readIndex < nums.length; readIndex++) {
            // 현재 원소가 이전과 다르면
            if (nums[readIndex] != nums[writeIndex]) {
                writeIndex++;
                nums[writeIndex] = nums[readIndex];
            }
        }
        
        return writeIndex + 1; // 고유한 원소의 개수
    }
    
    /**
     * 방법 2: Set을 이용한 방법 O(n) 시간, O(n) 공간
     * 배열이 정렬되지 않은 경우에도 사용 가능
     */
    public int removeDuplicatesWithSet(int[] nums) {
        Set<Integer> seen = new LinkedHashSet<>();
        
        for (int num : nums) {
            seen.add(num);
        }
        
        int index = 0;
        for (int num : seen) {
            nums[index++] = num;
        }
        
        return seen.size();
    }
    
    /**
     * 방법 3: 스트림 활용 (Java 8+)
     * 함수형 프로그래밍 스타일
     */
    public int[] removeDuplicatesStream(int[] nums) {
        return Arrays.stream(nums)
                    .distinct()
                    .toArray();
    }
    
    /**
     * 변형 문제: 각 원소가 최대 2번까지만 나타날 수 있도록 하는 경우
     */
    public int removeDuplicatesAllowTwo(int[] nums) {
        if (nums.length <= 2) return nums.length;
        
        int writeIndex = 2;
        
        for (int readIndex = 2; readIndex < nums.length; readIndex++) {
            // 현재 원소가 writeIndex-2 위치의 원소와 다르면 추가
            if (nums[readIndex] != nums[writeIndex - 2]) {
                nums[writeIndex] = nums[readIndex];
                writeIndex++;
            }
        }
        
        return writeIndex;
    }
    
    /**
     * 변형 문제: 중복된 원소들을 배열 끝으로 이동
     */
    public int moveDuplicatesToEnd(int[] nums) {
        if (nums.length <= 1) return nums.length;
        
        int uniqueCount = 1;
        int writeIndex = 1;
        
        for (int readIndex = 1; readIndex < nums.length; readIndex++) {
            if (nums[readIndex] != nums[readIndex - 1]) {
                nums[writeIndex++] = nums[readIndex];
                uniqueCount++;
            }
        }
        
        // 나머지 위치는 중복으로 채움
        int duplicateIndex = 0;
        for (int i = writeIndex; i < nums.length; i++) {
            while (duplicateIndex < writeIndex - 1 && 
                   nums[duplicateIndex] != nums[duplicateIndex + 1]) {
                duplicateIndex++;
            }
            if (duplicateIndex < writeIndex - 1) {
                nums[i] = nums[duplicateIndex];
            }
        }
        
        return uniqueCount;
    }
    
    public static void main(String[] args) {
        Problem3 solution = new Problem3();
        
        System.out.println("=== 중복 제거 문제 테스트 ===");
        
        // 테스트 케이스 1: 기본 케이스
        int[] nums1 = {1, 1, 2, 2, 2, 3, 4, 4, 5};
        int[] original1 = nums1.clone();
        
        int uniqueCount1 = solution.removeDuplicates(nums1);
        System.out.println("테스트 1 원본: " + Arrays.toString(original1));
        System.out.println("테스트 1 결과: " + Arrays.toString(Arrays.copyOf(nums1, uniqueCount1)));
        System.out.println("테스트 1 개수: " + uniqueCount1);
        assert uniqueCount1 == 5 : "테스트 1 실패";
        assert Arrays.equals(Arrays.copyOf(nums1, uniqueCount1), 
                           new int[]{1, 2, 3, 4, 5}) : "테스트 1 배열 실패";
        
        // 테스트 케이스 2: 모든 원소가 같은 경우
        int[] nums2 = {2, 2, 2, 2, 2};
        int uniqueCount2 = solution.removeDuplicates(nums2);
        System.out.println("테스트 2: " + Arrays.toString(Arrays.copyOf(nums2, uniqueCount2)));
        System.out.println("테스트 2 개수: " + uniqueCount2);
        assert uniqueCount2 == 1 : "테스트 2 실패";
        
        // 테스트 케이스 3: 중복이 없는 경우
        int[] nums3 = {1, 2, 3, 4, 5};
        int uniqueCount3 = solution.removeDuplicates(nums3);
        System.out.println("테스트 3: " + Arrays.toString(Arrays.copyOf(nums3, uniqueCount3)));
        System.out.println("테스트 3 개수: " + uniqueCount3);
        assert uniqueCount3 == 5 : "테스트 3 실패";
        
        // 테스트 케이스 4: Set을 이용한 방법
        int[] nums4 = {1, 1, 2, 2, 3, 3};
        int uniqueCount4 = solution.removeDuplicatesWithSet(nums4);
        System.out.println("테스트 4 (Set): " + Arrays.toString(Arrays.copyOf(nums4, uniqueCount4)));
        assert uniqueCount4 == 3 : "테스트 4 실패";
        
        // 테스트 케이스 5: 스트림 방법
        int[] nums5 = {1, 1, 2, 2, 3, 3};
        int[] result5 = solution.removeDuplicatesStream(nums5);
        System.out.println("테스트 5 (Stream): " + Arrays.toString(result5));
        assert Arrays.equals(result5, new int[]{1, 2, 3}) : "테스트 5 실패";
        
        // 테스트 케이스 6: 최대 2개까지 허용
        int[] nums6 = {1, 1, 1, 2, 2, 3, 3, 3, 3};
        int count6 = solution.removeDuplicatesAllowTwo(nums6);
        System.out.println("테스트 6 (최대 2개): " + Arrays.toString(Arrays.copyOf(nums6, count6)));
        assert count6 == 6 : "테스트 6 실패"; // [1,1,2,2,3,3]
        
        // 빈 배열 테스트
        int[] emptyArray = {};
        int emptyCount = solution.removeDuplicates(emptyArray);
        assert emptyCount == 0 : "빈 배열 테스트 실패";
        
        // 단일 원소 테스트
        int[] singleArray = {1};
        int singleCount = solution.removeDuplicates(singleArray);
        assert singleCount == 1 : "단일 원소 테스트 실패";
        
        System.out.println("✅ 모든 테스트 통과!");
        System.out.println("\n📝 학습 포인트:");
        System.out.println("1. 투 포인터: 정렬된 배열에서 가장 효율적 O(n) 시간, O(1) 공간");
        System.out.println("2. Set 활용: 정렬되지 않은 배열에도 사용 가능하지만 O(n) 공간 필요");
        System.out.println("3. 스트림: 함수형 스타일로 간결하지만 새 배열 생성");
        System.out.println("4. in-place 수정으로 메모리 효율성 확보");
        System.out.println("5. 정렬된 배열의 특성 활용 (연속된 중복)");
    }
}