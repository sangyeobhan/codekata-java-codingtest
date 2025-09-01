package day06;

import java.util.*;

/**
 * Problem 2: Group Anagrams (⭐ 쉬움)
 * 
 * 문제: 문자열 배열이 주어졌을 때, 애너그램끼리 그룹화해서 반환하세요.
 * 
 * 애너그램: 같은 문자들을 재배열해서 만들 수 있는 단어
 * 예: "eat", "tea", "ate"는 모두 애너그램
 * 
 * 제약사항:
 * - 1 <= strs.length <= 10^4
 * - 0 <= strs[i].length <= 100
 * - strs[i]는 소문자 영문자로만 구성
 * 
 * 예시:
 * Input: strs = ["eat","tea","tan","ate","nat","bat"]
 * Output: [["bat"],["nat","tan"],["ate","eat","tea"]]
 */
public class Problem2 {
    
    /**
     * 정렬을 이용한 해결법 - O(n * k log k), k는 문자열 최대 길이
     * 핵심 아이디어: 애너그램들은 정렬했을 때 같은 문자열이 됨
     */
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();
        
        for (String str : strs) {
            // 문자열을 정렬해서 키로 사용
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sortedKey = new String(chars);
            
            // 같은 키를 가진 단어들을 그룹화
            groups.computeIfAbsent(sortedKey, k -> new ArrayList<>()).add(str);
        }
        
