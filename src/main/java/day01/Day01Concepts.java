package day01;

/**
 * Day 1 - 문자열 핵심 개념 연습
 * 문자열 조작의 핵심 개념들을 assert로 검증하며 학습
 */
public class Day01Concepts {
    
    public static void main(String[] args) {
        System.out.println("=== Day 1 문자열 핵심 개념 연습 ===");
        
        // 1. String 불변성 이해
        assert testStringImmutability() : "문제 1 실패: String 불변성";
        System.out.println("✓ 문제 1: String 불변성 이해");
        
        // 2. StringBuilder vs String 성능
        assert testStringBuilderPerformance() : "문제 2 실패: StringBuilder 성능";
        System.out.println("✓ 문제 2: StringBuilder 성능 이해");
        
        // 3. String == vs equals 차이
        assert testStringComparison() : "문제 3 실패: String 비교";
        System.out.println("✓ 문제 3: String 비교 방법");
        
        // 4. charAt vs toCharArray 접근
        assert testCharAccess() : "문제 4 실패: 문자 접근 방법";
        System.out.println("✓ 문제 4: 문자 접근 방법");
        
        // 5. substring 동작 이해
        assert testSubstring() : "문제 5 실패: substring 동작";
        System.out.println("✓ 문제 5: substring 동작 이해");
        
        // 6. indexOf vs contains 차이
        assert testStringSearch() : "문제 6 실패: 문자열 검색";
        System.out.println("✓ 문제 6: 문자열 검색 방법");
        
        // 7. split 메소드 동작
        assert testStringSplit() : "문제 7 실패: split 동작";
        System.out.println("✓ 문제 7: split 메소드 이해");
        
        // 8. replace vs replaceAll 차이
        assert testStringReplace() : "문제 8 실패: replace 메소드";
        System.out.println("✓ 문제 8: replace 메소드 차이");
        
        // 9. trim vs strip 차이 (Java 11+)
        assert testStringTrim() : "문제 9 실패: 공백 제거";
        System.out.println("✓ 문제 9: 공백 제거 방법");
        
        // 10. 문자열 연결 방법들
        assert testStringConcatenation() : "문제 10 실패: 문자열 연결";
        System.out.println("✓ 문제 10: 문자열 연결 방법");
        
        // 11. isEmpty vs length 체크
        assert testStringEmpty() : "문제 11 실패: 빈 문자열 체크";
        System.out.println("✓ 문제 11: 빈 문자열 체크");
        
        // 12. 대소문자 변환
        assert testCaseConversion() : "문제 12 실패: 대소문자 변환";
        System.out.println("✓ 문제 12: 대소문자 변환");
        
        // 13. startsWith vs endsWith
        assert testStringPrefix() : "문제 13 실패: 접두사/접미사 체크";
        System.out.println("✓ 문제 13: 접두사/접미사 체크");
        
        // 14. String.valueOf vs toString
        assert testStringConversion() : "문제 14 실패: 문자열 변환";
        System.out.println("✓ 문제 14: 문자열 변환 방법");
        
        // 15. StringBuilder 메소드 체이닝
        assert testStringBuilderChaining() : "문제 15 실패: StringBuilder 체이닝";
        System.out.println("✓ 문제 15: StringBuilder 메소드 체이닝");
        
        // 16. 문자열 뒤집기 방법들
        assert testStringReverse() : "문제 16 실패: 문자열 뒤집기";
        System.out.println("✓ 문제 16: 문자열 뒤집기 방법");
        
        // 17. 팰린드롬 체크 로직
        assert testPalindromeLogic() : "문제 17 실패: 팰린드롬 체크";
        System.out.println("✓ 문제 17: 팰린드롬 체크 로직");
        
        // 18. 정규식 기본 패턴
        assert testBasicRegex() : "문제 18 실패: 정규식 패턴";
        System.out.println("✓ 문제 18: 정규식 기본 패턴");
        
        // 19. 문자열 정렬
        assert testStringSort() : "문제 19 실패: 문자열 정렬";
        System.out.println("✓ 문제 19: 문자열 정렬");
        
        // 20. StringBuffer vs StringBuilder
        assert testStringBufferVsBuilder() : "문제 20 실패: StringBuffer vs StringBuilder";
        System.out.println("✓ 문제 20: StringBuffer vs StringBuilder");
        
        System.out.println("\\n🎉 모든 문자열 개념 테스트 통과! 🎉");
    }
    
    private static boolean testStringImmutability() {
        String str = "hello";
        String original = str;
        str += " world";
        return !str.equals(original) && original.equals("hello");
    }
    
