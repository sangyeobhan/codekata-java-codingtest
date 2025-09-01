package day07;

import java.util.*;

/**
 * Day 7 - 그래프 자바 문법 연습
 * 그래프 구현에 필요한 자바 문법들을 assert로 검증하며 학습
 */
public class Day07Syntax {
    
    public static void main(String[] args) {
        System.out.println("=== Day 7 그래프 자바 문법 연습 ===");
        
        // 1. List<List<Integer>> 인접 리스트 선언
        assert testAdjacencyListDeclaration() : "문제 1 실패: 인접 리스트 선언";
        System.out.println("✓ 문제 1: 인접 리스트 선언");
        
        // 2. ArrayList 초기화와 크기 설정
        assert testArrayListInitialization() : "문제 2 실패: ArrayList 초기화";
        System.out.println("✓ 문제 2: ArrayList 초기화");
        
        // 3. 2차원 배열 선언과 초기화
        assert testTwoDimensionalArray() : "문제 3 실패: 2차원 배열";
        System.out.println("✓ 문제 3: 2차원 배열 선언");
        
        // 4. boolean 배열과 초기값
        assert testBooleanArray() : "문제 4 실패: boolean 배열";
        System.out.println("✓ 문제 4: boolean 배열");
        
        // 5. Arrays.fill() 메소드 사용법
        assert testArraysFill() : "문제 5 실패: Arrays.fill()";
        System.out.println("✓ 문제 5: Arrays.fill() 사용법");
        
        // 6. Queue 인터페이스와 LinkedList 구현
        assert testQueueInterface() : "문제 6 실패: Queue 인터페이스";
        System.out.println("✓ 문제 6: Queue 인터페이스");
        
        // 7. Stack 클래스 사용법
        assert testStackClass() : "문제 7 실패: Stack 클래스";
        System.out.println("✓ 문제 7: Stack 클래스");
        
        // 8. enhanced for 문법 (for-each)
        assert testEnhancedFor() : "문제 8 실패: enhanced for 문법";
        System.out.println("✓ 문제 8: enhanced for 문법");
        
        // 9. List.add()와 get() 메소드
        assert testListAddGet() : "문제 9 실패: List add/get";
        System.out.println("✓ 문제 9: List add/get 메소드");
        
        // 10. Collection의 size()와 isEmpty()
        assert testCollectionSizeEmpty() : "문제 10 실패: size/isEmpty";
        System.out.println("✓ 문제 10: Collection size/isEmpty");
        
        // 11. 제네릭 타입 선언 <Integer>
        assert testGenericTypes() : "문제 11 실패: 제네릭 타입";
        System.out.println("✓ 문제 11: 제네릭 타입");
        
        // 12. Queue의 offer(), poll(), peek()
        assert testQueueMethods() : "문제 12 실패: Queue 메소드들";
        System.out.println("✓ 문제 12: Queue 메소드들");
        
        // 13. Stack의 push(), pop(), peek()
        assert testStackMethods() : "문제 13 실패: Stack 메소드들";
        System.out.println("✓ 문제 13: Stack 메소드들");
        
        // 14. List.contains() 메소드
        assert testListContains() : "문제 14 실패: List contains";
        System.out.println("✓ 문제 14: List contains 메소드");
        
        // 15. 다차원 배열 길이 확인
        assert testMultiDimensionalLength() : "문제 15 실패: 다차원 배열 길이";
        System.out.println("✓ 문제 15: 다차원 배열 길이");
        
        // 16. Collections.sort() 사용법
        assert testCollectionsSort() : "문제 16 실패: Collections.sort";
        System.out.println("✓ 문제 16: Collections.sort");
        
        // 17. int[]와 Integer[] 차이
        assert testPrimitiveVsWrapper() : "문제 17 실패: primitive vs wrapper";
        System.out.println("✓ 문제 17: primitive vs wrapper");
        
        // 18. List 복사와 참조
        assert testListCopyReference() : "문제 18 실패: List 복사와 참조";
        System.out.println("✓ 문제 18: List 복사와 참조");
        
        System.out.println("\n🎉 모든 그래프 문법 테스트 통과! 🎉");
    }
    
