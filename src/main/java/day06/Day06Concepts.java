package day06;

import java.util.*;

/**
 * Day 6 - 해시 테이블 핵심 개념 연습
 * 해시 테이블의 핵심 개념들을 assert로 검증하며 학습
 */
public class Day06Concepts {
    
    public static void main(String[] args) {
        System.out.println("=== Day 6 해시 테이블 핵심 개념 연습 ===");
        
        // 1. HashMap vs HashSet 차이점 이해
        assert testHashMapVsHashSet() : "문제 1 실패: HashMap vs HashSet";
        System.out.println("✓ 문제 1: HashMap vs HashSet 차이점");
        
        // 2. HashMap vs TreeMap 시간복잡도
        assert testHashMapVsTreeMap() : "문제 2 실패: HashMap vs TreeMap";
        System.out.println("✓ 문제 2: HashMap vs TreeMap 시간복잡도");
        
        // 3. 해시 충돌과 해결 방법
        assert testHashCollision() : "문제 3 실패: 해시 충돌";
        System.out.println("✓ 문제 3: 해시 충돌과 해결 방법");
        
        // 4. 빈도 계산 패턴
        assert testFrequencyPattern() : "문제 4 실패: 빈도 계산";
        System.out.println("✓ 문제 4: 빈도 계산 패턴");
        
        // 5. 중복 탐지와 제거
        assert testDuplicateDetection() : "문제 5 실패: 중복 탐지";
        System.out.println("✓ 문제 5: 중복 탐지와 제거");
        
        // 6. Map의 keySet, entrySet, values
        assert testMapViews() : "문제 6 실패: Map 뷰";
        System.out.println("✓ 문제 6: Map의 keySet, entrySet, values");
        
        // 7. getOrDefault 활용
        assert testGetOrDefault() : "문제 7 실패: getOrDefault";
        System.out.println("✓ 문제 7: getOrDefault 활용");
        
        // 8. computeIfAbsent 패턴
        assert testComputeIfAbsent() : "문제 8 실패: computeIfAbsent";
        System.out.println("✓ 문제 8: computeIfAbsent 패턴");
        
        // 9. 그룹핑 패턴 (애너그램)
        assert testGroupingPattern() : "문제 9 실패: 그룹핑 패턴";
        System.out.println("✓ 문제 9: 그룹핑 패턴");
        
        // 10. 투 포인터와 해시 조합
        assert testTwoPointerHash() : "문제 10 실패: 투 포인터와 해시";
        System.out.println("✓ 문제 10: 투 포인터와 해시 조합");
        
        // 11. LinkedHashMap 순서 보장
        assert testLinkedHashMap() : "문제 11 실패: LinkedHashMap";
        System.out.println("✓ 문제 11: LinkedHashMap 순서 보장");
        
        // 12. TreeMap 정렬 기능
        assert testTreeMapSorting() : "문제 12 실패: TreeMap 정렬";
        System.out.println("✓ 문제 12: TreeMap 정렬 기능");
        
        // 13. 해시 기반 캐싱
        assert testHashCaching() : "문제 13 실패: 해시 캐싱";
        System.out.println("✓ 문제 13: 해시 기반 캐싱");
        
        // 14. Map merge 연산
        assert testMapMerge() : "문제 14 실패: Map merge";
        System.out.println("✓ 문제 14: Map merge 연산");
        
        // 15. 해시 기반 집합 연산
        assert testSetOperations() : "문제 15 실패: 집합 연산";
        System.out.println("✓ 문제 15: 해시 기반 집합 연산");
        
        // 16. containsKey vs containsValue 성능
        assert testContainsPerformance() : "문제 16 실패: contains 성능";
        System.out.println("✓ 문제 16: containsKey vs containsValue 성능");
        
        // 17. 슬라이딩 윈도우와 해시
        assert testSlidingWindowHash() : "문제 17 실패: 슬라이딩 윈도우";
        System.out.println("✓ 문제 17: 슬라이딩 윈도우와 해시");
        
        // 18. Map의 null 값 처리
        assert testNullHandling() : "문제 18 실패: null 처리";
        System.out.println("✓ 문제 18: Map의 null 값 처리");
        
        // 19. 해시 기반 그래프 표현
        assert testHashGraph() : "문제 19 실패: 해시 그래프";
        System.out.println("✓ 문제 19: 해시 기반 그래프 표현");
        
        // 20. 해시맵 성능 최적화
        assert testHashMapOptimization() : "문제 20 실패: 성능 최적화";
        System.out.println("✓ 문제 20: 해시맵 성능 최적화");
        
        System.out.println("\\n🎉 모든 해시 테이블 개념 테스트 통과! 🎉");
    }
    
