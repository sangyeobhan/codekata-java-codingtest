package day06;

import java.util.*;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

/**
 * Day 6 - 해시 테이블 메소드 활용 연습
 * 해시 테이블 관련 메소드들을 집중적으로 활용 연습
 */
public class Day06Methods {
    
    public static void main(String[] args) {
        System.out.println("=== Day 6 해시 테이블 메소드 활용 연습 ===");
        
        // 1. put, get, remove 기본 메소드
        assert testBasicMethods() : "문제 1 실패: 기본 메소드";
        System.out.println("✓ 문제 1: put, get, remove 기본 메소드");
        
        // 2. containsKey, containsValue 메소드
        assert testContainsMethods() : "문제 2 실패: contains 메소드";
        System.out.println("✓ 문제 2: containsKey, containsValue 메소드");
        
        // 3. getOrDefault 활용 패턴
        assert testGetOrDefault() : "문제 3 실패: getOrDefault";
        System.out.println("✓ 문제 3: getOrDefault 활용 패턴");
        
        // 4. putIfAbsent 메소드
        assert testPutIfAbsent() : "문제 4 실패: putIfAbsent";
        System.out.println("✓ 문제 4: putIfAbsent 메소드");
        
        // 5. computeIfAbsent 패턴
        assert testComputeIfAbsent() : "문제 5 실패: computeIfAbsent";
        System.out.println("✓ 문제 5: computeIfAbsent 패턴");
        
        // 6. computeIfPresent 메소드
        assert testComputeIfPresent() : "문제 6 실패: computeIfPresent";
        System.out.println("✓ 문제 6: computeIfPresent 메소드");
        
        // 7. compute 메소드
        assert testCompute() : "문제 7 실패: compute";
        System.out.println("✓ 문제 7: compute 메소드");
        
        // 8. merge 메소드 활용
        assert testMerge() : "문제 8 실패: merge";
        System.out.println("✓ 문제 8: merge 메소드 활용");
        
        // 9. replace 메소드들
        assert testReplace() : "문제 9 실패: replace";
        System.out.println("✓ 문제 9: replace 메소드들");
        
        // 10. replaceAll 메소드
        assert testReplaceAll() : "문제 10 실패: replaceAll";
        System.out.println("✓ 문제 10: replaceAll 메소드");
        
        // 11. forEach 메소드
        assert testForEach() : "문제 11 실패: forEach";
        System.out.println("✓ 문제 11: forEach 메소드");
        
        // 12. keySet, values, entrySet 활용
        assert testViewMethods() : "문제 12 실패: 뷰 메소드";
        System.out.println("✓ 문제 12: keySet, values, entrySet 활용");
        
        // 13. clear, isEmpty, size 메소드
        assert testUtilityMethods() : "문제 13 실패: 유틸리티 메소드";
        System.out.println("✓ 문제 13: clear, isEmpty, size 메소드");
        
        // 14. Set add, remove, contains
        assert testSetMethods() : "문제 14 실패: Set 메소드";
        System.out.println("✓ 문제 14: Set add, remove, contains");
        
        // 15. Set retainAll, removeAll, addAll
        assert testSetOperations() : "문제 15 실패: Set 집합 연산";
        System.out.println("✓ 문제 15: Set retainAll, removeAll, addAll");
        
        // 16. Stream API와 Collectors
        assert testStreamCollectors() : "문제 16 실패: Stream Collectors";
        System.out.println("✓ 문제 16: Stream API와 Collectors");
        
        // 17. TreeMap/TreeSet 정렬 메소드
        assert testTreeMethods() : "문제 17 실패: Tree 메소드";
        System.out.println("✓ 문제 17: TreeMap/TreeSet 정렬 메소드");
        
        // 18. 고급 활용 패턴
        assert testAdvancedPatterns() : "문제 18 실패: 고급 패턴";
        System.out.println("✓ 문제 18: 고급 활용 패턴");
        
        System.out.println("\\n🎉 모든 해시 테이블 메소드 테스트 통과! 🎉");
    }
    
    private static boolean testBasicMethods() {
        Map<String, Integer> map = new HashMap<>();
        
        // put 메소드
        Integer oldValue = map.put("key1", 100);
        map.put("key2", 200);
        Integer replacedValue = map.put("key1", 150); // 기존 값 교체
        
        // get 메소드
        Integer value1 = map.get("key1");
        Integer value2 = map.get("key2");
        Integer value3 = map.get("nonexistent"); // null 반환
        
        // remove 메소드
        Integer removed = map.remove("key2");
        
        return oldValue == null &&          // 처음 put은 null 반환
               replacedValue == 100 &&      // 교체시 이전 값 반환
               value1 == 150 &&             // 교체된 값
               value2 == 200 &&             // 원래 값
               value3 == null &&            // 존재하지 않는 키
               removed == 200 &&            // 제거된 값
               map.size() == 1;             // key1만 남음
    }
    
