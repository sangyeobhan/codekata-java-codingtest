package day02;

import java.util.*;

/**
 * Day 2 - 배열 핵심 개념 연습
 * 배열과 관련된 핵심 개념들을 assert로 검증하며 학습
 */
public class Day02Concepts {
    
    public static void main(String[] args) {
        System.out.println("=== Day 2 배열 핵심 개념 연습 ===");
        
        // 1. 배열의 참조 특성 이해
        assert testArrayReference() : "문제 1 실패: 배열 참조 특성";
        System.out.println("✓ 문제 1: 배열 참조 특성");
        
        // 2. 배열 복사 vs 참조
        assert testArrayCopy() : "문제 2 실패: 배열 복사";
        System.out.println("✓ 문제 2: 배열 복사 vs 참조");
        
        // 3. 투 포인터 기본 패턴
        assert testTwoPointers() : "문제 3 실패: 투 포인터";
        System.out.println("✓ 문제 3: 투 포인터 패턴");
        
        // 4. 배열에서 최대값/최소값 찾기
        assert testMinMaxFinding() : "문제 4 실패: 최대값/최소값";
        System.out.println("✓ 문제 4: 최대값/최소값 찾기");
        
        // 5. 배열 순회 방법들
        assert testArrayTraversal() : "문제 5 실패: 배열 순회";
        System.out.println("✓ 문제 5: 배열 순회 방법");
        
        // 6. 슬라이딩 윈도우 기본
        assert testSlidingWindow() : "문제 6 실패: 슬라이딩 윈도우";
        System.out.println("✓ 문제 6: 슬라이딩 윈도우");
        
        // 7. 배열 회전 개념
        assert testArrayRotation() : "문제 7 실패: 배열 회전";
        System.out.println("✓ 문제 7: 배열 회전 개념");
        
        // 8. 부분 배열 vs 부분 수열
        assert testSubarrayVsSubsequence() : "문제 8 실패: 부분배열 vs 부분수열";
        System.out.println("✓ 문제 8: 부분배열 vs 부분수열");
        
        // 9. 배열 정렬과 안정성
        assert testArraySorting() : "문제 9 실패: 배열 정렬";
        System.out.println("✓ 문제 9: 배열 정렬과 안정성");
        
        // 10. 이진 탐색 기본
        assert testBinarySearch() : "문제 10 실패: 이진 탐색";
        System.out.println("✓ 문제 10: 이진 탐색 기본");
        
        // 11. 배열 경계 처리
        assert testBoundaryHandling() : "문제 11 실패: 경계 처리";
        System.out.println("✓ 문제 11: 배열 경계 처리");
        
        // 12. 다차원 배열 기초
        assert testMultiDimensionalArray() : "문제 12 실패: 다차원 배열";
        System.out.println("✓ 문제 12: 다차원 배열");
        
        // 13. 배열 vs ArrayList 차이
        assert testArrayVsList() : "문제 13 실패: Array vs ArrayList";
        System.out.println("✓ 문제 13: Array vs ArrayList");
        
        // 14. 배열에서 중복 탐지
        assert testDuplicateDetection() : "문제 14 실패: 중복 탐지";
        System.out.println("✓ 문제 14: 중복 탐지");
        
        // 15. Prefix Sum 개념
        assert testPrefixSum() : "문제 15 실패: Prefix Sum";
        System.out.println("✓ 문제 15: Prefix Sum 개념");
        
        // 16. 배열 파티셔닝
        assert testArrayPartition() : "문제 16 실패: 배열 파티셔닝";
        System.out.println("✓ 문제 16: 배열 파티셔닝");
        
        // 17. 배열 병합
        assert testArrayMerging() : "문제 17 실패: 배열 병합";
        System.out.println("✓ 문제 17: 배열 병합");
        
        // 18. 배열에서 K번째 원소
        assert testKthElement() : "문제 18 실패: K번째 원소";
        System.out.println("✓ 문제 18: K번째 원소");
        
        // 19. 배열 순열과 조합
        assert testPermutationCombination() : "문제 19 실패: 순열과 조합";
        System.out.println("✓ 문제 19: 순열과 조합");
        
        // 20. 배열 메모리 효율성
        assert testMemoryEfficiency() : "문제 20 실패: 메모리 효율성";
        System.out.println("✓ 문제 20: 메모리 효율성");
        
        System.out.println("\n🎉 모든 배열 개념 테스트 통과! 🎉");
    }
    
