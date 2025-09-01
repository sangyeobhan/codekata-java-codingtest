package day02;

import java.util.*;

/**
 * Day 2 - 자바 배열 문법 집중 연습
 * 배열 관련 자바 문법을 집중적으로 연습
 */
public class Day02Syntax {
    
    public static void main(String[] args) {
        System.out.println("=== Day 2 자바 배열 문법 연습 ===");
        
        // 1. 배열 선언 방법들
        assert testArrayDeclaration() : "문제 1 실패: 배열 선언 방법";
        System.out.println("✓ 문제 1: 배열 선언 방법");
        
        // 2. 배열 초기화 방식들
        assert testArrayInitialization() : "문제 2 실패: 배열 초기화";
        System.out.println("✓ 문제 2: 배열 초기화");
        
        // 3. 다차원 배열 선언
        assert testMultiDimensionalDeclaration() : "문제 3 실패: 다차원 배열 선언";
        System.out.println("✓ 문제 3: 다차원 배열 선언");
        
        // 4. 배열과 null 처리
        assert testArrayNullHandling() : "문제 4 실패: null 처리";
        System.out.println("✓ 문제 4: 배열과 null 처리");
        
        // 5. 배열 길이와 범위
        assert testArrayLength() : "문제 5 실패: 배열 길이";
        System.out.println("✓ 문제 5: 배열 길이와 범위");
        
        // 6. 가변 길이 배열 (Jagged Array)
        assert testJaggedArray() : "문제 6 실패: 가변 길이 배열";
        System.out.println("✓ 문제 6: 가변 길이 배열");
        
        // 7. 배열 타입 캐스팅
        assert testArrayTypeCasting() : "문제 7 실패: 배열 타입 캐스팅";
        System.out.println("✓ 문제 7: 배열 타입 캐스팅");
        
        // 8. enhanced for문 (for-each)
        assert testEnhancedForLoop() : "문제 8 실패: enhanced for문";
        System.out.println("✓ 문제 8: enhanced for문");
        
        // 9. 배열 매개변수 전달
        assert testArrayParameter() : "문제 9 실패: 배열 매개변수";
        System.out.println("✓ 문제 9: 배열 매개변수 전달");
        
        // 10. 가변 인수 (varargs)
        assert testVarargs() : "문제 10 실패: 가변 인수";
        System.out.println("✓ 문제 10: 가변 인수");
        
        // 11. 배열의 클론
        assert testArrayClone() : "문제 11 실패: 배열 클론";
        System.out.println("✓ 문제 11: 배열의 클론");
        
        // 12. 배열과 Object 관계
        assert testArrayObject() : "문제 12 실패: 배열과 Object";
        System.out.println("✓ 문제 12: 배열과 Object 관계");
        
        // 13. 배열 동등성 비교
        assert testArrayEquality() : "문제 13 실패: 배열 동등성";
        System.out.println("✓ 문제 13: 배열 동등성 비교");
        
        // 14. 배열의 toString
        assert testArrayToString() : "문제 14 실패: 배열 toString";
        System.out.println("✓ 문제 14: 배열의 toString");
        
        // 15. 익명 배열 (Anonymous Array)
        assert testAnonymousArray() : "문제 15 실패: 익명 배열";
        System.out.println("✓ 문제 15: 익명 배열");
        
        // 16. 배열 크기 0 처리
        assert testZeroLengthArray() : "문제 16 실패: 크기 0 배열";
        System.out.println("✓ 문제 16: 배열 크기 0 처리");
        
        // 17. final 배열의 특성
        assert testFinalArray() : "문제 17 실패: final 배열";
        System.out.println("✓ 문제 17: final 배열의 특성");
        
        // 18. 배열과 제네릭
        assert testArrayGenerics() : "문제 18 실패: 배열과 제네릭";
        System.out.println("✓ 문제 18: 배열과 제네릭");
        
        System.out.println("\n🎉 모든 배열 문법 테스트 통과! 🎉");
    }
    
    private static boolean testArrayDeclaration() {
        // 다양한 배열 선언 방식
        int[] arr1;          // 권장 방식
        int arr2[];          // C 스타일
        int[] arr3, arr4;    // 다중 선언
        
        arr1 = new int[5];
        arr2 = new int[5];
        arr3 = new int[5];
        arr4 = new int[5];
        
        return arr1.length == 5 && arr2.length == 5 && 
               arr3.length == 5 && arr4.length == 5;
    }
    
    private static boolean testArrayInitialization() {
        // 선언과 동시에 초기화
        int[] arr1 = {1, 2, 3, 4, 5};
        
        // new와 함께 초기화
        int[] arr2 = new int[]{1, 2, 3, 4, 5};
        
        // 크기만 지정
        int[] arr3 = new int[5]; // 기본값 0으로 초기화
        
        // 문자열 배열
        String[] strArr = {"Hello", "World"};
        
        return arr1.length == 5 && arr2[0] == 1 && 
               arr3[0] == 0 && strArr[0].equals("Hello");
    }
    
    private static boolean testMultiDimensionalDeclaration() {
        // 2차원 배열
        int[][] matrix1 = new int[3][4];
        int[][] matrix2 = {{1, 2}, {3, 4}, {5, 6}};
        
        // 3차원 배열
        int[][][] cube = new int[2][3][4];
        
        return matrix1.length == 3 && matrix1[0].length == 4 &&
               matrix2[1][1] == 4 && cube.length == 2;
    }
    
    private static boolean testArrayNullHandling() {
        int[] nullArray = null;
        int[] emptyArray = new int[0];
        
        boolean isNull = (nullArray == null);
        boolean isEmpty = (emptyArray.length == 0);
        
        // NullPointerException 방지
        int length = (nullArray != null) ? nullArray.length : -1;
        
        return isNull && isEmpty && length == -1;
    }
    