    private static boolean testHashMapVsHashSet() {
        // HashMap: key-value 쌍 저장
        Map<String, Integer> map = new HashMap<>();
        map.put("apple", 5);
        map.put("banana", 3);
        
        // HashSet: 값만 저장, 중복 불허
        Set<String> set = new HashSet<>();
        set.add("apple");
        set.add("banana");
        set.add("apple"); // 중복
        
        return map.size() == 2 && set.size() == 2 &&
               map.get("apple") == 5 && set.contains("apple");
    }
    
    private static boolean testHashMapVsTreeMap() {
        Map<String, Integer> hashMap = new HashMap<>();
        Map<String, Integer> treeMap = new TreeMap<>();
        
        // 같은 데이터 삽입
        hashMap.put("c", 3);
        hashMap.put("a", 1);
        hashMap.put("b", 2);
        
        treeMap.put("c", 3);
        treeMap.put("a", 1);
        treeMap.put("b", 2);
        
        // HashMap: 순서 보장 안됨, TreeMap: 정렬 보장
        String[] treeKeys = treeMap.keySet().toArray(new String[0]);
        return treeKeys[0].equals("a") && 
               treeKeys[1].equals("b") && 
               treeKeys[2].equals("c");
    }
    
    private static boolean testHashCollision() {
        Map<Integer, String> map = new HashMap<>();
        
        // 해시 충돌이 발생해도 정상 동작
        map.put(1, "one");
        map.put(2, "two");
        map.put(3, "three");
        
        // 같은 해시값을 가질 수 있는 키들도 정상 저장
        return map.size() == 3 && 
               map.get(1).equals("one") &&
               map.get(2).equals("two");
    }
    
    private static boolean testFrequencyPattern() {
        String text = "hello world";
        Map<Character, Integer> freq = new HashMap<>();
        
        // 빈도 계산 패턴
        for (char c : text.toCharArray()) {
            if (c != ' ') {
                freq.put(c, freq.getOrDefault(c, 0) + 1);
            }
        }
        
        return freq.get('l') == 3 && 
               freq.get('o') == 2 &&
               freq.get('h') == 1;
    }
    
    private static boolean testDuplicateDetection() {
        int[] nums = {1, 2, 3, 2, 1, 4};
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();
        
        for (int num : nums) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }
        
