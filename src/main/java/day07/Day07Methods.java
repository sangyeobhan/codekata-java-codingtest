package day07;

import java.util.*;

/**
 * Day 7 - 그래프 메소드 활용 연습
 * 그래프 구현에 필요한 자바 메소드들을 assert로 검증하며 학습
 */
public class Day07Methods {
    
    public static void main(String[] args) {
        System.out.println("=== Day 7 그래프 메소드 활용 연습 ===");
        
        // 1. ArrayList.add() 다양한 사용법
        assert testArrayListAdd() : "문제 1 실패: ArrayList.add()";
        System.out.println("✓ 문제 1: ArrayList.add() 메소드");
        
        // 2. ArrayList.get() 과 size()
        assert testArrayListGetSize() : "문제 2 실패: ArrayList.get()/size()";
        System.out.println("✓ 문제 2: ArrayList.get()/size() 메소드");
        
        // 3. Queue.offer(), poll(), peek()
        assert testQueueMethods() : "문제 3 실패: Queue 메소드들";
        System.out.println("✓ 문제 3: Queue 핵심 메소드들");
        
        // 4. Stack.push(), pop(), peek()
        assert testStackMethods() : "문제 4 실패: Stack 메소드들";
        System.out.println("✓ 문제 4: Stack 핵심 메소드들");
        
        // 5. Collections.sort() 활용
        assert testCollectionsSort() : "문제 5 실패: Collections.sort()";
        System.out.println("✓ 문제 5: Collections.sort() 메소드");
        
        // 6. Arrays.fill() 활용
        assert testArraysFill() : "문제 6 실패: Arrays.fill()";
        System.out.println("✓ 문제 6: Arrays.fill() 메소드");
        
        // 7. List.contains() 와 indexOf()
        assert testListSearchMethods() : "문제 7 실패: List 검색 메소드";
        System.out.println("✓ 문제 7: List 검색 메소드");
        
        // 8. Queue.isEmpty() 와 size()
        assert testCollectionSizeMethods() : "문제 8 실패: Collection 크기 메소드";
        System.out.println("✓ 문제 8: Collection 크기 메소드");
        
        // 9. List.remove() 다양한 방법
        assert testListRemove() : "문제 9 실패: List.remove()";
        System.out.println("✓ 문제 9: List.remove() 메소드");
        
        // 10. Collections.reverse() 와 shuffle()
        assert testCollectionsUtility() : "문제 10 실패: Collections 유틸리티";
        System.out.println("✓ 문제 10: Collections 유틸리티 메소드");
        
        // 11. Arrays.asList() 활용
        assert testArraysAsList() : "문제 11 실패: Arrays.asList()";
        System.out.println("✓ 문제 11: Arrays.asList() 메소드");
        
        // 12. List 복사 메소드들
        assert testListCopyMethods() : "문제 12 실패: List 복사 메소드";
        System.out.println("✓ 문제 12: List 복사 메소드들");
        
        // 13. String.valueOf() 와 Integer.parseInt()
        assert testStringConversion() : "문제 13 실패: 문자열 변환";
        System.out.println("✓ 문제 13: 문자열 변환 메소드");
        
        // 14. Math 클래스 메소드들
        assert testMathMethods() : "문제 14 실패: Math 메소드";
        System.out.println("✓ 문제 14: Math 클래스 메소드");
        
        // 15. System.arraycopy() 사용법
        assert testSystemArrayCopy() : "문제 15 실패: System.arraycopy()";
        System.out.println("✓ 문제 15: System.arraycopy() 메소드");
        
        // 16. 재귀 메소드 구현 패턴
        assert testRecursionPattern() : "문제 16 실패: 재귀 패턴";
        System.out.println("✓ 문제 16: 재귀 메소드 패턴");
        
        // 17. 배열 초기화 메소드들
        assert testArrayInitialization() : "문제 17 실패: 배열 초기화";
        System.out.println("✓ 문제 17: 배열 초기화 메소드");
        
        // 18. Exception 처리 메소드
        assert testExceptionHandling() : "문제 18 실패: 예외 처리";
        System.out.println("✓ 문제 18: 예외 처리 메소드");
        
        System.out.println("\n🎉 모든 그래프 메소드 테스트 통과! 🎉");
    }
    
