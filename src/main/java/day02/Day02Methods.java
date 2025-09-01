package day02;

import java.util.*;

/**
 * Day 2 - Arrays 클래스 메소드 활용 연습
 * java.util.Arrays 클래스의 모든 주요 메소드들을 실습
 */
public class Day02Methods {
    
    public static void main(String[] args) {
        System.out.println("=== Day 2 Arrays 클래스 메소드 연습 ===");
        
        // 1. Arrays.sort() 기본 정렬
        assert testArraysSort() : "문제 1 실패: Arrays.sort()";
        System.out.println("✓ 문제 1: Arrays.sort() 기본 정렬");
        
        // 2. Arrays.sort() 범위 정렬
        assert testArraysSortRange() : "문제 2 실패: Arrays.sort() 범위";
        System.out.println("✓ 문제 2: Arrays.sort() 범위 정렬");
        
        // 3. Arrays.sort() Comparator 활용
        assert testArraysSortComparator() : "문제 3 실패: Comparator 정렬";
        System.out.println("✓ 문제 3: Arrays.sort() Comparator 활용");
        
        // 4. Arrays.binarySearch() 기본 검색
        assert testBinarySearch() : "문제 4 실패: Arrays.binarySearch()";
        System.out.println("✓ 문제 4: Arrays.binarySearch() 기본 검색");
        
        // 5. Arrays.binarySearch() 범위 검색
        assert testBinarySearchRange() : "문제 5 실패: binarySearch 범위";
        System.out.println("✓ 문제 5: Arrays.binarySearch() 범위 검색");
        
        // 6. Arrays.equals() 배열 비교
        assert testArraysEquals() : "문제 6 실패: Arrays.equals()";
        System.out.println("✓ 문제 6: Arrays.equals() 배열 비교");
        
        // 7. Arrays.deepEquals() 다차원 배열 비교
        assert testArraysDeepEquals() : "문제 7 실패: Arrays.deepEquals()";
        System.out.println("✓ 문제 7: Arrays.deepEquals() 다차원 배열 비교");
        
        // 8. Arrays.fill() 배열 채우기
        assert testArraysFill() : "문제 8 실패: Arrays.fill()";
        System.out.println("✓ 문제 8: Arrays.fill() 배열 채우기");
        
        // 9. Arrays.fill() 범위 채우기
        assert testArraysFillRange() : "문제 9 실패: Arrays.fill() 범위";
        System.out.println("✓ 문제 9: Arrays.fill() 범위 채우기");
        
        // 10. Arrays.copyOf() 배열 복사
        assert testArraysCopyOf() : "문제 10 실패: Arrays.copyOf()";
        System.out.println("✓ 문제 10: Arrays.copyOf() 배열 복사");
        
        // 11. Arrays.copyOfRange() 범위 복사
        assert testArraysCopyOfRange() : "문제 11 실패: Arrays.copyOfRange()";
        System.out.println("✓ 문제 11: Arrays.copyOfRange() 범위 복사");
        
        // 12. Arrays.toString() 문자열 변환
        assert testArraysToString() : "문제 12 실패: Arrays.toString()";
        System.out.println("✓ 문제 12: Arrays.toString() 문자열 변환");
        
        // 13. Arrays.deepToString() 다차원 문자열 변환
        assert testArraysDeepToString() : "문제 13 실패: Arrays.deepToString()";
        System.out.println("✓ 문제 13: Arrays.deepToString() 다차원 문자열 변환");
        
        // 14. Arrays.hashCode() 해시코드
        assert testArraysHashCode() : "문제 14 실패: Arrays.hashCode()";
        System.out.println("✓ 문제 14: Arrays.hashCode() 해시코드");
        
        // 15. Arrays.asList() 리스트 변환
        assert testArraysAsList() : "문제 15 실패: Arrays.asList()";
        System.out.println("✓ 문제 15: Arrays.asList() 리스트 변환");
        
        // 16. System.arraycopy() 시스템 복사
        assert testSystemArraycopy() : "문제 16 실패: System.arraycopy()";
        System.out.println("✓ 문제 16: System.arraycopy() 시스템 복사");
        
        // 17. Arrays.stream() 스트림 변환
        assert testArraysStream() : "문제 17 실패: Arrays.stream()";
        System.out.println("✓ 문제 17: Arrays.stream() 스트림 변환");
        
        // 18. Arrays.parallelSort() 병렬 정렬
        assert testArraysParallelSort() : "문제 18 실패: Arrays.parallelSort()";
        System.out.println("✓ 문제 18: Arrays.parallelSort() 병렬 정렬");
        
        System.out.println("\n🎉 모든 Arrays 메소드 테스트 통과! 🎉");
    }
    
    private static boolean testArraysSort() {
        int[] arr = {5, 2, 8, 1, 9, 3};
        Arrays.sort(arr);
        
        return arr[0] == 1 && arr[1] == 2 && arr[5] == 9;
    }
    
