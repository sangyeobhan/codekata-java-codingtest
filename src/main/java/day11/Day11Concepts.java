package day11;

import java.util.*;
import java.util.function.Function;

/**
 * Day 11 - 정렬과 이진탐색 핵심 개념 연습
 * 정렬 알고리즘과 이진탐색의 핵심 개념들을 assert로 검증하며 학습
 */
public class Day11Concepts {
    
    public static void main(String[] args) {
        System.out.println("=== Day 11 정렬과 이진탐색 개념 연습 ===");
        
        // 1. Comparable vs Comparator 실전 활용
        assert testComparableVsComparator() : "문제 1 실패: Comparable vs Comparator";
        System.out.println("✓ 문제 1: Comparable vs Comparator");
        
        // 2. 안정 정렬 vs 불안정 정렬
        assert testStableVsUnstableSort() : "문제 2 실패: 안정 정렬";
        System.out.println("✓ 문제 2: 안정 정렬 vs 불안정 정렬");
        
        // 3. Arrays.sort() vs Collections.sort() 차이
        assert testArraysVsCollectionsSort() : "문제 3 실패: Arrays vs Collections sort";
        System.out.println("✓ 문제 3: Arrays vs Collections sort");
        
        // 4. 람다식과 메소드 참조를 이용한 정렬
        assert testLambdaMethodReference() : "문제 4 실패: 람다식 정렬";
        System.out.println("✓ 문제 4: 람다식과 메소드 참조 정렬");
        
        // 5. Comparator.comparing() 체이닝
        assert testComparatorChaining() : "문제 5 실패: Comparator 체이닝";
        System.out.println("✓ 문제 5: Comparator 체이닝");
        
        // 6. 이진탐색 기본 원리
        assert testBinarySearchPrinciple() : "문제 6 실패: 이진탐색 원리";
        System.out.println("✓ 문제 6: 이진탐색 기본 원리");
        
        // 7. lower_bound vs upper_bound 개념
        assert testLowerUpperBound() : "문제 7 실패: Lower/Upper Bound";
        System.out.println("✓ 문제 7: Lower/Upper Bound");
        
        // 8. 이진탐색 변형: 회전된 배열
        assert testRotatedArraySearch() : "문제 8 실패: 회전 배열 탐색";
        System.out.println("✓ 문제 8: 회전된 배열 탐색");
        
        // 9. 이진탐색으로 답 찾기 (매개변수 탐색)
        assert testParametricSearch() : "문제 9 실패: 매개변수 탐색";
        System.out.println("✓ 문제 9: 매개변수 탐색");
        
        // 10. 정렬 알고리즘 시간복잡도 비교
        assert testSortTimeComplexity() : "문제 10 실패: 정렬 시간복잡도";
        System.out.println("✓ 문제 10: 정렬 시간복잡도");
        
        // 11. 부분 정렬과 K번째 요소
        assert testPartialSortKthElement() : "문제 11 실패: 부분 정렬";
        System.out.println("✓ 문제 11: 부분 정렬과 K번째 요소");
        
        // 12. 정렬된 배열 병합
        assert testMergeSortedArrays() : "문제 12 실패: 정렬 배열 병합";
        System.out.println("✓ 문제 12: 정렬된 배열 병합");
        
        // 13. TreeMap/TreeSet의 정렬 특성
        assert testTreeSortedCollections() : "문제 13 실패: Tree 컬렉션 정렬";
        System.out.println("✓ 문제 13: TreeMap/TreeSet 정렬");
        
        // 14. 커스텀 객체 다중 기준 정렬
        assert testMultiCriteriaSort() : "문제 14 실패: 다중 기준 정렬";
        System.out.println("✓ 문제 14: 다중 기준 정렬");
        
        // 15. Stream API 정렬과 수집
        assert testStreamSorting() : "문제 15 실패: Stream 정렬";
        System.out.println("✓ 문제 15: Stream API 정렬");
        
        System.out.println("\\n🎉 모든 정렬과 이진탐색 개념 테스트 통과! 🎉");
    }
    
    static class Person implements Comparable<Person> {
        String name;
        int age;
        
        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        @Override
        public int compareTo(Person other) {
            return Integer.compare(this.age, other.age); // 나이순 정렬
        }
        
        @Override
        public String toString() {
            return name + "(" + age + ")";
        }
    }
    