        return new ArrayList<>(groups.values());
    }
    
    /**
     * 문자 빈도 카운팅을 이용한 해결법 - O(n * k), 더 효율적
     * 핵심 아이디어: 애너그램들은 각 문자의 빈도가 동일함
     */
    public static List<List<String>> groupAnagramsByFrequency(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();
        
        for (String str : strs) {
            // 문자 빈도를 인코딩해서 키로 사용
            String frequencyKey = getFrequencyKey(str);
            groups.computeIfAbsent(frequencyKey, k -> new ArrayList<>()).add(str);
        }
        
        return new ArrayList<>(groups.values());
    }
    
    /**
     * 문자 빈도를 문자열로 인코딩
     */
    private static String getFrequencyKey(String str) {
        int[] count = new int[26]; // a-z 빈도 카운트
        
        for (char c : str.toCharArray()) {
            count[c - 'a']++;
        }
        
        // 빈도를 문자열로 변환 (예: "1a2b0c...")
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            sb.append(count[i]);
            sb.append((char)('a' + i));
        }
        
        return sb.toString();
    }
    
    /**
     * 소수를 이용한 해시 방법 (고급) - O(n * k)
     * 핵심 아이디어: 각 문자에 고유한 소수를 할당하고 곱셈 활용
     */
    public static List<List<String>> groupAnagramsByPrime(String[] strs) {
        // 각 문자에 대응하는 소수 (a=2, b=3, c=5, ...)
        int[] primes = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 
                       53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101};
        
        Map<Long, List<String>> groups = new HashMap<>();
        
        for (String str : strs) {
            long product = 1;
            for (char c : str.toCharArray()) {
                product *= primes[c - 'a'];
            }
            
            groups.computeIfAbsent(product, k -> new ArrayList<>()).add(str);
        }
        
        return new ArrayList<>(groups.values());
    }
    
    /**
     * 애너그램 검증 헬퍼 메소드
     */
    public static boolean isAnagram(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        
        Map<Character, Integer> charCount = new HashMap<>();
        
        // s1의 문자 빈도 카운트
        for (char c : s1.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }
        
        // s2의 문자 빈도 차감
        for (char c : s2.toCharArray()) {
            if (!charCount.containsKey(c)) {
                return false;
            }
            charCount.put(c, charCount.get(c) - 1);
            if (charCount.get(c) == 0) {
                charCount.remove(c);
            }
        }
        
        return charCount.isEmpty();
    }
    
    /**
     * 결과 출력 헬퍼 메소드
     */
    private static void printGroups(List<List<String>> groups, String method) {
        System.out.println(method + " 결과:");
        for (int i = 0; i < groups.size(); i++) {
            System.out.println("  그룹 " + (i + 1) + ": " + groups.get(i));
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        System.out.println("=== Group Anagrams 문제 테스트 ===");
        
        // 테스트 케이스 1
        String[] strs1 = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println("Test 1:");
        System.out.println("Input: " + Arrays.toString(strs1));
        
        List<List<String>> result1 = groupAnagrams(strs1);
        printGroups(result1, "정렬 방법");
        
        // 테스트 케이스 2: 빈 문자열 포함
        String[] strs2 = {"", ""};
        System.out.println("Test 2:");
        System.out.println("Input: " + Arrays.toString(strs2));
        
        List<List<String>> result2 = groupAnagrams(strs2);
        printGroups(result2, "빈 문자열 테스트");
        
        // 테스트 케이스 3: 단일 문자
        String[] strs3 = {"a"};
        System.out.println("Test 3:");
        System.out.println("Input: " + Arrays.toString(strs3));
        
        List<List<String>> result3 = groupAnagrams(strs3);
        printGroups(result3, "단일 문자 테스트");
        
        // 테스트 케이스 4: 복잡한 애너그램
        String[] strs4 = {"abc", "bca", "cab", "xyz", "zyx", "def"};
        System.out.println("Test 4:");
        System.out.println("Input: " + Arrays.toString(strs4));
        
        List<List<String>> result4 = groupAnagrams(strs4);
        printGroups(result4, "복잡한 애너그램");
        
        // 성능 비교 테스트
        System.out.println("=== 성능 비교 테스트 ===");
        String[] performanceTest = {"eat", "tea", "tan", "ate", "nat", "bat",
                                   "tab", "nta", "eta", "aet", "ant", "tba"};
        
        long startTime = System.nanoTime();
        List<List<String>> sortResult = groupAnagrams(performanceTest);
        long sortTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        List<List<String>> freqResult = groupAnagramsByFrequency(performanceTest);
        long freqTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        List<List<String>> primeResult = groupAnagramsByPrime(performanceTest);
        long primeTime = System.nanoTime() - startTime;
        
        System.out.println("정렬 방법: " + sortTime / 1000 + " μs");
        System.out.println("빈도 카운팅: " + freqTime / 1000 + " μs");
        System.out.println("소수 곱셈: " + primeTime / 1000 + " μs");
        
        // 애너그램 검증 테스트
        System.out.println("\\n=== 애너그램 검증 테스트 ===");
        String[][] testPairs = {
            {"listen", "silent"},
            {"elbow", "below"},
            {"study", "dusty"},
            {"hello", "world"},
            {"abc", "def"}
        };
        
        for (String[] pair : testPairs) {
            boolean isAnag = isAnagram(pair[0], pair[1]);
            System.out.println("\"" + pair[0] + "\"과 \"" + pair[1] + "\"는 " + 
                             (isAnag ? "애너그램입니다" : "애너그램이 아닙니다"));
        }
        
        // 실제 검증
        System.out.println("\\n=== 결과 검증 ===");
        for (List<String> group : result1) {
            if (group.size() > 1) {
                System.out.print("그룹 " + group + " 검증: ");
                boolean allAnagrams = true;
                for (int i = 0; i < group.size() - 1; i++) {
                    if (!isAnagram(group.get(i), group.get(i + 1))) {
                        allAnagrams = false;
                        break;
                    }
                }
                System.out.println(allAnagrams ? "✅ 올바른 그룹" : "❌ 잘못된 그룹");
            }
        }
        
        System.out.println("\\n✅ Group Anagrams 문제 해결 완료!");
        System.out.println("📚 학습 포인트:");
        System.out.println("  - HashMap을 활용한 그룹화 패턴");
        System.out.println("  - 정렬을 이용한 키 생성");
        System.out.println("  - 문자 빈도 카운팅 최적화");
        System.out.println("  - computeIfAbsent 패턴 활용");
    }
}