    private static boolean testArrayLength() {
        int[] arr = new int[10];
        
        // length는 필드 (메소드 아님)
        int size = arr.length;
        
        // 유효한 인덱스 범위: 0 ~ length-1
        boolean validIndex0 = (0 >= 0 && 0 < arr.length);
        boolean validIndex9 = (9 >= 0 && 9 < arr.length);
        boolean invalidIndex10 = (10 >= 0 && 10 < arr.length);
        
        return size == 10 && validIndex0 && validIndex9 && !invalidIndex10;
    }
    
    private static boolean testJaggedArray() {
        // 각 행의 길이가 다른 배열
        int[][] jaggedArray = new int[3][];
        jaggedArray[0] = new int[2];  // 길이 2
        jaggedArray[1] = new int[3];  // 길이 3
        jaggedArray[2] = new int[1];  // 길이 1
        
        return jaggedArray[0].length == 2 && 
               jaggedArray[1].length == 3 && 
               jaggedArray[2].length == 1;
    }
    
    private static boolean testArrayTypeCasting() {
        // 기본 타입 배열
        int[] intArr = {1, 2, 3};
        
        // String 배열을 Object 배열로 업캐스팅
        String[] originalStrArr = {"Hello", "World"};
        Object[] objArr = originalStrArr; // 업캐스팅은 안전
        String[] strArr = (String[]) objArr; // 다운캐스팅
        
        return intArr[0] == 1 && strArr[0].equals("Hello");
    }
    
    private static boolean testEnhancedForLoop() {
        int[] arr = {1, 2, 3, 4, 5};
        int sum1 = 0, sum2 = 0;
        
        // 전통적인 for문
        for (int i = 0; i < arr.length; i++) {
            sum1 += arr[i];
        }
        
        // enhanced for문 (for-each)
        for (int value : arr) {
            sum2 += value;
        }
        
        return sum1 == 15 && sum2 == 15;
    }
    
    private static boolean testArrayParameter() {
        int[] originalArray = {1, 2, 3, 4, 5};
        
        // 배열은 참조로 전달
        modifyArray(originalArray);
        
        return originalArray[0] == 10; // 원본이 변경됨
    }
    
    private static void modifyArray(int[] arr) {
        if (arr.length > 0) {
            arr[0] = 10;
        }
    }
    
    private static boolean testVarargs() {
        // 가변 인수를 사용한 메소드 호출
        int sum1 = sumVarargs(1, 2, 3, 4, 5);
        int sum2 = sumVarargs(10, 20);
        int sum3 = sumVarargs(); // 인수 없음
        
        return sum1 == 15 && sum2 == 30 && sum3 == 0;
    }
    
    private static int sumVarargs(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }
    
    private static boolean testArrayClone() {
        int[] original = {1, 2, 3, 4, 5};
        int[] cloned = original.clone();
        
        // 얕은 복사
        cloned[0] = 10;
        
        return original[0] == 1 && cloned[0] == 10; // 서로 독립적
    }
    
    private static boolean testArrayObject() {
        int[] intArray = {1, 2, 3};
        
        // 모든 배열은 Object를 상속
        Object obj = intArray;
        
        // instanceof 연산자
        boolean isObject = (intArray instanceof Object);
        boolean isArray = obj.getClass().isArray();
        
        return isObject && isArray;
    }
    
    private static boolean testArrayEquality() {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};
        int[] arr3 = arr1;
        
        // == 연산자는 참조 비교
        boolean refEqual1 = (arr1 == arr2);  // false
        boolean refEqual2 = (arr1 == arr3);  // true
        
        // Arrays.equals()로 내용 비교
        boolean contentEqual = java.util.Arrays.equals(arr1, arr2); // true
        
        return !refEqual1 && refEqual2 && contentEqual;
    }
    
    private static boolean testArrayToString() {
        int[] arr = {1, 2, 3};
        
        // 기본 toString()은 해시코드 반환
        String defaultStr = arr.toString();
        
        // Arrays.toString()으로 내용 출력
        String contentStr = java.util.Arrays.toString(arr);
        
        return !defaultStr.equals("[1, 2, 3]") && 
               contentStr.equals("[1, 2, 3]");
    }
    
    private static boolean testAnonymousArray() {
        // 익명 배열을 메소드에 직접 전달
        int sum = processArray(new int[]{1, 2, 3, 4, 5});
        
        return sum == 15;
    }
    
    private static int processArray(int[] arr) {
        int total = 0;
        for (int value : arr) {
            total += value;
        }
        return total;
    }
    
    private static boolean testZeroLengthArray() {
        // 크기 0인 배열
        int[] emptyArray = new int[0];
        String[] emptyStrings = {};
        
        return emptyArray.length == 0 && emptyStrings.length == 0;
    }
    
    private static boolean testFinalArray() {
        // final 배열 - 참조는 변경 불가, 내용은 변경 가능
        final int[] finalArray = {1, 2, 3};
        
        // finalArray = new int[5]; // 컴파일 에러
        finalArray[0] = 10; // 내용 변경은 가능
        
        return finalArray[0] == 10;
    }
    
    @SuppressWarnings("unchecked")
    private static boolean testArrayGenerics() {
        // 배열은 제네릭 타입 매개변수를 가질 수 없음
        // List<String>[] genericArrays = new List<String>[10]; // 불가능
        
        // 대신 와일드카드 사용
        java.util.List<?>[] arrays = new java.util.List<?>[10];
        
        java.util.List<String>[] stringLists = new java.util.List[10];
        
        return arrays.length == 10 && stringLists.length == 10;
    }
}