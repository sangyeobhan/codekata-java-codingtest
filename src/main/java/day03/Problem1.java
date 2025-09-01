package day03;

public class Problem1 {
    
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    
    /**
     * 연결 리스트 뒤집기 (Reverse Linked List)
     * 
     * 문제: 주어진 연결 리스트를 뒤집어서 반환하세요.
     * 
     * 예시:
     * 입력: 1 -> 2 -> 3 -> 4 -> 5
     * 출력: 5 -> 4 -> 3 -> 2 -> 1
     * 
     * 제약사항:
     * - 노드의 개수는 [0, 5000] 범위입니다.
     * - 노드의 값은 [-5000, 5000] 범위입니다.
     */
    
    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode current = head;
        
        while (current != null) {
            ListNode nextTemp = current.next;  // 다음 노드 저장
            current.next = prev;               // 현재 노드의 방향을 이전 노드로 변경
            prev = current;                    // prev를 현재 노드로 이동
            current = nextTemp;                // current를 다음 노드로 이동
        }
        
        return prev;  // prev가 새로운 head
    }
    
    // 재귀적 방법
    public static ListNode reverseListRecursive(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        
        ListNode newHead = reverseListRecursive(head.next);
        head.next.next = head;
        head.next = null;
        
        return newHead;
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
    
    public static int[] toArray(ListNode head) {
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
    
    public static void main(String[] args) {
        System.out.println("=== 연결 리스트 뒤집기 문제 ===");
        
        // 테스트 케이스 1: 일반적인 경우
        ListNode list1 = createList(1, 2, 3, 4, 5);
        ListNode reversed1 = reverseList(list1);
        int[] result1 = toArray(reversed1);
        System.out.println("테스트 1 - 입력: [1,2,3,4,5]");
        System.out.print("출력: [");
        for (int i = 0; i < result1.length; i++) {
            System.out.print(result1[i]);
            if (i < result1.length - 1) System.out.print(",");
        }
        System.out.println("]");
        assert result1.length == 5;
        assert result1[0] == 5 && result1[1] == 4 && result1[2] == 3 && result1[3] == 2 && result1[4] == 1;
        
        // 테스트 케이스 2: 두 개 노드
        ListNode list2 = createList(1, 2);
        ListNode reversed2 = reverseList(list2);
        int[] result2 = toArray(reversed2);
        System.out.println("\n테스트 2 - 입력: [1,2]");
        System.out.print("출력: [");
        for (int i = 0; i < result2.length; i++) {
            System.out.print(result2[i]);
            if (i < result2.length - 1) System.out.print(",");
        }
        System.out.println("]");
        assert result2.length == 2;
        assert result2[0] == 2 && result2[1] == 1;
        
        // 테스트 케이스 3: 단일 노드
        ListNode list3 = createList(1);
        ListNode reversed3 = reverseList(list3);
        int[] result3 = toArray(reversed3);
        System.out.println("\n테스트 3 - 입력: [1]");
        System.out.print("출력: [");
        for (int i = 0; i < result3.length; i++) {
            System.out.print(result3[i]);
            if (i < result3.length - 1) System.out.print(",");
        }
        System.out.println("]");
        assert result3.length == 1;
        assert result3[0] == 1;
        
        // 테스트 케이스 4: 빈 리스트
        ListNode list4 = null;
        ListNode reversed4 = reverseList(list4);
        int[] result4 = toArray(reversed4);
        System.out.println("\n테스트 4 - 입력: []");
        System.out.println("출력: []");
        assert result4.length == 0;
        
        // 테스트 케이스 5: 재귀적 방법 테스트
        ListNode list5 = createList(1, 2, 3);
        ListNode reversed5 = reverseListRecursive(list5);
        int[] result5 = toArray(reversed5);
        System.out.println("\n테스트 5 (재귀) - 입력: [1,2,3]");
        System.out.print("출력: [");
        for (int i = 0; i < result5.length; i++) {
            System.out.print(result5[i]);
            if (i < result5.length - 1) System.out.print(",");
        }
        System.out.println("]");
        assert result5.length == 3;
        assert result5[0] == 3 && result5[1] == 2 && result5[2] == 1;
        
        System.out.println("\n✅ 모든 테스트 통과! 연결 리스트 뒤집기 완료!");
        
        System.out.println("\n📋 알고리즘 설명:");
        System.out.println("1. 반복적 방법: 세 개의 포인터(prev, current, next)를 사용");
        System.out.println("2. 각 노드의 next 포인터를 이전 노드로 변경");
        System.out.println("3. 시간 복잡도: O(n), 공간 복잡도: O(1)");
        System.out.println("4. 재귀적 방법도 가능하지만 공간 복잡도가 O(n)");
    }
}