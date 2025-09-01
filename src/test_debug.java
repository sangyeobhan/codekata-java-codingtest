class test_debug {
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
    
    static ListNode prepend(ListNode head, int val) {
        return new ListNode(val, head);
    }
    
    public static void main(String[] args) {
        ListNode list = createList(1, 2, 3, 4);
        System.out.println("Original list length: " + getLength(list));
        
        ListNode withZero = prepend(list, 0);
        System.out.println("After prepend length: " + getLength(withZero));
        
        // 내용 확인
        ListNode curr = withZero;
        System.out.print("Contents: ");
        while (curr != null) {
            System.out.print(curr.val + " ");
            curr = curr.next;
        }
        System.out.println();
    }
}