    private static boolean testArraysSortRange() {
        int[] arr = {5, 2, 8, 1, 9, 3};
        Arrays.sort(arr, 1, 4); // 인덱스 1~3 정렬
        
        return arr[0] == 5 && arr[1] == 1 && arr[2] == 2 && arr[3] == 8;
    }
    
    private static boolean testArraysSortComparator() {
        String[] arr = {"apple", "banana", "cherry"};
        Arrays.sort(arr, Comparator.reverseOrder());
        
        return arr[0].equals("cherry") && arr[2].equals("apple");
    }
    
    private static boolean testBinarySearch() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int index = Arrays.binarySearch(arr, 5);
        
        return index == 4; // 0-based index
    }
    
    private static boolean testBinarySearchRange() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int index = Arrays.binarySearch(arr, 2, 8, 5); // 인덱스 2~7에서 검색
        
        return index == 4;
    }
    
    private static boolean testArraysEquals() {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {1, 2, 3, 4, 5};
        int[] arr3 = {1, 2, 3, 4, 6};
        
        return Arrays.equals(arr1, arr2) && !Arrays.equals(arr1, arr3);
    }
    
    private static boolean testArraysDeepEquals() {
        int[][] arr1 = {{1, 2}, {3, 4}};
        int[][] arr2 = {{1, 2}, {3, 4}};
        int[][] arr3 = {{1, 2}, {3, 5}};
        
        return Arrays.deepEquals(arr1, arr2) && !Arrays.deepEquals(arr1, arr3);
    }
    
    private static boolean testArraysFill() {
        int[] arr = new int[5];
        Arrays.fill(arr, 7);
        
        return arr[0] == 7 && arr[2] == 7 && arr[4] == 7;
    }
    
    private static boolean testArraysFillRange() {
        int[] arr = {1, 2, 3, 4, 5};
        Arrays.fill(arr, 1, 4, 9); // 인덱스 1~3을 9로 채움
        
        return arr[0] == 1 && arr[1] == 9 && arr[3] == 9 && arr[4] == 5;
    }
    
    private static boolean testArraysCopyOf() {
        int[] original = {1, 2, 3, 4, 5};
        int[] copy = Arrays.copyOf(original, 3); // 앞의 3개만 복사
        int[] extended = Arrays.copyOf(original, 8); // 확장하여 복사
        
        return copy.length == 3 && copy[2] == 3 && 
               extended.length == 8 && extended[7] == 0;
    }
    
    private static boolean testArraysCopyOfRange() {
        int[] original = {1, 2, 3, 4, 5, 6, 7, 8};
        int[] copy = Arrays.copyOfRange(original, 2, 6); // 인덱스 2~5 복사
        
        return copy.length == 4 && copy[0] == 3 && copy[3] == 6;
    }
    
    private static boolean testArraysToString() {
        int[] arr = {1, 2, 3, 4, 5};
        String str = Arrays.toString(arr);
        
        return str.equals("[1, 2, 3, 4, 5]");
    }
    
    private static boolean testArraysDeepToString() {
        int[][] arr = {{1, 2}, {3, 4}, {5, 6}};
        String str = Arrays.deepToString(arr);
        
        return str.equals("[[1, 2], [3, 4], [5, 6]]");
    }
    
    private static boolean testArraysHashCode() {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};
        int[] arr3 = {1, 2, 4};
        
        int hash1 = Arrays.hashCode(arr1);
        int hash2 = Arrays.hashCode(arr2);
        int hash3 = Arrays.hashCode(arr3);
        
        return hash1 == hash2 && hash1 != hash3;
    }
    
    private static boolean testArraysAsList() {
        String[] array = {"a", "b", "c"};
        List<String> list = Arrays.asList(array);
        
        // 고정 크기 리스트 (원본 배열과 연결)
        array[0] = "x";
        
        return list.size() == 3 && list.get(0).equals("x");
    }
    
    private static boolean testSystemArraycopy() {
        int[] src = {1, 2, 3, 4, 5};
        int[] dest = new int[3];
        
        System.arraycopy(src, 1, dest, 0, 3); // src[1:4] -> dest[0:3]
        
        return dest[0] == 2 && dest[1] == 3 && dest[2] == 4;
    }
    
    private static boolean testArraysStream() {
        int[] arr = {1, 2, 3, 4, 5};
        
        // 전체 배열을 스트림으로
        int sum1 = Arrays.stream(arr).sum();
        
        // 범위 지정 스트림
        int sum2 = Arrays.stream(arr, 1, 4).sum(); // 인덱스 1~3
        
        return sum1 == 15 && sum2 == 9; // 2+3+4
    }
    
    private static boolean testArraysParallelSort() {
        int[] arr = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        Arrays.parallelSort(arr);
        
        boolean isSorted = true;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i-1]) {
                isSorted = false;
                break;
            }
        }
        
        return isSorted && arr[0] == 1 && arr[8] == 9;
    }
}