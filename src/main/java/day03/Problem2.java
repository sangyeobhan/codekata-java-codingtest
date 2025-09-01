package day03;

public class Problem2 {
    
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    
    /**
     * 두 정렬된 연결 리스트 병합 (Merge Two Sorted Lists)
     * 
     * 문제: 오름차순으로 정렬된 두 연결 리스트를 하나의 정렬된 리스트로 병합하세요.
     * 
     * 예시:
     * 입력: list1 = [1,2,4], list2 = [1,3,4]
     * 출력: [1,1,2,3,4,4]
     * 
     * 제약사항:
     * - 두 리스트의 노드 수는 [0, 50] 범위입니다.
     * - 노드의 값은 [-100, 100] 범위입니다.
     * - 두 리스트 모두 오름차순으로 정렬되어 있습니다.
     */
    
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // 더미 노드를 사용해서 결과 리스트의 시작점을 쉽게 관리
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        
        // 두 리스트 모두 null이 아닐 때까지 비교하며 병합
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }
        
        // 남은 노드들을 연결
        if (list1 != null) {
            current.next = list1;
        } else {
            current.next = list2;
        }
        
        return dummy.next;  // 더미 노드 다음부터가 실제 결과
    }
    
    // 재귀적 방법
    public static ListNode mergeTwoListsRecursive(ListNode list1, ListNode list2) {
        if (list1 == null) return list2;
        if (list2 == null) return list1;
        
        if (list1.val <= list2.val) {
            list1.next = mergeTwoListsRecursive(list1.next, list2);
            return list1;
        } else {
            list2.next = mergeTwoListsRecursive(list1, list2.next);
            return list2;
        }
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
    
    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(",");
        }
        System.out.print("]");
    }
    
    public static void main(String[] args) {
        System.out.println("=== 두 정렬된 연결 리스트 병합 문제 ===");
        
        // 테스트 케이스 1: 일반적인 경우
        ListNode list1 = createList(1, 2, 4);
        ListNode list2 = createList(1, 3, 4);
        ListNode merged1 = mergeTwoLists(list1, list2);
        int[] result1 = toArray(merged1);
        System.out.println("테스트 1:");
        System.out.print("입력: list1 = [1,2,4], list2 = [1,3,4] -> 출력: ");
        printArray(result1);
        System.out.println();
        assert result1.length == 6;
        assert result1[0] == 1 && result1[1] == 1 && result1[2] == 2 && result1[3] == 3 && result1[4] == 4 && result1[5] == 4;
        
        // 테스트 케이스 2: 한 리스트가 비어있는 경우
        ListNode list3 = createList();
        ListNode list4 = createList(0);
        ListNode merged2 = mergeTwoLists(list3, list4);
        int[] result2 = toArray(merged2);
        System.out.println("\n테스트 2:");
        System.out.print("입력: list1 = [], list2 = [0] -> 출력: ");
        printArray(result2);
        System.out.println();
        assert result2.length == 1;
        assert result2[0] == 0;
        
        // 테스트 케이스 3: 두 리스트가 모두 비어있는 경우
        ListNode list5 = createList();
        ListNode list6 = createList();
        ListNode merged3 = mergeTwoLists(list5, list6);
        int[] result3 = toArray(merged3);
        System.out.println("\n테스트 3:");
        System.out.print("입력: list1 = [], list2 = [] -> 출력: ");
        printArray(result3);
        System.out.println();
        assert result3.length == 0;
        
        // 테스트 케이스 4: 길이가 다른 경우
        ListNode list7 = createList(1, 5, 9);
        ListNode list8 = createList(2, 3, 4, 6, 7, 8);
        ListNode merged4 = mergeTwoLists(list7, list8);
        int[] result4 = toArray(merged4);
        System.out.println("\n테스트 4:");
        System.out.print("입력: list1 = [1,5,9], list2 = [2,3,4,6,7,8] -> 출력: ");
        printArray(result4);
        System.out.println();
        assert result4.length == 9;
        assert result4[0] == 1 && result4[1] == 2 && result4[2] == 3 && result4[8] == 9;
        
        // 테스트 케이스 5: 재귀적 방법 테스트
        ListNode list9 = createList(1, 3, 5);
        ListNode list10 = createList(2, 4, 6);
        ListNode merged5 = mergeTwoListsRecursive(list9, list10);
        int[] result5 = toArray(merged5);
        System.out.println("\n테스트 5 (재귀):");
        System.out.print("입력: list1 = [1,3,5], list2 = [2,4,6] -> 출력: ");
        printArray(result5);
        System.out.println();
        assert result5.length == 6;
        assert result5[0] == 1 && result5[1] == 2 && result5[2] == 3 && result5[3] == 4 && result5[4] == 5 && result5[5] == 6;
        
        // 테스트 케이스 6: 같은 값들이 많은 경우
        ListNode list11 = createList(1, 1, 2);
        ListNode list12 = createList(1, 2, 2);
        ListNode merged6 = mergeTwoLists(list11, list12);
        int[] result6 = toArray(merged6);
        System.out.println("\n테스트 6:");
        System.out.print("입력: list1 = [1,1,2], list2 = [1,2,2] -> 출력: ");
        printArray(result6);
        System.out.println();
        assert result6.length == 6;
        assert result6[0] == 1 && result6[1] == 1 && result6[2] == 1 && result6[3] == 2 && result6[4] == 2 && result6[5] == 2;
        
        System.out.println("\n✅ 모든 테스트 통과! 두 리스트 병합 완료!");
        
        System.out.println("\n📋 알고리즘 설명:");
        System.out.println("1. 반복적 방법: 더미 노드를 사용해 결과 리스트 구성");
        System.out.println("2. 두 리스트를 앞에서부터 비교하며 작은 값을 먼저 연결");
        System.out.println("3. 한 리스트가 끝나면 나머지 리스트를 그대로 연결");
        System.out.println("4. 시간 복잡도: O(m + n), 공간 복잡도: O(1)");
        System.out.println("5. 재귀적 방법도 가능하지만 공간 복잡도가 O(m + n)");
    }
}