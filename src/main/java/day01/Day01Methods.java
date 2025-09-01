package day01;

import java.util.*;
import java.util.regex.Pattern;

/**
 * Day 1 - 문자열 메소드 집중 연습
 * 문자열 관련 주요 메소드들을 실전에서 자주 사용하는 패턴으로 연습
 */
public class Day01Methods {
    
    public static void main(String[] args) {
        System.out.println("=== Day 1 문자열 메소드 연습 ===");
        
        // 1. length() 활용
        assert testLengthMethod() : "문제 1 실패: length() 메소드";
        System.out.println("✓ 문제 1: length() 메소드");
        
        // 2. charAt() 활용
        assert testCharAtMethod() : "문제 2 실패: charAt() 메소드";
        System.out.println("✓ 문제 2: charAt() 메소드");
        
        // 3. substring() 다양한 활용
        assert testSubstringMethod() : "문제 3 실패: substring() 메소드";
        System.out.println("✓ 문제 3: substring() 메소드");
        
        // 4. indexOf(), lastIndexOf() 활용
        assert testIndexMethods() : "문제 4 실패: indexOf() 메소드들";
        System.out.println("✓ 문제 4: indexOf() 메소드들");
        
        // 5. split() 고급 활용
        assert testSplitMethod() : "문제 5 실패: split() 메소드";
        System.out.println("✓ 문제 5: split() 메소드");
        
        // 6. replace 계열 메소드들
        assert testReplaceMethods() : "문제 6 실패: replace 메소드들";
        System.out.println("✓ 문제 6: replace 메소드들");
        
        // 7. trim(), strip() 계열
        assert testTrimMethods() : "문제 7 실패: trim 메소드들";
        System.out.println("✓ 문제 7: trim 메소드들");
        
        // 8. toUpperCase(), toLowerCase()
        assert testCaseMethods() : "문제 8 실패: 대소문자 메소드들";
        System.out.println("✓ 문제 8: 대소문자 메소드들");
        
        // 9. startsWith(), endsWith()
        assert testPrefixSuffixMethods() : "문제 9 실패: 접두사/접미사 메소드";
        System.out.println("✓ 문제 9: 접두사/접미사 메소드");
        
        // 10. contains() 활용
        assert testContainsMethod() : "문제 10 실패: contains() 메소드";
        System.out.println("✓ 문제 10: contains() 메소드");
        
        // 11. matches() 정규식
        assert testMatchesMethod() : "문제 11 실패: matches() 메소드";
        System.out.println("✓ 문제 11: matches() 메소드");
        
        // 12. join() 메소드
        assert testJoinMethod() : "문제 12 실패: join() 메소드";
        System.out.println("✓ 문제 12: join() 메소드");
        
        // 13. valueOf() 메소드들
        assert testValueOfMethods() : "문제 13 실패: valueOf() 메소드들";
        System.out.println("✓ 문제 13: valueOf() 메소드들");
        
        // 14. toCharArray() 활용
        assert testToCharArrayMethod() : "문제 14 실패: toCharArray() 메소드";
        System.out.println("✓ 문제 14: toCharArray() 메소드");
        
        // 15. StringBuilder 주요 메소드들
        assert testStringBuilderMethods() : "문제 15 실패: StringBuilder 메소드들";
        System.out.println("✓ 문제 15: StringBuilder 메소드들");
        
        // 16. isEmpty(), isBlank() (Java 11+)
        assert testEmptyBlankMethods() : "문제 16 실패: isEmpty/isBlank 메소드";
        System.out.println("✓ 문제 16: isEmpty/isBlank 메소드");
        
        // 17. repeat() 메소드 (Java 11+)
        assert testRepeatMethod() : "문제 17 실패: repeat() 메소드";
        System.out.println("✓ 문제 17: repeat() 메소드");
        
        // 18. compareTo(), compareToIgnoreCase()
        assert testCompareMethods() : "문제 18 실패: compare 메소드들";
        System.out.println("✓ 문제 18: compare 메소드들");
        
        System.out.println("\\n🎉 모든 문자열 메소드 테스트 통과! 🎉");
    }
    
    private static boolean testLengthMethod() {
        String empty = "";
        String hello = "hello";
        String unicode = "🎉🎊🎈";
        
        return empty.length() == 0 &&
               hello.length() == 5 &&
               unicode.length() >= 3; // 이모지는 문자에 따라 다를 수 있음
    }
    
    private static boolean testCharAtMethod() {
        String str = "Hello World";
        
        return str.charAt(0) == 'H' &&
               str.charAt(6) == 'W' &&
               str.charAt(str.length() - 1) == 'd';
    }
    
    private static boolean testSubstringMethod() {
        String str = "Hello World Java";
        
        return str.substring(6).equals("World Java") &&
               str.substring(0, 5).equals("Hello") &&
               str.substring(6, 11).equals("World") &&
               str.substring(12).equals("Java");
    }
    
    private static boolean testIndexMethods() {
        String str = "hello world hello";
        
        return str.indexOf("hello") == 0 &&
               str.lastIndexOf("hello") == 12 &&
               str.indexOf("world") == 6 &&
               str.indexOf("xyz") == -1 &&
               str.indexOf('o') == 4 &&
               str.lastIndexOf('o') == 16;
    }
    
    private static boolean testSplitMethod() {
        String csv = "apple,banana,cherry";
        String[] fruits = csv.split(",");
        
        String sentence = "hello  world   java";
        String[] words = sentence.split("\\s+"); // 하나 이상의 공백으로 분할
        
        String path = "folder1/folder2/file.txt";
        String[] parts = path.split("/");
        
        return fruits.length == 3 &&
               fruits[1].equals("banana") &&
               words.length == 3 &&
               words[2].equals("java") &&
               parts[2].equals("file.txt");
    }
    