    private static boolean testArrayListAdd() {
        List<Integer> list = new ArrayList<>();
        
        // 기본 add
        list.add(1);
        list.add(2);
        
        // 특정 인덱스에 삽입
        list.add(1, 10);
        
        // addAll로 다른 컬렉션 추가
        List<Integer> more = Arrays.asList(3, 4, 5);
        list.addAll(more);
        
        return list.size() == 6 &&
               list.get(0) == 1 &&
               list.get(1) == 10 &&
               list.get(2) == 2;
    }
    
    private static boolean testArrayListGetSize() {
        List<List<Integer>> graph = new ArrayList<>();
        
        // 빈 리스트들 추가
        for (int i = 0; i < 3; i++) {
            graph.add(new ArrayList<>());
        }
        
        // 간선 추가
        graph.get(0).add(1);
        graph.get(0).add(2);
        graph.get(1).add(2);
        
        return graph.size() == 3 &&
               graph.get(0).size() == 2 &&
               graph.get(1).size() == 1 &&
               graph.get(2).size() == 0;
    }
    
    private static boolean testQueueMethods() {
        Queue<Integer> queue = new LinkedList<>();
        
        // offer로 요소 추가
        boolean added1 = queue.offer(1);
        boolean added2 = queue.offer(2);
        boolean added3 = queue.offer(3);
        
        // peek로 앞쪽 요소 확인 (제거하지 않음)
        Integer peeked = queue.peek();
        int sizeBefore = queue.size();
        
        // poll로 앞쪽 요소 제거하고 반환
        Integer polled = queue.poll();
        int sizeAfter = queue.size();
        
        // 빈 큐에서 poll하면 null 반환
        queue.clear();
        Integer nullValue = queue.poll();
        
        return added1 && added2 && added3 &&
               peeked == 1 &&
               sizeBefore == 3 &&
               polled == 1 &&
               sizeAfter == 2 &&
               nullValue == null;
    }
    
    private static boolean testStackMethods() {
        Stack<Integer> stack = new Stack<>();
        
        // push로 요소 추가 (반환값은 추가한 요소)
        Integer pushed1 = stack.push(1);
        Integer pushed2 = stack.push(2);
        Integer pushed3 = stack.push(3);
        
        // peek로 최상위 요소 확인 (제거하지 않음)
        Integer peeked = stack.peek();
        int sizeBefore = stack.size();
        
        // pop으로 최상위 요소 제거하고 반환
        Integer popped = stack.pop();
        int sizeAfter = stack.size();
        
        return pushed1 == 1 &&
               pushed3 == 3 &&
               peeked == 3 &&
               sizeBefore == 3 &&
               popped == 3 &&
               sizeAfter == 2;
    }
    
    private static boolean testCollectionsSort() {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(1);
        numbers.add(3);
        numbers.add(2);
        numbers.add(4);
        
        // 오름차순 정렬
        Collections.sort(numbers);
        boolean ascending = numbers.get(0) == 1 && numbers.get(4) == 5;
        
        // 내림차순 정렬
        Collections.sort(numbers, Collections.reverseOrder());
        boolean descending = numbers.get(0) == 5 && numbers.get(4) == 1;
        
        // Comparator를 사용한 정렬
        Collections.sort(numbers, (a, b) -> a.compareTo(b));
        boolean customSort = numbers.get(0) == 1;
        
        return ascending && descending && customSort;
    }
    
    private static boolean testArraysFill() {
        int[] visited = new int[5];
        boolean[] flags = new boolean[3];
        
        // 전체 배열을 특정 값으로 채우기
        Arrays.fill(visited, -1);
        Arrays.fill(flags, true);
        
        // 부분 배열 채우기 (인덱스 1~3)
        Arrays.fill(visited, 1, 4, 99);
        
        return visited[0] == -1 &&
               visited[1] == 99 &&
               visited[3] == 99 &&
               visited[4] == -1 &&
               flags[0] == true;
    }
    