    private static boolean testAdjacencyListDeclaration() {
        // 인접 리스트 선언 방법들
        List<List<Integer>> graph1 = new ArrayList<>();
        ArrayList<ArrayList<Integer>> graph2 = new ArrayList<>();
        List<List<Integer>> graph3 = new ArrayList<List<Integer>>();
        
        return graph1 != null && 
               graph2 != null && 
               graph3 != null &&
               graph1.size() == 0;
    }
    
    private static boolean testArrayListInitialization() {
        // 3개 노드를 위한 인접 리스트 초기화
        List<List<Integer>> graph = new ArrayList<>();
        
        for (int i = 0; i < 3; i++) {
            graph.add(new ArrayList<Integer>());
        }
        
        // 또는 다이아몬드 연산자 사용
        for (int i = 0; i < 2; i++) {
            graph.add(new ArrayList<>());
        }
        
        return graph.size() == 5 && 
               graph.get(0) != null &&
               graph.get(0).size() == 0;
    }
    
    private static boolean testTwoDimensionalArray() {
        // 2차원 배열 선언 방법들
        int[][] matrix1 = new int[3][3];
        int[][] matrix2 = {{1, 2}, {3, 4}};
        int matrix3[][] = new int[2][2];
        
        // 초기값 확인
        matrix1[0][0] = 5;
        
        return matrix1.length == 3 &&
               matrix1[0].length == 3 &&
               matrix2[0][0] == 1 &&
               matrix1[0][0] == 5;
    }
    
    private static boolean testBooleanArray() {
        // boolean 배열의 기본값은 false
        boolean[] visited = new boolean[5];
        
        visited[0] = true;
        visited[2] = true;
        
        return !visited[1] && // 기본값 false
               visited[0] &&  // 설정한 값 true
               visited.length == 5;
    }
    
    private static boolean testArraysFill() {
        int[] colors = new int[5];
        
        // 배열을 -1로 초기화
        Arrays.fill(colors, -1);
        
        // 부분 배열 채우기 (인덱스 1~3을 0으로)
        Arrays.fill(colors, 1, 4, 0);
        
        return colors[0] == -1 &&
               colors[1] == 0 &&
               colors[2] == 0 &&
               colors[4] == -1;
    }
    
    private static boolean testQueueInterface() {
        // Queue는 인터페이스, LinkedList로 구현
        Queue<Integer> queue = new LinkedList<>();
        Queue<Integer> queue2 = new ArrayDeque<>();
        
        return queue != null && 
               queue2 != null &&
               queue.isEmpty() &&
               queue2.isEmpty();
    }
    
    private static boolean testStackClass() {
        // Stack은 클래스 (Vector를 상속)
        Stack<Integer> stack = new Stack<>();
        
        return stack != null && 
               stack.isEmpty() &&
               stack.size() == 0;
    }
    
    private static boolean testEnhancedFor() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        int sum = 0;
        
        // enhanced for 문법
        for (int num : numbers) {
            sum += num;
        }
        
        // 인접 리스트에서 사용 예
        List<List<Integer>> graph = new ArrayList<>();
        graph.add(Arrays.asList(1, 2, 3));
        
        int count = 0;
        for (int neighbor : graph.get(0)) {
            count++;
        }
        