    private static boolean testComparableVsComparator() {
        List<Person> people = Arrays.asList(
            new Person("Alice", 30),
            new Person("Bob", 25),
            new Person("Charlie", 35)
        );
        
        // Comparable 사용 (나이순)
        List<Person> byAge = new ArrayList<>(people);
        Collections.sort(byAge);
        
        // Comparator 사용 (이름순)
        List<Person> byName = new ArrayList<>(people);
        Collections.sort(byName, (a, b) -> a.name.compareTo(b.name));
        
        return byAge.get(0).age == 25 &&        // Bob이 가장 어림
               byName.get(0).name.equals("Alice"); // Alice가 사전순으로 첫번째
    }
    
    private static boolean testStableVsUnstableSort() {
        // 안정 정렬: 같은 값의 상대적 순서 유지
        List<Person> people = Arrays.asList(
            new Person("Alice", 25),
            new Person("Bob", 25),   // 같은 나이
            new Person("Charlie", 30)
        );
        
        // Collections.sort()는 안정 정렬
        Collections.sort(people, Comparator.comparingInt(p -> p.age));
        
        return people.get(0).name.equals("Alice") && // 원래 순서 유지
               people.get(1).name.equals("Bob");
    }
    
    private static boolean testArraysVsCollectionsSort() {
        // Arrays.sort() - 배열용
        Integer[] array = {3, 1, 4, 1, 5};
        Arrays.sort(array, Collections.reverseOrder());
        
        // Collections.sort() - 리스트용
        List<Integer> list = Arrays.asList(3, 1, 4, 1, 5);
        Collections.sort(list, Collections.reverseOrder());
        
        return array[0] == 5 && list.get(0) == 5;
    }
    
    private static boolean testLambdaMethodReference() {
        List<String> words = Arrays.asList("apple", "pie", "washington", "book");
        
        // 람다식
        List<String> byLength = new ArrayList<>(words);
        Collections.sort(byLength, (a, b) -> a.length() - b.length());
        
        // 메소드 참조
        List<String> byAlpha = new ArrayList<>(words);
        Collections.sort(byAlpha, String::compareTo);
        
        return byLength.get(0).equals("pie") &&      // 가장 짧은 단어
               byAlpha.get(0).equals("apple");       // 사전순 첫 번째
    }
    
    private static boolean testComparatorChaining() {
        List<Person> people = Arrays.asList(
            new Person("Alice", 30),
            new Person("Bob", 25),
            new Person("Alice", 25)  // 같은 이름, 다른 나이
        );
        
        // 이름순으로 정렬 후, 같으면 나이순
        Comparator<Person> comparator = Comparator.comparing((Person p) -> p.name)
                                                 .thenComparingInt(p -> p.age);
        Collections.sort(people, comparator);
        
        return people.get(0).name.equals("Alice") &&
               people.get(0).age == 25 &&           // Alice 25가 Alice 30보다 먼저
               people.get(1).age == 30;
    }
    
    private static boolean testBinarySearchPrinciple() {
        int[] arr = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19};
        
        // 직접 구현한 이진탐색
        int index1 = binarySearch(arr, 7);
        int index2 = binarySearch(arr, 8); // 없는 값
        
        // Arrays.binarySearch()
        int index3 = Arrays.binarySearch(arr, 7);
        
