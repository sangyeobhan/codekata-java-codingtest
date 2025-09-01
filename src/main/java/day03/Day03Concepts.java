package day03;

public class Day03Concepts {
    
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    
    public static void main(String[] args) {
        
        // 1. ListNode 생성과 연결
        ListNode node1 = new ListNode(1);
        ListNode node2 = new ListNode(2);
        ListNode node3 = new ListNode(3);
        node1.next = node2;
        node2.next = node3;
        assert node1.val == 1 && node1.next.val == 2 && node1.next.next.val == 3;
        
        // 2. null 참조 처리
        ListNode nullNode = null;
        assert nullNode == null;
        assert node3.next == null;
        
        // 3. 단일 노드 생성
        ListNode single = new ListNode(42);
        assert single.val == 42;
        assert single.next == null;
        
        // 4. 체이닝 방식으로 리스트 생성
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3)));
        assert head.val == 1 && head.next.val == 2 && head.next.next.val == 3;
        
        // 5. 리스트 길이 계산
        int length = getLength(head);
        assert length == 3;
        
        // 6. 빈 리스트 길이
        assert getLength(null) == 0;
        
        // 7. 단일 노드 길이
        assert getLength(single) == 1;
        
        // 8. 리스트 순회 - 값 출력은 하지 않고 검증만
        boolean canTraverse = traverseAndCheck(head, new int[]{1, 2, 3});
        assert canTraverse;
        
        // 9. 마지막 노드 찾기
        ListNode last = findLast(head);
        assert last != null && last.val == 3 && last.next == null;
        
        // 10. 빈 리스트에서 마지막 노드
        assert findLast(null) == null;
        
        // 11. 특정 값 찾기
        ListNode found = findValue(head, 2);
        assert found != null && found.val == 2;
        
        // 12. 없는 값 찾기
        assert findValue(head, 99) == null;
        
        // 13. 인덱스로 노드 찾기 (0-based)
        ListNode atIndex = findAtIndex(head, 1);
        assert atIndex != null && atIndex.val == 2;
        
        // 14. 범위 밖 인덱스
        assert findAtIndex(head, 10) == null;
        assert findAtIndex(head, -1) == null;
        
        // 15. 두 노드가 같은 객체인지 확인
        assert head == head; // 같은 참조
        assert head != new ListNode(1); // 다른 객체
        
        // 16. 리스트 복사 - 얕은 복사
        ListNode copied = shallowCopy(head);
        assert copied != head; // 다른 객체
        assert copied.val == head.val; // 같은 값
        
        // 17. 노드 삽입 - 맨 앞
        ListNode newHead = insertAtFront(head, 0);
        assert newHead.val == 0 && newHead.next == head;
        
        // 18. 노드 삽입 - 맨 뒤  
        ListNode withTail = insertAtEnd(head, 4);
        assert getLength(withTail) == 4;
        assert findLast(withTail).val == 4;
        
        // 19. 빈 리스트에 삽입
        ListNode fromEmpty = insertAtEnd(null, 100);
        assert fromEmpty.val == 100 && fromEmpty.next == null;
        
        // 20. 순환 리스트 생성과 탐지
        ListNode cycleNode = new ListNode(1);
        cycleNode.next = new ListNode(2);
        cycleNode.next.next = cycleNode; // 순환 생성
        assert hasCycle(cycleNode);
        assert !hasCycle(head); // 일반 리스트는 순환 없음
        
        System.out.println("Day 3 - 연결 리스트 핵심 개념: 모든 테스트 통과!");
    }
    
    static int getLength(ListNode head) {
        int count = 0;
        while (head != null) {
            count++;
            head = head.next;
        }
        return count;
    }
    
    static boolean traverseAndCheck(ListNode head, int[] expected) {
        int index = 0;
        while (head != null && index < expected.length) {
            if (head.val != expected[index]) return false;
            head = head.next;
            index++;
        }
        return head == null && index == expected.length;
    }
    
    static ListNode findLast(ListNode head) {
        if (head == null) return null;
        while (head.next != null) {
            head = head.next;
        }
        return head;
    }
    
    static ListNode findValue(ListNode head, int target) {
        while (head != null) {
            if (head.val == target) return head;
            head = head.next;
        }
        return null;
    }
    
    static ListNode findAtIndex(ListNode head, int index) {
        if (index < 0) return null;
        int current = 0;
        while (head != null && current < index) {
            head = head.next;
            current++;
        }
        return head;
    }
    
    static ListNode shallowCopy(ListNode head) {
        if (head == null) return null;
        return new ListNode(head.val);
    }
    
    static ListNode insertAtFront(ListNode head, int val) {
        return new ListNode(val, head);
    }
    
    static ListNode insertAtEnd(ListNode head, int val) {
        ListNode newNode = new ListNode(val);
        if (head == null) return newNode;
        
        ListNode current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        return head;
    }
    
    static boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) return false;
        
        ListNode slow = head;
        ListNode fast = head.next;
        
        while (fast != null && fast.next != null) {
            if (slow == fast) return true;
            slow = slow.next;
            fast = fast.next.next;
        }
        return false;
    }
}