        return sum == 15 && count == 3;
    }
    
    private static boolean testListAddGet() {
        List<Integer> list = new ArrayList<>();
        
        // 요소 추가
        list.add(10);
        list.add(20);
        list.add(1, 15); // 인덱스 1에 15 삽입
        
        // 요소 접근
        int first = list.get(0);
        int second = list.get(1);
        int third = list.get(2);
        
        return first == 10 &&
               second == 15 &&
               third == 20 &&
               list.size() == 3;
    }
    
    private static boolean testCollectionSizeEmpty() {
        List<Integer> list = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();
        Stack<Integer> stack = new Stack<>();
        
        boolean allEmpty = list.isEmpty() && queue.isEmpty() && stack.isEmpty();
        
        list.add(1);
        queue.offer(1);
        stack.push(1);
        
        boolean allSizeOne = list.size() == 1 && queue.size() == 1 && stack.size() == 1;
        
        return allEmpty && allSizeOne;
    }
    
    private static boolean testGenericTypes() {
        // 제네릭 타입 선언
        List<Integer> intList = new ArrayList<Integer>();
        List<String> stringList = new ArrayList<>(); // 다이아몬드 연산자
        Queue<Boolean> boolQueue = new LinkedList<Boolean>();
        Stack<Character> charStack = new Stack<>();
        
        intList.add(42);
        stringList.add("graph");
        boolQueue.offer(true);
        charStack.push('A');
        
        return intList.get(0) == 42 &&
               stringList.get(0).equals("graph") &&
               boolQueue.peek() == true &&
               charStack.peek() == 'A';
    }
    
    private static boolean testQueueMethods() {
        Queue<Integer> queue = new LinkedList<>();
        
        // offer() - 요소 추가
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        
        // peek() - 첫 번째 요소 확인 (제거하지 않음)
        int first = queue.peek();
        int size1 = queue.size();
        
        // poll() - 첫 번째 요소 제거하고 반환
        int removed = queue.poll();
        int size2 = queue.size();
        
        return first == 1 &&
               removed == 1 &&
               size1 == 3 &&
               size2 == 2;
    }
    
    private static boolean testStackMethods() {
        Stack<Integer> stack = new Stack<>();
        
        // push() - 요소 추가
        stack.push(1);
        stack.push(2);
        stack.push(3);
        
        // peek() - 최상위 요소 확인 (제거하지 않음)
        int top = stack.peek();
        int size1 = stack.size();
        
        // pop() - 최상위 요소 제거하고 반환
        int removed = stack.pop();
        int size2 = stack.size();
        
        return top == 3 &&
               removed == 3 &&
               size1 == 3 &&
               size2 == 2;
    }
    
    private static boolean testListContains() {
        List<Integer> neighbors = Arrays.asList(1, 3, 5, 7);
        
        boolean contains3 = neighbors.contains(3);
        boolean contains4 = neighbors.contains(4);
        
        // indexOf로 위치 찾기
        int indexOfFive = neighbors.indexOf(5);
        int indexOfSix = neighbors.indexOf(6);
        
        return contains3 &&
               !contains4 &&
               indexOfFive == 2 &&
               indexOfSix == -1;
    }
    
    private static boolean testMultiDimensionalLength() {
        int[][] matrix = new int[3][4];
        boolean[][] visited = new boolean[5][6];
        
        // 행의 개수
        int rows1 = matrix.length;
        int rows2 = visited.length;
        
        // 열의 개수
        int cols1 = matrix[0].length;
        int cols2 = visited[0].length;
        
        return rows1 == 3 &&
               rows2 == 5 &&
               cols1 == 4 &&
               cols2 == 6;
    }
    
    private static boolean testCollectionsSort() {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(1);
        numbers.add(3);
        numbers.add(2);
        
        // 오름차순 정렬
        Collections.sort(numbers);
        
        // 내림차순 정렬
        List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4);
        Collections.sort(numbers2, Collections.reverseOrder());
        
        return numbers.get(0) == 1 &&
               numbers.get(3) == 5 &&
               numbers2.get(0) == 4 &&
               numbers2.get(3) == 1;
    }
    
    private static boolean testPrimitiveVsWrapper() {
        // primitive 배열
        int[] primitiveArray = {1, 2, 3};
        
        // wrapper 배열 
        Integer[] wrapperArray = {1, 2, 3};
        
        // List는 wrapper 타입만 사용 가능
        List<Integer> list = new ArrayList<>();
        list.add(1); // 자동 박싱
        
        int value = list.get(0); // 자동 언박싱
        
        return primitiveArray[0] == 1 &&
               wrapperArray[0] == 1 &&
               value == 1 &&
               list.size() == 1;
    }
    
    private static boolean testListCopyReference() {
        List<Integer> original = new ArrayList<>();
        original.add(1);
        original.add(2);
        
        // 참조 복사 (같은 객체를 가리킴)
        List<Integer> reference = original;
        
        // 실제 복사 (새로운 객체 생성)
        List<Integer> copy = new ArrayList<>(original);
        
        // original 변경
        original.add(3);
        
        return reference.size() == 3 && // 참조이므로 변경됨
               copy.size() == 2 &&      // 독립적인 복사본
               original.size() == 3;
    }
}