    private static boolean testStringBuilderPerformance() {
        // StringBuilder가 String 연결보다 효율적임을 보여주는 테스트
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            sb.append("a");
        }
        return sb.length() == 1000;
    }
    
    private static boolean testStringComparison() {
        String s1 = new String("test");
        String s2 = new String("test");
        String s3 = "test";
        String s4 = "test";
        
        return !s1.equals(s2) == false && // equals는 true
               s1 == s2 == false &&        // == 는 false (다른 객체)
               s3 == s4;                   // 리터럴은 같은 객체
    }
    
    private static boolean testCharAccess() {
        String str = "hello";
        char[] chars = str.toCharArray();
        
        return str.charAt(0) == 'h' &&
               chars[0] == 'h' &&
               str.charAt(0) == chars[0];
    }
    
    private static boolean testSubstring() {
        String str = "hello world";
        
        return str.substring(6).equals("world") &&
               str.substring(0, 5).equals("hello") &&
               str.substring(6, 11).equals("world");
    }
    
    private static boolean testStringSearch() {
        String str = "hello world";
        
        return str.indexOf("world") == 6 &&
               str.indexOf("xyz") == -1 &&
               str.contains("world") &&
               !str.contains("xyz");
    }
    
    private static boolean testStringSplit() {
        String str = "a,b,c,d";
        String[] parts = str.split(",");
        
        return parts.length == 4 &&
               parts[0].equals("a") &&
               parts[3].equals("d");
    }
    
    private static boolean testStringReplace() {
        String str = "hello hello hello";
        
        String replace1 = str.replace("hello", "hi");
        String replace2 = str.replaceAll("hello", "hi");
        String replace3 = str.replaceFirst("hello", "hi");
        
        return replace1.equals("hi hi hi") &&
               replace2.equals("hi hi hi") &&
               replace3.equals("hi hello hello");
    }
    
    private static boolean testStringTrim() {
        String str = "  hello world  ";
        
        return str.trim().equals("hello world") &&
               str.length() == 15 &&
               str.trim().length() == 11;
    }
    
    private static boolean testStringConcatenation() {
        String s1 = "hello";
        String s2 = "world";
        
        String concat1 = s1 + " " + s2;
        String concat2 = s1.concat(" ").concat(s2);
        String concat3 = String.join(" ", s1, s2);
        
        return concat1.equals("hello world") &&
               concat2.equals("hello world") &&
               concat3.equals("hello world");
    }
    
    private static boolean testStringEmpty() {
        String empty1 = "";
        String empty2 = null;
        String space = " ";
        
        return empty1.isEmpty() &&
               empty1.length() == 0 &&
               !space.isEmpty() &&
               space.length() == 1;
    }
    
    private static boolean testCaseConversion() {
        String str = "Hello World";
        
        return str.toLowerCase().equals("hello world") &&
               str.toUpperCase().equals("HELLO WORLD") &&
               !str.equals(str.toLowerCase());
    }
    
    private static boolean testStringPrefix() {
        String str = "hello world";
        
        return str.startsWith("hello") &&
               str.endsWith("world") &&
               !str.startsWith("world") &&
               !str.endsWith("hello");
    }
    
    private static boolean testStringConversion() {
        int num = 123;
        boolean flag = true;
        
        String s1 = String.valueOf(num);
        String s2 = Integer.toString(num);
        String s3 = String.valueOf(flag);
        
        return s1.equals("123") &&
               s2.equals("123") &&
               s3.equals("true");
    }
    
    private static boolean testStringBuilderChaining() {
        StringBuilder sb = new StringBuilder();
        String result = sb.append("Hello")
                         .append(" ")
                         .append("World")
                         .append("!")
                         .toString();
        
        return result.equals("Hello World!");
    }
    
    private static boolean testStringReverse() {
        String str = "hello";
        
        // StringBuilder 이용
        String reversed1 = new StringBuilder(str).reverse().toString();
        
        // 수동 구현
        char[] chars = str.toCharArray();
        int left = 0, right = chars.length - 1;
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        String reversed2 = new String(chars);
        
        return reversed1.equals("olleh") &&
               reversed2.equals("olleh");
    }
    
    private static boolean testPalindromeLogic() {
        String palindrome = "racecar";
        String notPalindrome = "hello";
        
        return isPalindrome(palindrome) && !isPalindrome(notPalindrome);
    }
    
    private static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    
    private static boolean testBasicRegex() {
        String text = "abc123def";
        
        return text.replaceAll("\\d+", "NUM").equals("abcNUMdef") &&
               text.replaceAll("[a-z]+", "ALPHA").equals("ALPHA123ALPHA") &&
               "123".matches("\\d+");
    }
    
    private static boolean testStringSort() {
        String str = "dcba";
        char[] chars = str.toCharArray();
        java.util.Arrays.sort(chars);
        
        return new String(chars).equals("abcd");
    }
    
    private static boolean testStringBufferVsBuilder() {
        // StringBuffer는 동기화됨 (Thread-safe)
        // StringBuilder는 동기화되지 않음 (더 빠름)
        
        StringBuffer buffer = new StringBuffer("test");
        StringBuilder builder = new StringBuilder("test");
        
        buffer.append("123");
        builder.append("123");
        
        return buffer.toString().equals("test123") &&
               builder.toString().equals("test123");
    }
}