        return index1 == 3 && index2 == -1 && index3 == 3;
    }
    
    private static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
    
    private static boolean testLowerUpperBound() {
        int[] arr = {1, 2, 2, 2, 3, 4, 5};
        int target = 2;
        
        // Lower bound: target 이상의 첫 번째 위치
        int lowerBound = findLowerBound(arr, target);
        // Upper bound: target 초과의 첫 번째 위치
        int upperBound = findUpperBound(arr, target);
        
        return lowerBound == 1 && upperBound == 4; // 2는 인덱스 1~3에 있음
    }
    
    private static int findLowerBound(int[] arr, int target) {
        int left = 0, right = arr.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
    
    private static int findUpperBound(int[] arr, int target) {
        int left = 0, right = arr.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
    
    private static boolean testRotatedArraySearch() {
        int[] nums = {4, 5, 6, 7, 0, 1, 2}; // 회전된 정렬 배열
        int target = 0;
        
        int index = searchInRotatedArray(nums, target);
        
        return index == 4;
    }
    
    private static int searchInRotatedArray(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (nums[mid] == target) {
                return mid;
            }
            
            // 왼쪽 부분이 정렬되어 있는 경우
            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } 
            // 오른쪽 부분이 정렬되어 있는 경우
            else {
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        
        return -1;
    }
    
    private static boolean testParametricSearch() {
        // 문제: 배열에서 합이 target 이하가 되는 최대 부분배열 길이
        int[] nums = {1, 2, 3, 4, 5};
        int target = 9;
        
        int maxLength = findMaxSubarrayLength(nums, target);
        
        return maxLength == 3; // [2, 3, 4] 길이 3
    }
    
    private static int findMaxSubarrayLength(int[] nums, int target) {
        int left = 1, right = nums.length;
        int result = 0;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (canFormSubarray(nums, mid, target)) {
                result = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return result;
    }
    
    private static boolean canFormSubarray(int[] nums, int length, int target) {
        int sum = 0;
        for (int i = 0; i < length; i++) {
            sum += nums[i];
        }
        
        if (sum <= target) return true;
        
        for (int i = length; i < nums.length; i++) {
            sum = sum - nums[i - length] + nums[i];
            if (sum <= target) return true;
        }
        
        return false;
    }
    
    private static boolean testSortTimeComplexity() {
        // 다양한 정렬 알고리즘의 시간복잡도 이해
        // 버블정렬: O(n²), 병합정렬: O(n log n), 퀵정렬: 평균 O(n log n)
        
        int[] small = {3, 1, 4, 1, 5};
        int[] large = new int[1000];
        for (int i = 0; i < 1000; i++) {
            large[i] = 1000 - i;
        }
        
        // 작은 배열에서는 차이가 크지 않음
        long start = System.nanoTime();
        Arrays.sort(small.clone());
        long arraysSortTime = System.nanoTime() - start;
        
        start = System.nanoTime();
        bubbleSort(small.clone());
        long bubbleSortTime = System.nanoTime() - start;
        
        return arraysSortTime >= 0 && bubbleSortTime >= 0; // 둘 다 실행됨을 확인
    }
    
    private static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    
    private static boolean testPartialSortKthElement() {
        List<Integer> numbers = Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6);
        int k = 3;
        
        // K번째 작은 요소 찾기 (1-indexed)
        Integer kthSmallest = numbers.stream()
                                    .sorted()
                                    .skip(k - 1)
                                    .findFirst()
                                    .orElse(null);
        
        // 부분 정렬: 상위 K개만 정렬
        List<Integer> topK = numbers.stream()
                                   .sorted(Collections.reverseOrder())
                                   .limit(k)
                                   .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        
        return kthSmallest == 2 && topK.get(0) == 9; // 3번째 작은수는 2, 가장 큰수는 9
    }
    
    private static boolean testMergeSortedArrays() {
        int[] nums1 = {1, 3, 5};
        int[] nums2 = {2, 4, 6};
        
        int[] merged = mergeSortedArrays(nums1, nums2);
        
        return Arrays.equals(merged, new int[]{1, 2, 3, 4, 5, 6});
    }
    
    private static int[] mergeSortedArrays(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length + nums2.length];
        int i = 0, j = 0, k = 0;
        
        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] <= nums2[j]) {
                result[k++] = nums1[i++];
            } else {
                result[k++] = nums2[j++];
            }
        }
        
        while (i < nums1.length) result[k++] = nums1[i++];
        while (j < nums2.length) result[k++] = nums2[j++];
        
        return result;
    }
    
    private static boolean testTreeSortedCollections() {
        // TreeSet: 자동 정렬되는 Set
        TreeSet<Integer> treeSet = new TreeSet<>(Arrays.asList(5, 2, 8, 1, 9));
        
        // TreeMap: 키 기준으로 자동 정렬
        TreeMap<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("charlie", 3);
        treeMap.put("alice", 1);
        treeMap.put("bob", 2);
        
        return treeSet.first() == 1 &&                    // 최솟값
               treeSet.last() == 9 &&                     // 최댓값
               treeMap.firstKey().equals("alice");         // 사전순 첫번째
    }
    
    private static boolean testMultiCriteriaSort() {
        List<Person> students = Arrays.asList(
            new Person("Alice", 85),
            new Person("Bob", 92),
            new Person("Alice", 90)
        );
        
        // 1차: 점수 내림차순, 2차: 이름 오름차순
        students.sort(Comparator.<Person>comparingInt(p -> p.age).reversed()
                               .thenComparing(p -> p.name));
        
        return students.get(0).name.equals("Bob") &&      // 가장 높은 점수
               students.get(1).name.equals("Alice") &&     // 90점 Alice
               students.get(2).age == 85;                  // 85점 Alice
    }
    
    private static boolean testStreamSorting() {
        List<String> words = Arrays.asList("banana", "apple", "cherry", "date");
        
        // Stream으로 정렬하고 수집
        List<String> sorted = words.stream()
                                  .sorted()
                                  .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        
        // 길이순 정렬 후 상위 2개
        List<String> top2ByLength = words.stream()
                                        .sorted(Comparator.comparingInt(String::length))
                                        .limit(2)
                                        .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        
        return sorted.get(0).equals("apple") &&
               top2ByLength.size() == 2 &&
               top2ByLength.contains("date");    // 4글자로 가장 짧음
    }
}