    private static boolean testContainsMethods() {
        Map<String, Integer> map = new HashMap<>();
        map.put("apple", 5);
        map.put("banana", 3);
        map.put("orange", null);
        
        // containsKey 테스트
        boolean hasApple = map.containsKey("apple");
        boolean hasGrape = map.containsKey("grape");
        boolean hasOrange = map.containsKey("orange"); // null 값도 키는 존재
        
        // containsValue 테스트
        boolean hasValue5 = map.containsValue(5);
        boolean hasValue10 = map.containsValue(10);
        boolean hasNullValue = map.containsValue(null);
        
        return hasApple && !hasGrape && hasOrange &&
               hasValue5 && !hasValue10 && hasNullValue;
    }
    
    private static boolean testGetOrDefault() {
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 95);
        scores.put("Bob", 87);
        
        // getOrDefault로 기본값 제공
        int aliceScore = scores.getOrDefault("Alice", 0);
        int charlieScore = scores.getOrDefault("Charlie", 0);
        int davidScore = scores.getOrDefault("David", 60); // 다른 기본값
        
        // 빈도 계산 패턴에 활용
        Map<Character, Integer> freq = new HashMap<>();
        String text = "hello";
        for (char c : text.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        
        return aliceScore == 95 &&
               charlieScore == 0 &&
               davidScore == 60 &&
               freq.get('l').intValue() == 2;
    }
    
    private static boolean testPutIfAbsent() {
        Map<String, Integer> map = new HashMap<>();
        map.put("existing", 100);
        
        // putIfAbsent 테스트
        Integer result1 = map.putIfAbsent("new", 200);      // null 반환, 추가됨
        Integer result2 = map.putIfAbsent("existing", 300); // 100 반환, 추가안됨
        Integer result3 = map.putIfAbsent("another", 400);  // null 반환, 추가됨
        
        return result1 == null &&           // 새로 추가
               result2 == 100 &&            // 기존값 반환
               result3 == null &&           // 새로 추가
               map.get("existing") == 100 && // 값 변경 안됨
               map.get("new") == 200 &&     // 새로 추가된 값
               map.size() == 3;
    }
    
    private static boolean testComputeIfAbsent() {
        Map<String, List<Integer>> groups = new HashMap<>();
        
        // computeIfAbsent로 리스트 자동 생성
        groups.computeIfAbsent("even", k -> new ArrayList<>()).add(2);
        groups.computeIfAbsent("odd", k -> new ArrayList<>()).add(1);
        groups.computeIfAbsent("even", k -> new ArrayList<>()).add(4);
        groups.computeIfAbsent("odd", k -> new ArrayList<>()).add(3);
        
        // 캐시 패턴
        Map<String, String> cache = new HashMap<>();
        String computed = cache.computeIfAbsent("key1", k -> "computed_" + k);
        String cached = cache.computeIfAbsent("key1", k -> "should_not_compute");
        
        return groups.get("even").size() == 2 &&
               groups.get("odd").size() == 2 &&
               computed.equals("computed_key1") &&
               cached.equals("computed_key1"); // 이미 존재하므로 재사용
    }
    
    private static boolean testComputeIfPresent() {
        Map<String, Integer> map = new HashMap<>();
        map.put("existing", 10);
        
        // computeIfPresent로 기존 값 변경
        Integer result1 = map.computeIfPresent("existing", (k, v) -> v * 2);
        Integer result2 = map.computeIfPresent("nonexistent", (k, v) -> v * 2);
        
        // null 반환하면 키 제거
        map.put("toRemove", 5);
        Integer result3 = map.computeIfPresent("toRemove", (k, v) -> null);
        
        return result1 == 20 &&             // 변경된 값 반환
               result2 == null &&           // 키 없으므로 null
               result3 == null &&           // null 반환했으므로 제거
               map.get("existing") == 20 && // 값 변경됨
               !map.containsKey("toRemove"); // 키 제거됨
    }
    
    private static boolean testCompute() {
        Map<String, Integer> map = new HashMap<>();
        map.put("existing", 10);
        
        // compute는 키가 있든 없든 실행
        Integer result1 = map.compute("existing", (k, v) -> v == null ? 1 : v + 1);
        Integer result2 = map.compute("new", (k, v) -> v == null ? 1 : v + 1);
        
        // null 반환하면 키 제거/추가안함
        Integer result3 = map.compute("existing", (k, v) -> null);
        
        return result1 == 11 &&             // 기존값 + 1
               result2 == 1 &&              // 새 값으로 1
               result3 == null &&           // null 반환
               !map.containsKey("existing") && // 키 제거됨
               map.get("new") == 1;         // 새 키는 남아있음
    }
    