    private static boolean testListSearchMethods() {
        List<Integer> neighbors = new ArrayList<>();
        neighbors.add(1);
        neighbors.add(3);
        neighbors.add(5);
        neighbors.add(3); // 중복
        
        // contains로 존재 여부 확인
        boolean contains3 = neighbors.contains(3);
        boolean contains4 = neighbors.contains(4);
        
        // indexOf로 첫 번째 위치 찾기
        int firstIndex3 = neighbors.indexOf(3);
        int index4 = neighbors.indexOf(4);
        
        // lastIndexOf로 마지막 위치 찾기
        int lastIndex3 = neighbors.lastIndexOf(3);
        
        return contains3 && !contains4 &&
               firstIndex3 == 1 &&
               index4 == -1 &&
               lastIndex3 == 3;
    }
    
    private static boolean testCollectionSizeMethods() {
        Queue<Integer> queue = new LinkedList<>();
        Stack<Integer> stack = new Stack<>();
        List<Integer> list = new ArrayList<>();
        
        // 빈 상태 확인
        boolean allEmpty = queue.isEmpty() && stack.isEmpty() && list.isEmpty();
        boolean allZeroSize = queue.size() == 0 && stack.size() == 0 && list.size() == 0;
        
        // 요소 추가 후
        queue.offer(1);
        stack.push(1);
        list.add(1);
        
        boolean allNonEmpty = !queue.isEmpty() && !stack.isEmpty() && !list.isEmpty();
        boolean allSizeOne = queue.size() == 1 && stack.size() == 1 && list.size() == 1;
        
        return allEmpty && allZeroSize && allNonEmpty && allSizeOne;
    }
    
    private static boolean testListRemove() {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20);
        
        // 인덱스로 제거
        Integer removedByIndex = list.remove(0); // 첫 번째 요소 (10) 제거
        
        // 객체로 제거 (첫 번째로 발견된 것만)
        boolean removedByValue = list.remove(Integer.valueOf(20)); // 20 제거
        
        // removeAll로 조건에 맞는 모든 요소 제거
        List<Integer> toRemove = Arrays.asList(30);
        boolean removedAll = list.removeAll(toRemove);
        
