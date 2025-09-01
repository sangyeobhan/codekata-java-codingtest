class test_debug2 {
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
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
    
    static ListNode prepend(ListNode head, int val) {
        return new ListNode(val, head);
    }
    
    public static void main(String[] args) {
        // 9. 리스트 앞에 추가
        ListNode list9 = createList(1, 2, 3, 4);
        System.out.println("list9 length: " + getLength(list9));
        
        ListNode withZero = prepend(list9, 0);
        System.out.println("withZero first value: " + getValueAt(withZero, 0));
        System.out.println("withZero length: " + getLength(withZero));
        
        // 내용 출력
        ListNode curr = withZero;
        System.out.print("Contents: ");
        while (curr != null) {
            System.out.print(curr.val + " ");
            curr = curr.next;
        }
        System.out.println();
        
        // 이 두 assertion을 체크
        System.out.println("getValueAt(withZero, 0) == 0: " + (getValueAt(withZero, 0) == 0));
        System.out.println("getLength(withZero) == 5: " + (getLength(withZero) == 5));
    }
}