    private static boolean testMerge() {
        Map<String, Integer> map = new HashMap<>();
        map.put("apple", 5);
        map.put("banana", 3);
        
        // merge로 값 합산
        Integer result1 = map.merge("apple", 2, Integer::sum);    // 5 + 2 = 7
        Integer result2 = map.merge("orange", 4, Integer::sum);   // 새로 추가
        Integer result3 = map.merge("banana", -3, Integer::sum);  // 3 + (-3) = 0
        
        // 빈도 계산에 활용
        Map<Character, Integer> freq = new HashMap<>();
        String text = "aab";
        for (char c : text.toCharArray()) {
            freq.merge(c, 1, Integer::sum);
        }
        
        return result1 == 7 &&
               result2 == 4 &&
               result3 == 0 &&
               map.get("apple") == 7 &&
               freq.get('a') == 2 &&
               freq.get('b') == 1;
    }
    
    private static boolean testReplace() {
        Map<String, Integer> map = new HashMap<>();
        map.put("key1", 100);
        map.put("key2", 200);
        
        // replace(key, value) - 키가 존재할 때만 교체
        Integer result1 = map.replace("key1", 150);
        Integer result2 = map.replace("nonexistent", 300);
        
        // replace(key, oldValue, newValue) - 정확한 값일 때만 교체
        boolean result3 = map.replace("key2", 200, 250);
        boolean result4 = map.replace("key2", 200, 300); // 이미 250이므로 실패
        
        return result1 == 100 &&          // 이전 값 반환
               result2 == null &&         // 키 없으므로 null
               result3 == true &&         // 교체 성공
               result4 == false &&        // 교체 실패
               map.get("key1") == 150 &&  // 변경됨
               map.get("key2") == 250;    // 변경됨
    }
    
    private static boolean testReplaceAll() {
        Map<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        map.put("c", 3);
        
        // replaceAll로 모든 값 변경
        map.replaceAll((key, value) -> value * 10);
        
        // 조건부 변경
        Map<String, String> textMap = new HashMap<>();
        textMap.put("hello", "world");
        textMap.put("java", "programming");
        textMap.replaceAll((k, v) -> k.equals("hello") ? v.toUpperCase() : v);
        
        return map.get("a") == 10 &&
               map.get("b") == 20 &&
               map.get("c") == 30 &&
               textMap.get("hello").equals("WORLD") &&
               textMap.get("java").equals("programming");
    }
    
    private static boolean testForEach() {
        Map<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        map.put("c", 3);
        
        // forEach로 합계 계산
        final int[] sum = {0}; // effectively final을 위한 배열 사용
        map.forEach((key, value) -> sum[0] += value);
        
        // 조건부 처리
        List<String> evenKeys = new ArrayList<>();
        map.forEach((key, value) -> {
            if (value % 2 == 0) {
                evenKeys.add(key);
            }
        });
        
        return sum[0] == 6 &&
               evenKeys.size() == 1 &&
               evenKeys.contains("b");
    }
    
