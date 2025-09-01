package day01;

import utils.ArrayUtils;

/**
 * 문제 2: 문자열 뒤집기 (Reverse String) ⭐
 * 
 * 문자 배열을 제자리에서 뒤집는 함수를 작성하세요.
 * 
 * 예시:
 * 입력: ['h','e','l','l','o']
 * 출력: ['o','l','l','e','h']
 */
public class Problem2 {
    
    public void reverseString(char[] s) {
        // TODO: 구현하세요
        // 힌트: 투 포인터로 양끝에서 시작해서 가운데로 이동하며 swap
    }
    
    // 해답: 아래 주석을 해제하여 확인
    /*
    public void reverseStringSolution(char[] s) {
        int left = 0, right = s.length - 1;
        
        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }
    */
    
    public static void main(String[] args) {
        Problem2 rs = new Problem2();
        
        // 테스트 케이스 1
        char[] s1 = {'h','e','l','l','o'};
        System.out.print("Before: ");
        System.out.println(s1);
        rs.reverseString(s1);
        System.out.print("After: ");
        System.out.println(s1);
        
        // 테스트 케이스 2
        char[] s2 = {'H','a','n','n','a','h'};
        System.out.print("Before: ");
        System.out.println(s2);
        rs.reverseString(s2);
        System.out.print("After: ");
        System.out.println(s2);
    }
}