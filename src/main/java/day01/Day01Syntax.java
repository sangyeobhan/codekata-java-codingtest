package day01;

/**
 * Day 1 - 자바 문자열 문법 집중 연습
 * 문자열 관련 자바 문법을 집중적으로 연습
 */
public class Day01Syntax {
    
    public static void main(String[] args) {
        System.out.println("=== Day 1 자바 문자열 문법 연습 ===");
        
        // 1. 문자열 선언 방법들
        assert testStringDeclaration() : "문제 1 실패: 문자열 선언 방법";
        System.out.println("✓ 문제 1: 문자열 선언 방법");
        
        // 2. 문자열 리터럴 vs new String
        assert testStringLiteral() : "문제 2 실패: 문자열 리터럴";
        System.out.println("✓ 문제 2: 문자열 리터럴");
        
        // 3. null vs empty 처리
        assert testNullVsEmpty() : "문제 3 실패: null vs empty";
        System.out.println("✓ 문제 3: null vs empty 처리");
        
        // 4. 문자열 인터닝 (String Pool)
        assert testStringInterning() : "문제 4 실패: 문자열 인터닝";
        System.out.println("✓ 문제 4: 문자열 인터닝");
        
        // 5. StringBuilder 초기화
        assert testStringBuilderInit() : "문제 5 실패: StringBuilder 초기화";
        System.out.println("✓ 문제 5: StringBuilder 초기화");
        
        // 6. 문자열 반복 생성
        assert testStringRepeat() : "문제 6 실패: 문자열 반복";
        System.out.println("✓ 문제 6: 문자열 반복 생성");
        
        // 7. 문자열 포매팅
        assert testStringFormatting() : "문제 7 실패: 문자열 포매팅";
        System.out.println("✓ 문제 7: 문자열 포매팅");
        
        // 8. char vs String 연산
        assert testCharVsString() : "문제 8 실패: char vs String";
        System.out.println("✓ 문제 8: char vs String 연산");
        
        // 9. 문자열 배열 초기화
        assert testStringArray() : "문제 9 실패: 문자열 배열";
        System.out.println("✓ 문제 9: 문자열 배열 초기화");
        
        // 10. StringBuilder capacity
        assert testStringBuilderCapacity() : "문제 10 실패: StringBuilder capacity";
        System.out.println("✓ 문제 10: StringBuilder capacity");
        
        // 11. 문자열 비교 연산자
        assert testStringComparisonOperators() : "문제 11 실패: 문자열 비교";
        System.out.println("✓ 문제 11: 문자열 비교 연산자");
        
        // 12. 문자열 불린 변환
        assert testStringToBoolean() : "문제 12 실패: 문자열-불린 변환";
        System.out.println("✓ 문제 12: 문자열-불린 변환");
        
        // 13. escape 문자 처리
        assert testEscapeCharacters() : "문제 13 실패: escape 문자";
        System.out.println("✓ 문제 13: escape 문자 처리");
        
        // 14. 문자열 삼항 연산자
        assert testStringTernary() : "문제 14 실패: 삼항 연산자";
        System.out.println("✓ 문제 14: 문자열 삼항 연산자");
        
        // 15. 문자열 switch문 (Java 7+)
        assert testStringSwitch() : "문제 15 실패: 문자열 switch";
        System.out.println("✓ 문제 15: 문자열 switch문");
        
        // 16. 문자열 텍스트 블록 (Java 13+)
        assert testTextBlocks() : "문제 16 실패: 텍스트 블록";
        System.out.println("✓ 문제 16: 문자열 텍스트 블록");
        
        // 17. StringBuilder vs StringBuffer 동기화
        assert testSynchronization() : "문제 17 실패: 동기화 차이";
        System.out.println("✓ 문제 17: StringBuilder vs StringBuffer 동기화");
        
        // 18. 문자열 예외 처리
        assert testStringExceptions() : "문제 18 실패: 문자열 예외";
        System.out.println("✓ 문제 18: 문자열 예외 처리");
        
        System.out.println("\\n🎉 모든 문자열 문법 테스트 통과! 🎉");
    }
    
    private static boolean testStringDeclaration() {
        // 다양한 문자열 선언 방법
        String s1 = "hello";
        String s2 = new String("hello");
        String s3 = String.valueOf("hello");
        char[] chars = {'h', 'e', 'l', 'l', 'o'};
        String s4 = new String(chars);
        
        return s1.equals(s2) && s2.equals(s3) && s3.equals(s4);
    }
    
    private static boolean testStringLiteral() {
        String s1 = "test";
        String s2 = "test";
        String s3 = new String("test");
        
        // 리터럴은 같은 객체, new String은 다른 객체
        return s1 == s2 && s1 != s3 && s1.equals(s3);
    }
    
    private static boolean testNullVsEmpty() {
        String nullStr = null;
        String emptyStr = "";
        String spaceStr = " ";
        
        return nullStr == null &&
               emptyStr.isEmpty() &&
               !spaceStr.isEmpty() &&
               emptyStr.length() == 0 &&
               spaceStr.length() == 1;
    }
    