    private static boolean testArrayReference() {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = arr1;
        int[] arr3 = {1, 2, 3};
        
        arr2[0] = 10;
        return arr1[0] == 10 && arr3[0] == 1;
    }
    
    private static boolean testArrayCopy() {
        int[] original = {1, 2, 3, 4, 5};
        int[] shallow = original;
        int[] deep = Arrays.copyOf(original, original.length);
        
        original[0] = 100;
        return shallow[0] == 100 && deep[0] == 1;
    }
    
    private static boolean testTwoPointers() {
        int[] arr = {1, 2, 3, 4, 5};
        int left = 0, right = arr.length - 1;
        boolean isSymmetric = true;
        
        while (left < right) {
            if (arr[left] + arr[right] != 6) {
                isSymmetric = false;
                break;
            }
            left++;
            right--;
        }
        return isSymmetric;
    }
    
    private static boolean testMinMaxFinding() {
        int[] arr = {3, 1, 4, 1, 5, 9, 2, 6};
        
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int num : arr) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }
        return min == 1 && max == 9;
    }
    
    private static boolean testArrayTraversal() {
        int[] arr = {1, 2, 3, 4, 5};
        int sum1 = 0, sum2 = 0, sum3 = 0;
        
        // 전통적인 for 루프
        for (int i = 0; i < arr.length; i++) {
            sum1 += arr[i];
        }
        
        // enhanced for 루프
        for (int num : arr) {
            sum2 += num;
        }
        
        // while 루프
        int i = 0;
        while (i < arr.length) {
            sum3 += arr[i++];
        }
        
        return sum1 == 15 && sum2 == 15 && sum3 == 15;
    }
    
    private static boolean testSlidingWindow() {
        int[] arr = {1, 2, 3, 4, 5};
        int windowSize = 3;
        int maxSum = Integer.MIN_VALUE;
        
        // 첫 번째 윈도우 합
        int currentSum = 0;
        for (int i = 0; i < windowSize; i++) {
            currentSum += arr[i];
        }
        maxSum = currentSum;
        
        // 슬라이딩 윈도우
        for (int i = windowSize; i < arr.length; i++) {
            currentSum += arr[i] - arr[i - windowSize];
            maxSum = Math.max(maxSum, currentSum);
        }
        
        return maxSum == 12; // 3+4+5
    }
    
    private static boolean testArrayRotation() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] expected = {4, 5, 1, 2, 3};
        rotateRight(arr, 2);
        
        return Arrays.equals(arr, expected);
    }
    
    private static void rotateRight(int[] arr, int k) {
        k %= arr.length;
        reverse(arr, 0, arr.length - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, arr.length - 1);
    }
    
    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    
    private static boolean testSubarrayVsSubsequence() {
        int[] arr = {1, 2, 3, 4};
        
        // 부분배열: 연속된 원소들
        int[] subarray = Arrays.copyOfRange(arr, 1, 3); // {2, 3}
        
        // 부분수열: 순서만 유지 (연속X)
        int[] subsequence = {1, 3, 4}; // 원본에서 2를 제외
        
        return subarray.length == 2 && subarray[0] == 2 && 
               subsequence.length == 3 && subsequence[1] == 3;
    }
    
    private static boolean testArraySorting() {
        int[] arr = {3, 1, 4, 1, 5};
        int[] original = Arrays.copyOf(arr, arr.length);
        
        Arrays.sort(arr);
        return !Arrays.equals(arr, original) && arr[0] == 1 && arr[4] == 5;
    }
    
    private static boolean testBinarySearch() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int target = 7;
        
        int index = Arrays.binarySearch(arr, target);
        return index == 6; // 0-indexed
    }
    
    private static boolean testBoundaryHandling() {
        int[] arr = {1, 2, 3};
        
        // 안전한 접근
        int first = arr.length > 0 ? arr[0] : -1;
        int last = arr.length > 0 ? arr[arr.length - 1] : -1;
        
        return first == 1 && last == 3;
    }
    
    private static boolean testMultiDimensionalArray() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        
        int sum = 0;
        for (int[] row : matrix) {
            for (int val : row) {
                sum += val;
            }
        }
        
        return sum == 45 && matrix[1][1] == 5;
    }
    
    private static boolean testArrayVsList() {
        // 배열: 고정 크기, 빠른 접근
        int[] array = new int[5];
        array[0] = 1;
        
        // ArrayList: 동적 크기, 메소드 풍부
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        
        return array.length == 5 && list.size() == 1;
    }
    
    private static boolean testDuplicateDetection() {
        int[] arr = {1, 2, 3, 2, 4};
        Set<Integer> seen = new HashSet<>();
        boolean hasDuplicate = false;
        
        for (int num : arr) {
            if (!seen.add(num)) {
                hasDuplicate = true;
                break;
            }
        }
        
        return hasDuplicate;
    }
    
    private static boolean testPrefixSum() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] prefixSum = new int[arr.length + 1];
        
        for (int i = 0; i < arr.length; i++) {
            prefixSum[i + 1] = prefixSum[i] + arr[i];
        }
        
        // 구간 합 [1, 3] = prefixSum[4] - prefixSum[1] = 10 - 1 = 9
        int rangeSum = prefixSum[4] - prefixSum[1];
        return rangeSum == 9; // 2+3+4
    }
    
    private static boolean testArrayPartition() {
        int[] arr = {1, 3, 2, 4, 5};
        int pivot = partition(arr, 0, arr.length - 1);
        
        return pivot >= 0 && pivot < arr.length;
    }
    
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }
    
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    private static boolean testArrayMerging() {
        int[] arr1 = {1, 3, 5};
        int[] arr2 = {2, 4, 6};
        int[] merged = new int[arr1.length + arr2.length];
        
        int i = 0, j = 0, k = 0;
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]) {
                merged[k++] = arr1[i++];
            } else {
                merged[k++] = arr2[j++];
            }
        }
        
        while (i < arr1.length) merged[k++] = arr1[i++];
        while (j < arr2.length) merged[k++] = arr2[j++];
        
        return merged[0] == 1 && merged[5] == 6;
    }
    
    private static boolean testKthElement() {
        int[] arr = {3, 1, 4, 1, 5, 9, 2, 6};
        Arrays.sort(arr);
        
        int k = 3;
        int kthSmallest = arr[k - 1]; // 0-indexed
        return kthSmallest == 2;
    }
    
    private static boolean testPermutationCombination() {
        int[] arr = {1, 2, 3};
        
        // 순열: 순서 중요 (3! = 6가지)
        // 조합: 순서 무관 (C(3,2) = 3가지)
        
        return factorial(3) == 6 && combination(3, 2) == 3;
    }
    
    private static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
    
    private static int combination(int n, int r) {
        return factorial(n) / (factorial(r) * factorial(n - r));
    }
    
    private static boolean testMemoryEfficiency() {
        // 프리미티브 배열 vs 객체 배열
        int[] primitives = new int[1000]; // 4KB (4 bytes * 1000)
        Integer[] objects = new Integer[1000]; // 훨씬 더 큼 (객체 오버헤드)
        
        return primitives.length == objects.length;
    }
}