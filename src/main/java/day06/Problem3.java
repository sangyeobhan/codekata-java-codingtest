package day06;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Problem 3: Character Frequency Count (⭐ 쉬움)
 * 
 * 문제: 문자열이 주어졌을 때, 각 문자의 빈도를 계산하고 
 *      다양한 방식으로 분석하는 문제들을 해결하세요.
 * 
 * 하위 문제들:
 * 1. 기본 문자 빈도 계산
 * 2. 가장 빈번한 문자 찾기
 * 3. 빈도 기준 정렬
 * 4. 특정 빈도를 가진 문자들 찾기
 * 5. 문자 빈도 기반 문제들
 * 
 * 제약사항:
 * - 대소문자 구분
 * - 공백 및 특수문자 포함
 * - 유니코드 문자 지원
 */
public class Problem3 {
    
    /**
     * 1. 기본 문자 빈도 계산 - HashMap 사용
     */
    public static Map<Character, Integer> getCharacterFrequency(String text) {
        Map<Character, Integer> frequency = new HashMap<>();
        
        for (char c : text.toCharArray()) {
            frequency.put(c, frequency.getOrDefault(c, 0) + 1);
        }
        
        return frequency;
    }
    
    /**
     * 2. merge를 사용한 빈도 계산 (더 간결함)
     */
    public static Map<Character, Integer> getCharacterFrequencyMerge(String text) {
        Map<Character, Integer> frequency = new HashMap<>();
        
        for (char c : text.toCharArray()) {
            frequency.merge(c, 1, Integer::sum);
        }
        
        return frequency;
    }
    
    /**
     * 3. 가장 빈번한 문자 찾기
     */
    public static char getMostFrequentChar(String text) {
        Map<Character, Integer> frequency = getCharacterFrequency(text);
        
        return frequency.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse('\0');
    }
    
    /**
     * 4. 가장 빈번한 K개 문자 찾기
     */
    public static List<Character> getTopKFrequentChars(String text, int k) {
        Map<Character, Integer> frequency = getCharacterFrequency(text);
        
        return frequency.entrySet().stream()
                .sorted(Map.Entry.<Character, Integer>comparingByValue().reversed())
                .limit(k)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
    
    /**
     * 5. 빈도별로 문자들을 그룹화
     */
    public static Map<Integer, List<Character>> groupByFrequency(String text) {
        Map<Character, Integer> frequency = getCharacterFrequency(text);
        
        return frequency.entrySet().stream()
                .collect(Collectors.groupingBy(
                    Map.Entry::getValue,
                    Collectors.mapping(Map.Entry::getKey, Collectors.toList())
                ));
    }
    
    /**
     * 6. 특정 빈도를 가진 문자들 찾기
     */
    public static List<Character> getCharsWithFrequency(String text, int targetFreq) {
        Map<Character, Integer> frequency = getCharacterFrequency(text);
        
        return frequency.entrySet().stream()
                .filter(entry -> entry.getValue() == targetFreq)
                .map(Map.Entry::getKey)
                .sorted()
                .collect(Collectors.toList());
    }
    
    /**
     * 7. 알파벳만 빈도 계산 (대소문자 구분 없음)
     */
    public static Map<Character, Integer> getAlphabetFrequency(String text) {
        Map<Character, Integer> frequency = new HashMap<>();
        
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char lowerCase = Character.toLowerCase(c);
                frequency.put(lowerCase, frequency.getOrDefault(lowerCase, 0) + 1);
            }
        }
        