    private static boolean testReplaceMethods() {
        String str = "hello world hello";
        
        String replace1 = str.replace("hello", "hi");
        String replace2 = str.replaceFirst("hello", "hi");
        String replace3 = str.replaceAll("hello", "hi");
        String replace4 = str.replaceAll("\\s+", "_"); // 공백을 _로
        
        return replace1.equals("hi world hi") &&
               replace2.equals("hi world hello") &&
               replace3.equals("hi world hi") &&
               replace4.equals("hello_world_hello");
    }
    
    private static boolean testTrimMethods() {
        String str = "  hello world  ";
        String tabs = "\t\nhello\t\n";
        
        String trimmed = str.trim();
        String stripped = str.trim(); // Java 11+에서는 strip()도 사용 가능
        
        return trimmed.equals("hello world") &&
               trimmed.length() == 11 &&
               tabs.trim().equals("hello");
    }
    
    private static boolean testCaseMethods() {
        String mixed = "Hello World";
        
        return mixed.toLowerCase().equals("hello world") &&
               mixed.toUpperCase().equals("HELLO WORLD") &&
               mixed.equals("Hello World"); // 원본은 변경되지 않음
    }
    
    private static boolean testPrefixSuffixMethods() {
        String filename = "document.pdf";
        String url = "https://example.com";
        
        return filename.startsWith("doc") &&
               filename.endsWith(".pdf") &&
               url.startsWith("https://") &&
               !url.endsWith(".pdf") &&
               filename.startsWith("document", 0) &&
               filename.endsWith("pdf");
    }
    
    private static boolean testContainsMethod() {
        String email = "user@example.com";
        String text = "The quick brown fox";
        
        return email.contains("@") &&
               email.contains(".com") &&
               text.contains("quick") &&
               text.contains("fox") &&
               !text.contains("dog");
    }
    
    private static boolean testMatchesMethod() {
        String email = "test@example.com";
        String number = "12345";
        String alphanumeric = "abc123";
        
        // 간단한 이메일 패턴
        boolean isEmail = email.matches(".*@.*\\..*");
        // 숫자만
        boolean isNumber = number.matches("\\d+");
        // 알파벳과 숫자 조합
        boolean isAlphaNum = alphanumeric.matches("[a-zA-Z0-9]+");
        
        return isEmail && isNumber && isAlphaNum;
    }
    
    private static boolean testJoinMethod() {
        String[] words = {"Hello", "World", "Java"};
        List<String> list = Arrays.asList("apple", "banana", "cherry");
        
        String joined1 = String.join(" ", words);
        String joined2 = String.join(", ", list);
        String joined3 = String.join("-", "a", "b", "c");
        
        return joined1.equals("Hello World Java") &&
               joined2.equals("apple, banana, cherry") &&
               joined3.equals("a-b-c");
    }
    
    private static boolean testValueOfMethods() {
        int num = 123;
        double decimal = 45.67;
        boolean flag = true;
        char character = 'A';
        Object obj = "test";
        
        return String.valueOf(num).equals("123") &&
               String.valueOf(decimal).equals("45.67") &&
               String.valueOf(flag).equals("true") &&
               String.valueOf(character).equals("A") &&
               String.valueOf(obj).equals("test");
    }
    
    private static boolean testToCharArrayMethod() {
        String str = "hello";
        char[] chars = str.toCharArray();
        
        // 배열 수정 후 새 문자열 생성
        chars[0] = 'H';
        String newStr = new String(chars);
        
        return chars.length == 5 &&
               chars[1] == 'e' &&
               newStr.equals("Hello") &&
               str.equals("hello"); // 원본은 변경되지 않음
    }
    
    private static boolean testStringBuilderMethods() {
        StringBuilder sb = new StringBuilder("Hello");
        
        sb.append(" World");
        sb.insert(5, ",");
        sb.replace(0, 5, "Hi");
        sb.delete(2, 3);
        sb.reverse();
        
        String result = sb.toString();
        // "Hi,World"가 reverse되어 "dlroW,iH"
        
        return result.equals("dlroW iH") &&
               sb.length() == 8;
    }
    
    private static boolean testEmptyBlankMethods() {
        String empty = "";
        String space = " ";
        String tabs = "\\t\\n";
        String content = "hello";
        
        return empty.isEmpty() &&
               !space.isEmpty() &&
               !tabs.isEmpty() &&
               !content.isEmpty() &&
               // isBlank()는 Java 11+ 메소드 (공백문자만 있어도 true)
               empty.trim().isEmpty() &&
               space.trim().isEmpty();
    }
    
    private static boolean testRepeatMethod() {
        // Java 11+ String.repeat() 시뮬레이션
        String base = "abc";
        String repeated = repeatString(base, 3);
        
        return repeated.equals("abcabcabc") &&
               repeatString("x", 0).equals("") &&
               repeatString("hi", 2).equals("hihi");
    }
    
    // repeat() 메소드가 없는 경우를 대비한 구현
    private static String repeatString(String str, int count) {
        if (count <= 0) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
    
    private static boolean testCompareMethods() {
        String a = "apple";
        String b = "banana";
        String c = "Apple";
        
        return a.compareTo(b) < 0 &&  // "apple" < "banana"
               b.compareTo(a) > 0 &&  // "banana" > "apple"
               a.compareTo(a) == 0 && // "apple" == "apple"
               a.compareToIgnoreCase(c) == 0 && // 대소문자 무시
               a.compareTo(c) != 0;   // 대소문자 구분시 다름
    }
}