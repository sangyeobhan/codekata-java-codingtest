package day03;

public class Day03Methods {
    
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
        
        @Override
        public String toString() {
            return "Node(" + val + ")";
        }
    }
    
    public static void main(String[] args) {
        
        // 1. 노드 생성 메소드
        ListNode node = createNode(10);
        assert node.val == 10 && node.next == null;
        
        // 2. 리스트 생성 메소드 (가변 인자)
        ListNode list = createList(1, 2, 3, 4);
        assert getLength(list) == 4;
        
        // 3. 빈 리스트 생성
        ListNode empty = createList();
        assert empty == null;
        
        // 4. 리스트 길이 계산
        assert getLength(list) == 4;
        assert getLength(empty) == 0;
        
        // 5. 특정 인덱스의 값 가져오기
        assert getValueAt(list, 0) == 1;
        assert getValueAt(list, 2) == 3;
        assert getValueAt(list, 10) == -1; // 범위 밖
        
        // 6. 특정 값이 존재하는지 확인
        assert contains(list, 3) == true;
        assert contains(list, 99) == false;
        assert contains(empty, 1) == false;
        
        // 7. 특정 값의 인덱스 찾기
        assert indexOf(list, 3) == 2;
        assert indexOf(list, 99) == -1;
        
        // 8. 리스트 끝에 추가
        ListNode list8 = createList(1, 2, 3, 4);
        ListNode withFive = append(list8, 5);
        assert getLength(withFive) == 5;
        assert getValueAt(withFive, 4) == 5;
        
        // 9. 리스트 앞에 추가
        ListNode list9 = createList(1, 2, 3, 4);
        ListNode withZero = prepend(list9, 0);
        assert getValueAt(withZero, 0) == 0;
        assert getLength(withZero) == 5;
        
        // 10. 특정 인덱스에 삽입
        ListNode list10 = createList(1, 2, 3, 4);
        ListNode inserted = insertAt(list10, 2, 99);
        assert getValueAt(inserted, 2) == 99;
        assert getLength(inserted) == 5;
        
        // 11. 첫 번째 노드 제거
        ListNode list11 = createList(1, 2, 3, 4);
        ListNode withoutFirst = removeFirst(list11);
        assert getValueAt(withoutFirst, 0) == 2;
        assert getLength(withoutFirst) == 3;
        
        // 12. 마지막 노드 제거
        ListNode list12 = createList(1, 2, 3, 4);
        ListNode withoutLast = removeLast(list12);
        assert getLength(withoutLast) == 3;
        assert getValueAt(withoutLast, 2) == 3;
        
        // 13. 특정 값 제거 (첫 번째 발견)
        ListNode list13 = createList(1, 2, 3, 4);
        ListNode removed = removeValue(list13, 3);
        assert !contains(removed, 3);
        assert getLength(removed) == 3;
        
        // 14. 리스트 뒤집기
        ListNode reversed = reverse(createList(1, 2, 3));
        assert getValueAt(reversed, 0) == 3;
        assert getValueAt(reversed, 1) == 2;
        assert getValueAt(reversed, 2) == 1;
        
        // 15. 리스트 복사
        ListNode list15 = createList(1, 2, 3, 4);
        ListNode copied = copy(list15);
        assert copied != list15; // 다른 객체
        assert getLength(copied) == getLength(list15);
        assert getValueAt(copied, 0) == getValueAt(list15, 0);
        
        // 16. 두 리스트 연결
        ListNode list16a = createList(1, 2);
        ListNode list16b = createList(3, 4);
        ListNode concatenated = concat(list16a, list16b);
        assert getLength(concatenated) == 4;
        assert getValueAt(concatenated, 2) == 3;
        
        // 17. 중간 노드 찾기 (slow-fast 포인터)
        ListNode list17 = createList(1, 2, 3, 4);
        ListNode middle = findMiddle(list17);
        assert middle.val == 3; // 1,2,3,4에서 3이 중간
        
        // 18. 리스트가 비어있는지 확인
        assert isEmpty(empty) == true;
        ListNode list18 = createList(1, 2, 3, 4);
        assert isEmpty(list18) == false;
        
        System.out.println("Day 3 - 연결 리스트 메소드 활용: 모든 테스트 통과!");
    }
    
    static ListNode createNode(int val) {
        return new ListNode(val);
    }
    
    static ListNode createList(int... values) {
        if (values.length == 0) return null;
        
        ListNode head = new ListNode(values[0]);
        ListNode current = head;
        
        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }
        
        return head;
    }
    
    static int getLength(ListNode head) {
        int count = 0;
        while (head != null) {
            count++;
            head = head.next;
        }
        return count;
    }
    
    static int getValueAt(ListNode head, int index) {
        if (index < 0) return -1;
        
        int current = 0;
        while (head != null && current < index) {
            head = head.next;
            current++;
        }
        
        return head != null ? head.val : -1;
    }
    
    static boolean contains(ListNode head, int target) {
        while (head != null) {
            if (head.val == target) return true;
            head = head.next;
        }
        return false;
    }
    
    static int indexOf(ListNode head, int target) {
        int index = 0;
        while (head != null) {
            if (head.val == target) return index;
            head = head.next;
            index++;
        }
        return -1;
    }
    
    static ListNode append(ListNode head, int val) {
        ListNode newNode = new ListNode(val);
        if (head == null) return newNode;
        
        ListNode current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        
        return head;
    }
    
    static ListNode prepend(ListNode head, int val) {
        return new ListNode(val, head);
    }
    
    static ListNode insertAt(ListNode head, int index, int val) {
        if (index == 0) return new ListNode(val, head);
        if (head == null || index < 0) return head;
        
        ListNode current = head;
        for (int i = 0; i < index - 1 && current.next != null; i++) {
            current = current.next;
        }
        
        current.next = new ListNode(val, current.next);
        return head;
    }
    
    static ListNode removeFirst(ListNode head) {
        return head != null ? head.next : null;
    }
    
    static ListNode removeLast(ListNode head) {
        if (head == null || head.next == null) return null;
        
        ListNode current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
        
        return head;
    }
    
    static ListNode removeValue(ListNode head, int target) {
        if (head == null) return null;
        if (head.val == target) return head.next;
        
        ListNode current = head;
        while (current.next != null && current.next.val != target) {
            current = current.next;
        }
        
        if (current.next != null) {
            current.next = current.next.next;
        }
        
        return head;
    }
    
    static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode current = head;
        
        while (current != null) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        
        return prev;
    }
    
    static ListNode copy(ListNode head) {
        if (head == null) return null;
        
        ListNode newHead = new ListNode(head.val);
        ListNode current = newHead;
        head = head.next;
        
        while (head != null) {
            current.next = new ListNode(head.val);
            current = current.next;
            head = head.next;
        }
        
        return newHead;
    }
    
    static ListNode concat(ListNode list1, ListNode list2) {
        if (list1 == null) return list2;
        
        ListNode current = list1;
        while (current.next != null) {
            current = current.next;
        }
        current.next = list2;
        
        return list1;
    }
    
    static ListNode findMiddle(ListNode head) {
        if (head == null) return null;
        
        ListNode slow = head;
        ListNode fast = head;
        
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        
        return slow;
    }
    
    static boolean isEmpty(ListNode head) {
        return head == null;
    }
}