        return frequency;
    }
    
    /**
     * 8. 빈도 기반 문자열 압축 (간단한 런길이 인코딩)
     */
    public static String compressString(String text) {
        if (text.isEmpty()) return text;
        
        StringBuilder compressed = new StringBuilder();
        char currentChar = text.charAt(0);
        int count = 1;
        
        for (int i = 1; i < text.length(); i++) {
            if (text.charAt(i) == currentChar) {
                count++;
            } else {
                compressed.append(currentChar);
                if (count > 1) {
                    compressed.append(count);
                }
                currentChar = text.charAt(i);
                count = 1;
            }
        }
        
        // 마지막 문자 처리
        compressed.append(currentChar);
        if (count > 1) {
            compressed.append(count);
        }
        
        return compressed.toString();
    }
    
    /**
     * 9. 애너그램 여부 확인 (빈도 기반)
     */
    public static boolean areAnagrams(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        
        Map<Character, Integer> freq1 = getCharacterFrequency(s1.toLowerCase());
        Map<Character, Integer> freq2 = getCharacterFrequency(s2.toLowerCase());
        
        return freq1.equals(freq2);
    }
    
    /**
     * 10. 중복 문자가 없는 가장 긴 부분 문자열 길이
     */
    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> charIndexMap = new HashMap<>();
        int maxLength = 0;
        int start = 0;
        
        for (int end = 0; end < s.length(); end++) {
            char currentChar = s.charAt(end);
            
            if (charIndexMap.containsKey(currentChar) && 
                charIndexMap.get(currentChar) >= start) {
                start = charIndexMap.get(currentChar) + 1;
            }
            
            charIndexMap.put(currentChar, end);
            maxLength = Math.max(maxLength, end - start + 1);
        }
        
        return maxLength;
    }
    
    /**
     * 출력 헬퍼 메소드들
     */
    private static void printFrequencyMap(Map<Character, Integer> frequency, String title) {
        System.out.println(title + ":");
        frequency.entrySet().stream()
            .sorted(Map.Entry.<Character, Integer>comparingByValue().reversed()
                    .thenComparing(Map.Entry::getKey))
            .forEach(entry -> {
                char c = entry.getKey();
                String charDisplay = (c == ' ') ? "공백" : 
                                   (c == '\n') ? "개행" :
                                   (c == '\t') ? "탭" : String.valueOf(c);
                System.out.println("  '" + charDisplay + "' -> " + entry.getValue());
            });
        System.out.println();
    }
    
    public static void main(String[] args) {
        System.out.println("=== Character Frequency Count 문제 테스트 ===");
        
        // 테스트 케이스 1: 기본 빈도 계산
        String text1 = "Hello World!";
        System.out.println("Test 1: 기본 빈도 계산");
        System.out.println("Input: \"" + text1 + "\"");
        
        Map<Character, Integer> freq1 = getCharacterFrequency(text1);
        printFrequencyMap(freq1, "문자 빈도");
        
        Map<Character, Integer> freqMerge = getCharacterFrequencyMerge(text1);
        System.out.println("merge 방법 결과 동일한가? " + freq1.equals(freqMerge));
        System.out.println();
        
        // 테스트 케이스 2: 가장 빈번한 문자
        String text2 = "programming";
        System.out.println("Test 2: 가장 빈번한 문자 찾기");
        System.out.println("Input: \"" + text2 + "\"");
        
        char mostFrequent = getMostFrequentChar(text2);
        System.out.println("가장 빈번한 문자: '" + mostFrequent + "'");
        
        List<Character> top3 = getTopKFrequentChars(text2, 3);
        System.out.println("Top 3 빈번한 문자: " + top3);
        System.out.println();
        
        // 테스트 케이스 3: 빈도별 그룹화
        String text3 = "aabbcc";
        System.out.println("Test 3: 빈도별 그룹화");
        System.out.println("Input: \"" + text3 + "\"");
        
        Map<Integer, List<Character>> groups = groupByFrequency(text3);
        groups.entrySet().stream()
            .sorted(Map.Entry.<Integer, List<Character>>comparingByKey().reversed())
            .forEach(entry -> 
                System.out.println("  빈도 " + entry.getKey() + ": " + entry.getValue())
            );
        System.out.println();
        
        // 테스트 케이스 4: 특정 빈도 문자 찾기
        String text4 = "abcabcabc";
        System.out.println("Test 4: 특정 빈도 문자 찾기");
        System.out.println("Input: \"" + text4 + "\"");
        
        List<Character> freq3Chars = getCharsWithFrequency(text4, 3);
        System.out.println("빈도 3인 문자들: " + freq3Chars);
        System.out.println();
        
        // 테스트 케이스 5: 알파벳만 빈도 계산
        String text5 = "Hello, World! 123";
        System.out.println("Test 5: 알파벳만 빈도 계산");
        System.out.println("Input: \"" + text5 + "\"");
        
        Map<Character, Integer> alphabetFreq = getAlphabetFrequency(text5);
        printFrequencyMap(alphabetFreq, "알파벳 빈도 (대소문자 구분 없음)");
        
        // 테스트 케이스 6: 문자열 압축
        String text6 = "aabcccccaaa";
        System.out.println("Test 6: 문자열 압축");
        System.out.println("Input: \"" + text6 + "\"");
        
        String compressed = compressString(text6);
        System.out.println("압축 결과: \"" + compressed + "\"");
        System.out.println("압축률: " + text6.length() + " -> " + compressed.length() + 
                          " (" + (100 - compressed.length() * 100 / text6.length()) + "% 감소)");
        System.out.println();
        
        // 테스트 케이스 7: 애너그램 검사
        System.out.println("Test 7: 애너그램 검사");
        String[][] anagramPairs = {
            {"listen", "silent"},
            {"elbow", "below"},
            {"hello", "world"},
            {"A gentleman", "Elegant man"}
        };
        
        for (String[] pair : anagramPairs) {
            boolean isAnagram = areAnagrams(pair[0], pair[1]);
            System.out.println("\"" + pair[0] + "\" ↔ \"" + pair[1] + "\": " + 
                             (isAnagram ? "애너그램 ✅" : "애너그램 아님 ❌"));
        }
        System.out.println();
        
        // 테스트 케이스 8: 가장 긴 중복 없는 부분 문자열
        String[] substringTests = {"abcabcbb", "bbbbb", "pwwkew", ""};
        System.out.println("Test 8: 가장 긴 중복 없는 부분 문자열");
        
        for (String test : substringTests) {
            int length = lengthOfLongestSubstring(test);
            System.out.println("\"" + test + "\" -> " + length);
        }
        System.out.println();
        
        // 성능 테스트
        System.out.println("=== 성능 테스트 ===");
        StringBuilder largeText = new StringBuilder();
        Random random = new Random(42);
        for (int i = 0; i < 100000; i++) {
            largeText.append((char)('a' + random.nextInt(26)));
        }
        
        long startTime = System.nanoTime();
        Map<Character, Integer> largeFreq1 = getCharacterFrequency(largeText.toString());
        long time1 = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        Map<Character, Integer> largeFreq2 = getCharacterFrequencyMerge(largeText.toString());
        long time2 = System.nanoTime() - startTime;
        
        System.out.println("대용량 텍스트 (100,000자) 빈도 계산:");
        System.out.println("getOrDefault 방법: " + time1 / 1000000 + " ms");
        System.out.println("merge 방법: " + time2 / 1000000 + " ms");
        System.out.println("결과 동일: " + largeFreq1.equals(largeFreq2));
        
        System.out.println("\\n✅ Character Frequency Count 문제 해결 완료!");
        System.out.println("📚 학습 포인트:");
        System.out.println("  - HashMap을 활용한 빈도 계산 패턴");
        System.out.println("  - getOrDefault vs merge 방법 비교");
        System.out.println("  - Stream API를 활용한 데이터 처리");
        System.out.println("  - 빈도 기반 문제 해결 전략");
        System.out.println("  - 슬라이딩 윈도우 + 해시맵 조합");
    }
}