    private static boolean testStringInterning() {
        String s1 = "hello";
        String s2 = new String("hello").intern();
        String s3 = "hell" + "o";
        
        return s1 == s2 && s2 == s3; // intern()으로 같은 객체가 됨
    }
    
    private static boolean testStringBuilderInit() {
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder(50); // 초기 capacity
        StringBuilder sb3 = new StringBuilder("hello");
        
        return sb1.capacity() >= 16 && // 기본 capacity
               sb2.capacity() >= 50 &&
               sb3.toString().equals("hello");
    }
    
    private static boolean testStringRepeat() {
        // Java 11+ String.repeat()
        String repeated = "abc".repeat(3);
        
        // 수동 구현
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append("abc");
        }
        
        return repeated.equals("abcabcabc") &&
               sb.toString().equals("abcabcabc");
    }
    
    private static boolean testStringFormatting() {
        String name = "Java";
        int version = 17;
        
        String formatted1 = String.format("Hello %s %d", name, version);
        String formatted2 = "Hello " + name + " " + version;
        
        return formatted1.equals("Hello Java 17") &&
               formatted2.equals("Hello Java 17");
    }
    
    private static boolean testCharVsString() {
        char c = 'A';
        String s = "A";
        
        String charToString = String.valueOf(c);
        String charToString2 = Character.toString(c);
        char stringToChar = s.charAt(0);
        
        return charToString.equals(s) &&
               charToString2.equals(s) &&
               stringToChar == c;
    }
    
    private static boolean testStringArray() {
        String[] arr1 = {"a", "b", "c"};
        String[] arr2 = new String[3];
        arr2[0] = "a";
        arr2[1] = "b";
        arr2[2] = "c";
        
        return arr1.length == 3 &&
               arr2.length == 3 &&
               arr1[0].equals(arr2[0]);
    }
    
    private static boolean testStringBuilderCapacity() {
        StringBuilder sb = new StringBuilder();
        int initialCapacity = sb.capacity();
        
        sb.append("a");
        int afterAppend = sb.capacity();
        
        return initialCapacity >= 16 && afterAppend >= initialCapacity;
    }
    
    private static boolean testStringComparisonOperators() {
        String s1 = "abc";
        String s2 = "abd";
        String s3 = "abc";
        
        return s1.compareTo(s2) < 0 &&  // "abc" < "abd"
               s1.compareTo(s3) == 0 && // "abc" == "abc"
               s2.compareTo(s1) > 0;    // "abd" > "abc"
    }
    
    private static boolean testStringToBoolean() {
        String trueStr = "true";
        String falseStr = "false";
        String randomStr = "random";
        
        return Boolean.parseBoolean(trueStr) == true &&
               Boolean.parseBoolean(falseStr) == false &&
               Boolean.parseBoolean(randomStr) == false; // true가 아니면 모두 false
    }
    
    private static boolean testEscapeCharacters() {
        String quote = "He said \"Hello\"";
        String newline = "Line1\\nLine2";
        String tab = "Col1\\tCol2";
        String backslash = "C:\\\\Users";
        
        return quote.contains("\"") &&
               newline.contains("\\n") &&
               tab.contains("\\t") &&
               backslash.contains("\\\\");
    }
    
    private static boolean testStringTernary() {
        String name = null;
        String result = name != null ? name : "Unknown";
        
        String name2 = "Java";
        String result2 = name2 != null ? name2 : "Unknown";
        
        return result.equals("Unknown") && result2.equals("Java");
    }
    
    private static boolean testStringSwitch() {
        String fruit = "apple";
        String color = getColorByFruit(fruit);
        
        return color.equals("red");
    }
    
    private static String getColorByFruit(String fruit) {
        switch (fruit) {
            case "apple":
                return "red";
            case "banana":
                return "yellow";
            case "grape":
                return "purple";
            default:
                return "unknown";
        }
    }
    
    private static boolean testTextBlocks() {
        // Java 13+ 텍스트 블록 (여기서는 시뮬레이션)
        String json = "{\"name\": \"Java\", \"version\": 17}";
        String multiline = "Line1\\nLine2\\nLine3";
        
        return json.contains("name") && multiline.contains("Line1");
    }
    
    private static boolean testSynchronization() {
        // StringBuffer는 synchronized, StringBuilder는 아님
        StringBuffer buffer = new StringBuffer();
        StringBuilder builder = new StringBuilder();
        
        // 실제로는 멀티스레드 환경에서 차이가 나지만, 
        // 단일 스레드에서는 동일하게 동작
        buffer.append("test");
        builder.append("test");
        
        return buffer.toString().equals("test") &&
               builder.toString().equals("test");
    }
    
    private static boolean testStringExceptions() {
        String str = "hello";
        boolean caughtException = false;
        
        try {
            char c = str.charAt(10); // IndexOutOfBoundsException
        } catch (StringIndexOutOfBoundsException e) {
            caughtException = true;
        }
        
        return caughtException;
    }
}