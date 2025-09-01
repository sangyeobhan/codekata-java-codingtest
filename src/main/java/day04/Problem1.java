package day04;

import java.util.*;

/**
 * 문제 1: 유효한 괄호 (Valid Parentheses) ⭐
 * 
 * 괄호 문자열이 올바르게 매칭되는지 확인하는 함수를 작성하세요.
 * - '()', '[]', '{}' 세 종류의 괄호 사용
 * - 열린 괄호는 같은 타입의 닫힌 괄호로 닫혀야 함
 * - 괄호는 올바른 순서로 닫혀야 함
 * 
 * 예시:
 * 입력: "()[]{}"
 * 출력: true
 * 
 * 입력: "([)]" 
 * 출력: false
 */
public class Problem1 {
    
    public boolean isValid(String s) {
        // TODO: 구현하세요
        // 힌트: 1) Stack 자료구조 사용
        //       2) 열린 괄호는 스택에 푸시
        //       3) 닫힌 괄호는 스택에서 팝하여 매칭 확인
        
        return false;
    }
    
    // 해답: 아래 주석을 해제하여 확인
    /*
    public boolean isValidSolution(String s) {
        Stack<Character> stack = new Stack<>();
        
        for (char c : s.toCharArray()) {
            // 열린 괄호인 경우 스택에 푸시
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            }
            // 닫힌 괄호인 경우
            else if (c == ')' || c == ']' || c == '}') {
                // 스택이 비어있으면 매칭 실패
                if (stack.isEmpty()) {
                    return false;
                }
                
                char top = stack.pop();
                
                // 괄호 타입이 맞지 않으면 매칭 실패
                if ((c == ')' && top != '(') ||
                    (c == ']' && top != '[') ||
                    (c == '}' && top != '{')) {
                    return false;
                }
            }
        }
        
        // 모든 괄호가 매칭되었는지 확인
        return stack.isEmpty();
    }
    */
    
    // HashMap을 사용한 더 간결한 해답
    /*
    public boolean isValidSolution2(String s) {
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> mapping = new HashMap<>();
        mapping.put(')', '(');
        mapping.put(']', '[');
        mapping.put('}', '{');
        
        for (char c : s.toCharArray()) {
            if (mapping.containsKey(c)) {
                // 닫힌 괄호인 경우
                char topElement = stack.isEmpty() ? '#' : stack.pop();
                if (topElement != mapping.get(c)) {
                    return false;
                }
            } else {
                // 열린 괄호인 경우
                stack.push(c);
            }
        }
        
        return stack.isEmpty();
    }
    */
    
    // ArrayDeque를 사용한 해답 (더 효율적)
    /*
    public boolean isValidSolution3(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        
        for (char c : s.toCharArray()) {
            switch (c) {
                case '(': case '[': case '{':
                    stack.push(c);
                    break;
                case ')':
                    if (stack.isEmpty() || stack.pop() != '(') return false;
                    break;
                case ']':
                    if (stack.isEmpty() || stack.pop() != '[') return false;
                    break;
                case '}':
                    if (stack.isEmpty() || stack.pop() != '{') return false;
                    break;
            }
        }
        
        return stack.isEmpty();
    }
    */
    
    public static void main(String[] args) {
        Problem1 solution = new Problem1();
        
        // 테스트 케이스들
        String[] testCases = {
            "()",           // true
            "()[]{}", 	    // true
            "(]",           // false
            "([)]",         // false
            "{[]}",         // true
            "",             // true (빈 문자열)
            "(((",          // false
            ")))",          // false
            "()[]{}",       // true
            "(())",         // true
            "([{}])",       // true
            "([{)}])"       // false
        };
        
        boolean[] expected = {
            true, true, false, false, true, true, 
            false, false, true, true, true, false
        };
        
        System.out.println("=== 유효한 괄호 테스트 ===");
        
        for (int i = 0; i < testCases.length; i++) {
            boolean result = solution.isValid(testCases[i]);
            boolean passed = (result == expected[i]);
            
            System.out.printf("테스트 %d: '%s' -> %s (기대값: %s) %s%n", 
                i + 1, testCases[i], result, expected[i], 
                passed ? "✓" : "✗");
        }
        
        System.out.println("\n💡 힌트:");
        System.out.println("1. Stack 자료구조의 LIFO 특성을 활용하세요");
        System.out.println("2. 열린 괄호를 만나면 스택에 push하세요");
        System.out.println("3. 닫힌 괄호를 만나면 스택에서 pop하여 매칭 확인하세요");
        System.out.println("4. 모든 처리가 끝났을 때 스택이 비어있어야 합니다");
        
        System.out.println("\n📚 관련 개념:");
        System.out.println("- Stack 자료구조의 LIFO (Last In First Out) 특성");
        System.out.println("- 괄호 매칭 알고리즘");
        System.out.println("- 문법 파싱의 기본 원리");
        System.out.println("- HashMap을 활용한 매핑");
    }
    
    // 추가 연습: 괄호 외 다른 문자가 포함된 경우
    public boolean isValidWithOtherChars(String s) {
        Stack<Character> stack = new Stack<>();
        
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                    (c == ']' && top != '[') ||
                    (c == '}' && top != '{')) {
                    return false;
                }
            }
            // 다른 문자는 무시
        }
        
        return stack.isEmpty();
    }
    
    // 시간복잡도 분석
    /*
    시간복잡도: O(n) - 문자열의 각 문자를 한 번씩 처리
    공간복잡도: O(n) - 최악의 경우 모든 문자가 열린 괄호인 경우 스택에 저장
    
    여기서 n은 입력 문자열의 길이
    */
}