        return duplicates.size() == 2 &&
               duplicates.contains(1) &&
               duplicates.contains(2);
    }
    
    private static boolean testMapViews() {
        Map<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        map.put("c", 3);
        
        Set<String> keys = map.keySet();
        Collection<Integer> values = map.values();
        Set<Map.Entry<String, Integer>> entries = map.entrySet();
        
        return keys.size() == 3 &&
               values.contains(2) &&
               entries.size() == 3;
    }
    
    private static boolean testGetOrDefault() {
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 95);
        scores.put("Bob", 87);
        
        // 존재하지 않는 키에 대한 기본값 반환
        int aliceScore = scores.getOrDefault("Alice", 0);
        int charlieScore = scores.getOrDefault("Charlie", 0);
        
        return aliceScore == 95 && charlieScore == 0;
    }
    
    private static boolean testComputeIfAbsent() {
        Map<String, List<Integer>> groups = new HashMap<>();
        
        // 키가 없으면 새 리스트 생성
        groups.computeIfAbsent("even", k -> new ArrayList<>()).add(2);
        groups.computeIfAbsent("odd", k -> new ArrayList<>()).add(1);
        groups.computeIfAbsent("even", k -> new ArrayList<>()).add(4);
        
        return groups.get("even").size() == 2 &&
               groups.get("odd").size() == 1;
    }
    
    private static boolean testGroupingPattern() {
        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
        Map<String, List<String>> groups = new HashMap<>();
        
        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        
        return groups.size() == 3; // eat/tea/ate, tan/nat, bat
    }
    
    private static boolean testTwoPointerHash() {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return true; // 합이 target인 두 수 발견
            }
            map.put(nums[i], i);
        }
        return false;
    }
    
    private static boolean testLinkedHashMap() {
        Map<String, Integer> linkedMap = new LinkedHashMap<>();
        linkedMap.put("first", 1);
        linkedMap.put("second", 2);
        linkedMap.put("third", 3);
        
        // 삽입 순서 유지
        String[] keys = linkedMap.keySet().toArray(new String[0]);
        return keys[0].equals("first") && 
               keys[1].equals("second") && 
               keys[2].equals("third");
    }
    
    private static boolean testTreeMapSorting() {
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(3, "three");
        treeMap.put(1, "one");
        treeMap.put(2, "two");
        
        // 키 기준 자동 정렬
        Integer[] keys = treeMap.keySet().toArray(new Integer[0]);
        return keys[0] == 1 && keys[1] == 2 && keys[2] == 3;
    }
    
    private static boolean testHashCaching() {
        Map<String, String> cache = new HashMap<>();
        
        // 헬퍼 메소드를 람다로 변경
        java.util.function.Function<String, String> getValue = key -> 
            cache.computeIfAbsent(key, k -> "computed_" + k);
        
        String result1 = getValue.apply("test");
        String result2 = getValue.apply("test");
        
        return result1.equals(result2) && 
               result1.equals("computed_test") &&
               cache.size() == 1;
    }
    
    private static boolean testMapMerge() {
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("a", 1);
        map1.put("b", 2);
        
        Map<String, Integer> map2 = new HashMap<>();
        map2.put("b", 3);
        map2.put("c", 4);
        
        // map2를 map1에 병합 (값 합산)
        for (Map.Entry<String, Integer> entry : map2.entrySet()) {
            map1.merge(entry.getKey(), entry.getValue(), Integer::sum);
        }
        
        return map1.get("a") == 1 && 
               map1.get("b") == 5 && // 2 + 3
               map1.get("c") == 4;
    }
    
    private static boolean testSetOperations() {
        Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(3, 4, 5, 6));
        
        // 교집합
        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        
        // 합집합
        Set<Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        
        return intersection.size() == 2 && // {3, 4}
               union.size() == 6;          // {1, 2, 3, 4, 5, 6}
    }
    
    private static boolean testContainsPerformance() {
        Map<String, Integer> map = new HashMap<>();
        map.put("key1", 100);
        map.put("key2", 200);
        map.put("key3", 300);
        
        // containsKey는 O(1), containsValue는 O(n)
        boolean hasKey = map.containsKey("key2");    // 빠름
        boolean hasValue = map.containsValue(200);   // 상대적으로 느림
        
        return hasKey && hasValue;
    }
    
    private static boolean testSlidingWindowHash() {
        String s = "abcabcbb";
        int maxLength = 0;
        Map<Character, Integer> window = new HashMap<>();
        int left = 0;
        
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            
            if (window.containsKey(c) && window.get(c) >= left) {
                left = window.get(c) + 1;
            }
            
            window.put(c, right);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        return maxLength == 3; // "abc"의 길이
    }
    
    private static boolean testNullHandling() {
        Map<String, String> map = new HashMap<>();
        
        // HashMap은 null key와 null value 허용
        map.put(null, "null key");
        map.put("key", null);
        
        return map.get(null).equals("null key") &&
               map.get("key") == null &&
               map.containsKey(null) &&
               map.containsValue(null);
    }
    
    private static boolean testHashGraph() {
        // 인접 리스트로 그래프 표현
        Map<Integer, List<Integer>> graph = new HashMap<>();
        
        // 노드 추가
        graph.put(1, Arrays.asList(2, 3));
        graph.put(2, Arrays.asList(1, 4));
        graph.put(3, Arrays.asList(1));
        graph.put(4, Arrays.asList(2));
        
        return graph.get(1).size() == 2 &&
               graph.get(1).contains(2) &&
               graph.get(1).contains(3);
    }
    
    private static boolean testHashMapOptimization() {
        // 초기 용량과 로드 팩터로 최적화
        Map<Integer, String> optimized = new HashMap<>(16, 0.75f);
        Map<Integer, String> basic = new HashMap<>();
        
        // 대량 데이터 삽입
        for (int i = 0; i < 100; i++) {
            optimized.put(i, "value" + i);
            basic.put(i, "value" + i);
        }
        
        return optimized.size() == 100 && basic.size() == 100;
    }
}