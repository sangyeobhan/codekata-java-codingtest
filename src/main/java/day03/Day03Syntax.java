package day03;

public class Day03Syntax {
    
    static class ListNode {
        int val;
        ListNode next;
        
        ListNode() {
            this.val = 0;
            this.next = null;
        }
        
        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
        
        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
    
    public static void main(String[] args) {
        
        // 1. 클래스 정의와 인스턴스 생성
        ListNode node = new ListNode();
        assert node.val == 0 && node.next == null;
        
        // 2. 생성자 오버로딩 활용
        ListNode node1 = new ListNode(10);
        ListNode node2 = new ListNode(20, node1);
        assert node1.val == 10 && node2.next == node1;
        
        // 3. 참조 변수와 null
        ListNode ref1 = node1;
        ListNode ref2 = null;
        assert ref1 == node1; // 같은 객체 참조
        assert ref2 == null;
        
        // 4. 참조 변경
        ref1 = node2;
        assert ref1 == node2 && ref1 != node1;
        
        // 5. 필드 접근 및 수정
        node1.val = 100;
        assert node1.val == 100;
        node1.next = node2;
        assert node1.next == node2;
        
        // 6. null 체크와 안전한 접근
        ListNode nullPtr = null;
        if (nullPtr != null) {
            int val = nullPtr.val; // 실행되지 않음
            assert false; // 여기 도달하면 안됨
        }
        assert nullPtr == null;
        
        // 7. 조건부 접근 (null이 아닐 때만)
        ListNode maybeNull = node1;
        int safeValue = (maybeNull != null) ? maybeNull.val : -1;
        assert safeValue == 100;
        
        // 8. 연쇄 접근 (chaining)
        ListNode chain = new ListNode(1, new ListNode(2, new ListNode(3)));
        assert chain.next.next.val == 3;
        
        // 9. 안전한 연쇄 접근
        ListNode ptr = chain;
        if (ptr != null && ptr.next != null && ptr.next.next != null) {
            assert ptr.next.next.val == 3;
        }
        
        // 10. while 루프를 이용한 순회
        int count = 0;
        ListNode current = chain;
        while (current != null) {
            count++;
            current = current.next;
        }
        assert count == 3;
        
        // 11. for 루프 스타일 순회
        int sum = 0;
        for (ListNode curr = chain; curr != null; curr = curr.next) {
            sum += curr.val;
        }
        assert sum == 6; // 1 + 2 + 3
        
        // 12. 지역 변수와 스코프
        {
            ListNode localNode = new ListNode(99);
            assert localNode.val == 99;
        }
        // localNode는 여기서 접근 불가
        
        // 13. 메소드 파라미터로 전달
        boolean result = isNotNull(chain);
        assert result == true;
        
        // 14. 메소드에서 null 처리
        assert isNotNull(null) == false;
        
        // 15. 객체 비교 vs 값 비교
        ListNode a = new ListNode(5);
        ListNode b = new ListNode(5);
        assert a != b; // 다른 객체
        assert a.val == b.val; // 같은 값
        
        // 16. 참조 복사 vs 객체 생성
        ListNode ref = a; // 참조 복사
        ListNode copy = new ListNode(a.val); // 새 객체 생성
        assert ref == a;
        assert copy != a && copy.val == a.val;
        
        // 17. this 키워드 사용 (생성자에서 확인됨)
        ListNode withThis = new ListNode(42);
        assert withThis.val == 42;
        
        // 18. 메소드 체이닝 시뮬레이션
        ListNode head = createChain(1, 2, 3);
        assert head.val == 1 && head.next.val == 2 && head.next.next.val == 3;
        
        System.out.println("Day 3 - 연결 리스트 자바 문법: 모든 테스트 통과!");
    }
    
    static boolean isNotNull(ListNode node) {
        return node != null;
    }
    
    static ListNode createChain(int... values) {
        if (values.length == 0) return null;
        
        ListNode head = new ListNode(values[0]);
        ListNode current = head;
        
        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }
        
        return head;
    }
}