        return removedByIndex == 10 &&
               removedByValue &&
               removedAll &&
               list.size() == 1 &&
               list.get(0) == 20;
    }
    
    private static boolean testCollectionsUtility() {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        
        // reverse로 순서 뒤집기
        Collections.reverse(numbers);
        boolean reversed = numbers.get(0) == 5 && numbers.get(4) == 1;
        
        // 다시 원상복구
        Collections.reverse(numbers);
        
        // min, max 찾기
        Integer min = Collections.min(numbers);
        Integer max = Collections.max(numbers);
        
        // frequency로 빈도 계산
        numbers.add(2);
        numbers.add(2);
        int frequency = Collections.frequency(numbers, 2);
        
        return reversed &&
               min == 1 &&
               max == 5 &&
               frequency == 3;
    }
    
    private static boolean testArraysAsList() {
        // 고정 크기 리스트 생성
        List<Integer> fixedList = Arrays.asList(1, 2, 3, 4, 5);
        
        // 가변 크기 리스트로 변환
        List<Integer> mutableList = new ArrayList<>(Arrays.asList(1, 2, 3));
        mutableList.add(4);
        
        // 배열에서 리스트 생성
        Integer[] array = {10, 20, 30};
        List<Integer> fromArray = Arrays.asList(array);
        
        // 변경이 원본 배열에도 반영됨
        fromArray.set(0, 100);
        
        return fixedList.size() == 5 &&
               mutableList.size() == 4 &&
               fromArray.get(0) == 100 &&
               array[0] == 100;
    }
    
    private static boolean testListCopyMethods() {
        List<Integer> original = new ArrayList<>();
        original.add(1);
        original.add(2);
        original.add(3);
        
        // 생성자를 이용한 복사
        List<Integer> copy1 = new ArrayList<>(original);
        
        // clone() 메소드 (ArrayList 전용)
        @SuppressWarnings("unchecked")
        List<Integer> copy2 = (List<Integer>) ((ArrayList<Integer>) original).clone();
        
        // Collections.copy() 사용
        List<Integer> copy3 = new ArrayList<>(Collections.nCopies(original.size(), 0));
        Collections.copy(copy3, original);
        
        // 원본 변경
        original.add(4);
        
        return copy1.size() == 3 && // 독립적
               copy2.size() == 3 && // 독립적
               copy3.size() == 3 && // 독립적
               original.size() == 4;
    }
    
    private static boolean testStringConversion() {
        // 숫자를 문자열로
        String str1 = String.valueOf(123);
        String str2 = Integer.toString(456);
        
        // 문자열을 숫자로
        int num1 = Integer.parseInt("789");
        Integer num2 = Integer.valueOf("101");
        
        // char를 int로 (ASCII 값)
        char ch = '5';
        int digit = Character.getNumericValue(ch);
        int ascii = (int) ch;
        
        return str1.equals("123") &&
               str2.equals("456") &&
               num1 == 789 &&
               num2 == 101 &&
               digit == 5 &&
               ascii == 53;
    }
    
    private static boolean testMathMethods() {
        // 최대값, 최소값
        int max = Math.max(10, 20);
        int min = Math.min(10, 20);
        
        // 절댓값
        int abs = Math.abs(-15);
        
        // 제곱, 제곱근
        double square = Math.pow(4, 2);
        double sqrt = Math.sqrt(16);
        
        // 올림, 내림, 반올림
        double ceil = Math.ceil(4.1);
        double floor = Math.floor(4.9);
        long round = Math.round(4.6);
        
        return max == 20 &&
               min == 10 &&
               abs == 15 &&
               square == 16.0 &&
               sqrt == 4.0 &&
               ceil == 5.0 &&
               floor == 4.0 &&
               round == 5;
    }
    
    private static boolean testSystemArrayCopy() {
        int[] source = {1, 2, 3, 4, 5};
        int[] dest = new int[5];
        
        // 전체 배열 복사
        System.arraycopy(source, 0, dest, 0, source.length);
        
        // 부분 배열 복사 (인덱스 1~3을 새 배열에)
        int[] partial = new int[3];
        System.arraycopy(source, 1, partial, 0, 3);
        
        return dest[0] == 1 &&
               dest[4] == 5 &&
               partial[0] == 2 &&
               partial[2] == 4;
    }
    
    private static boolean testRecursionPattern() {
        // 팩토리얼 계산 재귀
        int factorial5 = factorial(5);
        
        // 피보나치 수열 재귀
        int fib7 = fibonacci(7);
        
        // 이진 트리 높이 계산 (가상의 트리)
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        
        int height = getTreeHeight(root);
        
        return factorial5 == 120 &&
               fib7 == 13 &&
               height == 3;
    }
    
    private static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
    
    private static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    
    private static int getTreeHeight(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(getTreeHeight(node.left), getTreeHeight(node.right));
    }
    
    // 간단한 TreeNode 클래스
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }
    
    private static boolean testArrayInitialization() {
        // 다양한 배열 초기화 방법
        int[] arr1 = new int[5]; // 기본값 0으로 초기화
        int[] arr2 = {1, 2, 3, 4, 5};
        int[] arr3 = new int[]{10, 20, 30};
        
        // 2차원 배열 초기화
        int[][] matrix1 = new int[3][3]; // 모든 값 0
        int[][] matrix2 = {{1, 2}, {3, 4}, {5, 6}};
        
        // boolean 배열은 기본값이 false
        boolean[] flags = new boolean[3];
        
        return arr1[0] == 0 &&
               arr2[0] == 1 &&
               arr3[0] == 10 &&
               matrix1[0][0] == 0 &&
               matrix2[1][1] == 4 &&
               flags[0] == false;
    }
    
    private static boolean testExceptionHandling() {
        List<Integer> list = Arrays.asList(1, 2, 3);
        
        try {
            // 정상적인 접근
            int value = list.get(1);
            
            // 범위를 벗어난 접근 시 예외 발생
            int invalidValue = list.get(10);
            return false; // 이 줄에 도달하면 안됨
            
        } catch (IndexOutOfBoundsException e) {
            // 예외가 제대로 잡혔음
            return true;
        }
    }
}