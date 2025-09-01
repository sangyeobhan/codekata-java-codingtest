package day03;

public class Problem3 {
    
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    
    /**
     * 연결 리스트의 중간 노드 찾기 (Middle of the Linked List)
     * 
     * 문제: 주어진 연결 리스트의 중간 노드를 반환하세요.
     * 만약 중간 노드가 두 개라면, 두 번째 중간 노드를 반환하세요.
     * 
     * 예시 1:
     * 입력: [1,2,3,4,5]
     * 출력: [3,4,5] (3부터 시작하는 노드)
     * 
     * 예시 2:
     * 입력: [1,2,3,4,5,6]
     * 출력: [4,5,6] (4부터 시작하는 노드)
     * 
     * 제약사항:
     * - 리스트의 노드 수는 [1, 100] 범위입니다.
     * - 노드의 값은 [1, 100] 범위입니다.
     */
    
    // 투 포인터 (Slow-Fast Pointer) 방법
    public static ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        
        // fast가 끝에 도달할 때까지 slow는 1칸, fast는 2칸씩 이동
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        
        return slow;  // slow가 중간 지점
    }
    
    // 배열을 이용한 방법 (공간 복잡도 O(n))
    public static ListNode middleNodeArray(ListNode head) {
        ListNode[] nodes = new ListNode[100];  // 최대 100개 노드
        int length = 0;
        
        // 모든 노드를 배열에 저장
        ListNode current = head;
        while (current != null) {
            nodes[length] = current;
            length++;
            current = current.next;
        }
        
        return nodes[length / 2];  // 중간 인덱스 반환
    }
    
    // 길이를 먼저 계산하는 방법
    public static ListNode middleNodeTwoPass(ListNode head) {
        // 1단계: 길이 계산
        int length = 0;
        ListNode current = head;
        while (current != null) {
            length++;
            current = current.next;
        }
        
        // 2단계: 중간 위치로 이동
        int middle = length / 2;
        current = head;
        for (int i = 0; i < middle; i++) {
            current = current.next;
        }
        
        return current;
    }
    
    // 테스트용 헬퍼 메소드들
    public static ListNode createList(int... values) {
        if (values.length == 0) return null;
        
        ListNode head = new ListNode(values[0]);
        ListNode current = head;
        
        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }
        
        return head;
    }
    
    public static int[] toArrayFromNode(ListNode head) {
        if (head == null) return new int[0];
        
        // 길이 계산
        int length = 0;
        ListNode temp = head;
        while (temp != null) {
            length++;
            temp = temp.next;
        }
        
        // 배열로 변환
        int[] result = new int[length];
        int index = 0;
        while (head != null) {
            result[index++] = head.val;
            head = head.next;
        }
        
        return result;
    }
    
    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(",");
        }
        System.out.print("]");
    }
    
    public static void main(String[] args) {
        System.out.println("=== 연결 리스트의 중간 노드 찾기 문제 ===");
        
        // 테스트 케이스 1: 홀수 개의 노드
        ListNode list1 = createList(1, 2, 3, 4, 5);
        ListNode middle1 = middleNode(list1);
        int[] result1 = toArrayFromNode(middle1);
        System.out.println("테스트 1 (홀수 길이):");
        System.out.print("입력: [1,2,3,4,5] -> 중간부터 출력: ");
        printArray(result1);
        System.out.println();
        assert result1.length == 3;
        assert result1[0] == 3 && result1[1] == 4 && result1[2] == 5;
        
        // 테스트 케이스 2: 짝수 개의 노드
        ListNode list2 = createList(1, 2, 3, 4, 5, 6);
        ListNode middle2 = middleNode(list2);
        int[] result2 = toArrayFromNode(middle2);
        System.out.println("\n테스트 2 (짝수 길이):");
        System.out.print("입력: [1,2,3,4,5,6] -> 중간부터 출력: ");
        printArray(result2);
        System.out.println();
        assert result2.length == 3;
        assert result2[0] == 4 && result2[1] == 5 && result2[2] == 6;
        
        // 테스트 케이스 3: 단일 노드
        ListNode list3 = createList(1);
        ListNode middle3 = middleNode(list3);
        int[] result3 = toArrayFromNode(middle3);
        System.out.println("\n테스트 3 (단일 노드):");
        System.out.print("입력: [1] -> 중간부터 출력: ");
        printArray(result3);
        System.out.println();
        assert result3.length == 1;
        assert result3[0] == 1;
        
        // 테스트 케이스 4: 두 개의 노드
        ListNode list4 = createList(1, 2);
        ListNode middle4 = middleNode(list4);
        int[] result4 = toArrayFromNode(middle4);
        System.out.println("\n테스트 4 (두 개 노드):");
        System.out.print("입력: [1,2] -> 중간부터 출력: ");
        printArray(result4);
        System.out.println();
        assert result4.length == 1;
        assert result4[0] == 2;
        
        // 테스트 케이스 5: 배열 방법으로 검증
        ListNode list5 = createList(1, 2, 3, 4);
        ListNode middle5a = middleNode(list5);
        ListNode middle5b = middleNodeArray(createList(1, 2, 3, 4));
        assert middle5a.val == middle5b.val;
        int[] result5 = toArrayFromNode(middle5a);
        System.out.println("\n테스트 5 (배열 방법 비교):");
        System.out.print("입력: [1,2,3,4] -> 중간부터 출력: ");
        printArray(result5);
        System.out.println();
        assert result5.length == 2;
        assert result5[0] == 3 && result5[1] == 4;
        
        // 테스트 케이스 6: 두 번의 순회 방법으로 검증
        ListNode list6 = createList(1, 2, 3, 4, 5, 6, 7);
        ListNode middle6a = middleNode(list6);
        ListNode middle6b = middleNodeTwoPass(createList(1, 2, 3, 4, 5, 6, 7));
        assert middle6a.val == middle6b.val;
        int[] result6 = toArrayFromNode(middle6a);
        System.out.println("\n테스트 6 (두 번 순회 방법 비교):");
        System.out.print("입력: [1,2,3,4,5,6,7] -> 중간부터 출력: ");
        printArray(result6);
        System.out.println();
        assert result6.length == 4;
        assert result6[0] == 4 && result6[1] == 5 && result6[2] == 6 && result6[3] == 7;
        
        System.out.println("\n✅ 모든 테스트 통과! 중간 노드 찾기 완료!");
        
        System.out.println("\n📋 알고리즘 설명:");
        System.out.println("1. 투 포인터(Slow-Fast) 방법: slow는 1칸, fast는 2칸씩 이동");
        System.out.println("2. fast가 끝에 도달하면 slow가 중간에 위치");
        System.out.println("3. 시간 복잡도: O(n), 공간 복잡도: O(1)");
        System.out.println("4. 짝수 길이일 때는 두 번째 중간 노드 반환");
        System.out.println("5. 다른 방법: 배열 저장, 두 번 순회 (더 많은 메모리 사용)");
    }
}