package day01;

/**
 * 문제 1: 유효한 팰린드롬 (Valid Palindrome) ⭐
 * 
 * 문자열이 팰린드롬인지 확인하는 함수를 작성하세요.
 * - 대소문자 구분하지 않음
 * - 알파벳과 숫자만 고려
 * 
 * 예시:
 * 입력: "A man, a plan, a canal: Panama"
 * 출력: true
 */
public class Problem1 {
    
    public boolean isPalindrome(String s) {
        // TODO: 구현하세요
        // 힌트: 1) 알파벳과 숫자만 남기고 소문자로 변환
        //       2) 투 포인터로 양끝에서 비교
        
        return false;
    }
    
    // 해답: 아래 주석을 해제하여 확인
    /*
    public boolean isPalindromeSolution(String s) {
        String cleaned = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0, right = cleaned.length() - 1;
        
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    */
    
    public static void main(String[] args) {
        Problem1 vp = new Problem1();
        
        // 테스트 케이스
        System.out.println(vp.isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(vp.isPalindrome("race a car")); // false
        System.out.println(vp.isPalindrome("")); // true
    }
}