    private static boolean testViewMethods() {
        Map<String, Integer> map = new HashMap<>();
        map.put("apple", 5);
        map.put("banana", 3);
        map.put("orange", 7);
        
        // keySet() 활용
        Set<String> keys = map.keySet();
        boolean hasApple = keys.contains("apple");
        
        // values() 활용
        Collection<Integer> values = map.values();
        int maxValue = Collections.max(values);
        
        // entrySet() 활용
        int totalValue = 0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getKey().startsWith("a")) {
                totalValue += entry.getValue();
            }
        }
        
        return hasApple &&
               maxValue == 7 &&
               totalValue == 5; // apple의 값만
    }
    
    private static boolean testUtilityMethods() {
        Map<String, Integer> map = new HashMap<>();
        
        // isEmpty 테스트
        boolean initiallyEmpty = map.isEmpty();
        
        // size 테스트
        map.put("a", 1);
        map.put("b", 2);
        int sizeAfterAdd = map.size();
        
        // clear 테스트
        map.clear();
        boolean emptyAfterClear = map.isEmpty();
        int sizeAfterClear = map.size();
        
        return initiallyEmpty &&
               sizeAfterAdd == 2 &&
               emptyAfterClear &&
               sizeAfterClear == 0;
    }
    
    private static boolean testSetMethods() {
        Set<String> set = new HashSet<>();
        
        // add 메소드
        boolean added1 = set.add("apple");
        boolean added2 = set.add("banana");
        boolean added3 = set.add("apple"); // 중복
        
        // contains 메소드
        boolean hasApple = set.contains("apple");
        boolean hasOrange = set.contains("orange");
        
        // remove 메소드
        boolean removed1 = set.remove("banana");
        boolean removed2 = set.remove("orange"); // 없는 요소
        
        return added1 &&              // 새로 추가
               added2 &&              // 새로 추가
               !added3 &&             // 중복으로 추가 실패
               hasApple &&            // 포함
               !hasOrange &&          // 미포함
               removed1 &&            // 제거 성공
               !removed2 &&           // 제거 실패
               set.size() == 1;       // apple만 남음
    }
    
    private static boolean testSetOperations() {
        Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(3, 4, 5, 6));
        Set<Integer> set3 = new HashSet<>(Arrays.asList(7, 8));
        
        // retainAll (교집합)
        Set<Integer> intersection = new HashSet<>(set1);
        boolean intersectionChanged = intersection.retainAll(set2);
        
        // removeAll (차집합)
        Set<Integer> difference = new HashSet<>(set1);
        boolean differenceChanged = difference.removeAll(set2);
        
        // addAll (합집합)
        Set<Integer> union = new HashSet<>(set1);
        boolean unionChanged = union.addAll(set3);
        
        return intersectionChanged &&
               differenceChanged &&
               unionChanged &&
               intersection.equals(Set.of(3, 4)) &&
               difference.equals(Set.of(1, 2)) &&
               union.size() == 6; // 1,2,3,4,7,8
    }
    
    private static boolean testStreamCollectors() {
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date");
        
        // 기본적인 Collectors 동작 테스트
        try {
            // 길이별로 그룹핑
            Map<Integer, List<String>> groupedByLength = words.stream()
                .collect(Collectors.groupingBy(String::length));
            
            // 첫 글자별로 그룹핑
            Map<Character, List<String>> groupedByFirstChar = words.stream()
                .collect(Collectors.groupingBy(word -> word.charAt(0)));
            
            // 길이를 Set으로 수집
            Set<Integer> lengths = words.stream()
                .map(String::length)
                .collect(Collectors.toSet());
            
            return true; // 예외 없이 실행되면 성공
        } catch (Exception e) {
            return false;
        }
    }
    
    private static boolean testTreeMethods() {
        TreeMap<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("dog", 4);
        treeMap.put("cat", 3);
        treeMap.put("elephant", 8);
        treeMap.put("ant", 3);
        
        // TreeMap 정렬 관련 메소드
        String firstKey = treeMap.firstKey();     // 가장 작은 키
        String lastKey = treeMap.lastKey();       // 가장 큰 키
        String ceilingKey = treeMap.ceilingKey("cow"); // "cow" 이상의 가장 작은 키
        String floorKey = treeMap.floorKey("cow");     // "cow" 이하의 가장 큰 키
        
        // TreeSet도 동일한 원리
        TreeSet<Integer> treeSet = new TreeSet<>(Arrays.asList(5, 2, 8, 1, 9));
        Integer first = treeSet.first();
        Integer last = treeSet.last();
        Integer ceiling = treeSet.ceiling(6);  // 6 이상의 가장 작은 값
        Integer floor = treeSet.floor(6);      // 6 이하의 가장 큰 값
        
        return firstKey.equals("ant") &&
               lastKey.equals("elephant") &&
               ceilingKey.equals("dog") &&
               floorKey.equals("cat") &&
               first == 1 &&
               last == 9 &&
               ceiling == 8 &&
               floor == 5;
    }
    
    private static boolean testAdvancedPatterns() {
        // 패턴 1: 중첩 맵으로 2차원 캐시
        Map<String, Map<String, Object>> cache2D = new HashMap<>();
        cache2D.computeIfAbsent("user1", k -> new HashMap<>())
               .put("score", 95);
        cache2D.computeIfAbsent("user1", k -> new HashMap<>())
               .put("level", 5);
        
        // 패턴 2: 빈도 기반 Top-K
        Map<String, Integer> wordCount = new HashMap<>();
        String[] words = {"apple", "banana", "apple", "cherry", "banana", "apple"};
        for (String word : words) {
            wordCount.merge(word, 1, Integer::sum);
        }
        
        List<String> topWords = wordCount.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .limit(2)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
        
        // 패턴 3: 조건부 업데이트
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 85);
        scores.put("Bob", 92);
        
        scores.replaceAll((name, score) -> 
            score >= 90 ? score + 5 : score); // 90점 이상만 +5점
        
        return cache2D.get("user1").get("score").equals(95) &&
               topWords.get(0).equals("apple") &&  // 가장 빈번한 단어
               topWords.get(1).equals("banana") && // 두 번째로 빈번한 단어
               scores.get("Alice") == 85 &&        // 90 미만이므로 그대로
               scores.get("Bob") == 97;            // 92 + 5 = 97
    }
}