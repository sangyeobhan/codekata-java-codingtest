package day06;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Day 6 - 자바 해시 테이블 문법 집중 연습
 * 해시 테이블 관련 자바 문법을 집중적으로 연습
 */
public class Day06Syntax {
    
    public static void main(String[] args) {
        System.out.println("=== Day 6 자바 해시 테이블 문법 연습 ===");
        
        // 1. Map 인터페이스 구현체 선언
        assert testMapDeclaration() : "문제 1 실패: Map 선언 방법";
        System.out.println("✓ 문제 1: Map 인터페이스 구현체 선언");
        
        // 2. Set 인터페이스 구현체 선언
        assert testSetDeclaration() : "문제 2 실패: Set 선언 방법";
        System.out.println("✓ 문제 2: Set 인터페이스 구현체 선언");
        
        // 3. 제네릭 타입 사용법
        assert testGenerics() : "문제 3 실패: 제네릭 타입";
        System.out.println("✓ 문제 3: 제네릭 타입 사용법");
        
        // 4. Map 초기화 방법들
        assert testMapInitialization() : "문제 4 실패: Map 초기화";
        System.out.println("✓ 문제 4: Map 초기화 방법들");
        
        // 5. Enhanced for loop vs Iterator
        assert testIterationMethods() : "문제 5 실패: 반복 방법";
        System.out.println("✓ 문제 5: Enhanced for loop vs Iterator");
        
        // 6. Map.Entry 활용
        assert testMapEntry() : "문제 6 실패: Map.Entry";
        System.out.println("✓ 문제 6: Map.Entry 활용");
        
        // 7. LinkedHashMap 순서 보장
        assert testLinkedHashMapSyntax() : "문제 7 실패: LinkedHashMap 문법";
        System.out.println("✓ 문제 7: LinkedHashMap 순서 보장");
        
        // 8. TreeMap Comparator
        assert testTreeMapComparator() : "문제 8 실패: TreeMap Comparator";
        System.out.println("✓ 문제 8: TreeMap Comparator");
        
        // 9. ConcurrentHashMap 동시성
        assert testConcurrentHashMap() : "문제 9 실패: ConcurrentHashMap";
        System.out.println("✓ 문제 9: ConcurrentHashMap 동시성");
        
        // 10. Collections.synchronizedMap
        assert testSynchronizedMap() : "문제 10 실패: synchronizedMap";
        System.out.println("✓ 문제 10: Collections.synchronizedMap");
        
        // 11. Map 크기와 용량 설정
        assert testMapCapacity() : "문제 11 실패: Map 용량";
        System.out.println("✓ 문제 11: Map 크기와 용량 설정");
        
        // 12. null 값 허용 정책
        assert testNullPolicy() : "문제 12 실패: null 정책";
        System.out.println("✓ 문제 12: null 값 허용 정책");
        
        // 13. Map 복사와 참조
        assert testMapCopyReference() : "문제 13 실패: Map 복사";
        System.out.println("✓ 문제 13: Map 복사와 참조");
        
        // 14. Set 집합 연산 문법
        assert testSetOperationsSyntax() : "문제 14 실패: Set 연산";
        System.out.println("✓ 문제 14: Set 집합 연산 문법");
        
        // 15. Map 타입 변환
        assert testMapConversion() : "문제 15 실패: Map 변환";
        System.out.println("✓ 문제 15: Map 타입 변환");
        
        // 16. 람다식과 함수형 인터페이스
        assert testLambdaWithMaps() : "문제 16 실패: 람다식";
        System.out.println("✓ 문제 16: 람다식과 함수형 인터페이스");
        
        // 17. Stream API와 Map
        assert testStreamWithMaps() : "문제 17 실패: Stream API";
        System.out.println("✓ 문제 17: Stream API와 Map");
        
        // 18. 중첩 Map 선언과 사용
        assert testNestedMaps() : "문제 18 실패: 중첩 Map";
        System.out.println("✓ 문제 18: 중첩 Map 선언과 사용");
        
        System.out.println("\\n🎉 모든 해시 테이블 문법 테스트 통과! 🎉");
    }
    
    private static boolean testMapDeclaration() {
        // 다양한 Map 구현체 선언
        Map<String, Integer> hashMap = new HashMap<>();
        Map<String, Integer> treeMap = new TreeMap<>();
        Map<String, Integer> linkedMap = new LinkedHashMap<>();
        
        // 인터페이스 참조로 다형성 활용
        Map<String, Integer> map = new HashMap<>();
        
        return hashMap != null && 
               treeMap != null && 
               linkedMap != null &&
               map instanceof HashMap;
    }
    
    private static boolean testSetDeclaration() {
        // 다양한 Set 구현체 선언
        Set<String> hashSet = new HashSet<>();
        Set<String> treeSet = new TreeSet<>();
        Set<String> linkedSet = new LinkedHashSet<>();
        
        // 인터페이스 참조
        Set<String> set = new HashSet<>();
        
        return hashSet != null && 
               treeSet != null && 
               linkedSet != null &&
               set instanceof HashSet;
    }
    
    private static boolean testGenerics() {
        // 제네릭 타입 지정
        Map<String, List<Integer>> complexMap = new HashMap<>();
        Set<Map.Entry<String, Integer>> entrySet = new HashSet<>();
        
        // 타입 안전성
        complexMap.put("numbers", Arrays.asList(1, 2, 3));
        
        return complexMap.get("numbers").size() == 3 &&
               entrySet.isEmpty();
    }
    
    private static boolean testMapInitialization() {
        // 다양한 초기화 방법
        Map<String, Integer> map1 = new HashMap<String, Integer>() {{
            put("a", 1);
            put("b", 2);
        }};
        
        // Java 9+ Map.of()
        Map<String, Integer> map2 = Map.of("x", 1, "y", 2);
        
        // Collections.singletonMap
        Map<String, Integer> map3 = Collections.singletonMap("single", 1);
        
        return map1.size() == 2 && 
               map2.size() == 2 && 
               map3.size() == 1;
    }
    
    private static boolean testIterationMethods() {
        Map<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        map.put("c", 3);
        
        // Enhanced for loop
        int sum1 = 0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            sum1 += entry.getValue();
        }
        
        // Iterator 사용
        int sum2 = 0;
        Iterator<Map.Entry<String, Integer>> iterator = map.entrySet().iterator();
        while (iterator.hasNext()) {
            sum2 += iterator.next().getValue();
        }
        
        return sum1 == 6 && sum2 == 6;
    }
    
    private static boolean testMapEntry() {
        Map<String, Integer> map = new HashMap<>();
        map.put("first", 1);
        map.put("second", 2);
        
        // Map.Entry 활용
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            String key = entry.getKey();
            Integer value = entry.getValue();
            
            if (key.equals("first")) {
                return value == 1;
            }
        }
        
        return false;
    }
    
    private static boolean testLinkedHashMapSyntax() {
        // 삽입 순서 유지
        LinkedHashMap<String, Integer> orderedMap = new LinkedHashMap<>();
        orderedMap.put("third", 3);
        orderedMap.put("first", 1);
        orderedMap.put("second", 2);
        
        // 순서 확인
        String[] keys = orderedMap.keySet().toArray(new String[0]);
        
        return keys[0].equals("third") && 
               keys[1].equals("first") && 
               keys[2].equals("second");
    }
    
    private static boolean testTreeMapComparator() {
        // 역순 정렬 TreeMap
        TreeMap<String, Integer> reverseMap = new TreeMap<>(Collections.reverseOrder());
        reverseMap.put("a", 1);
        reverseMap.put("b", 2);
        reverseMap.put("c", 3);
        
        // 첫 번째 키가 "c"여야 함 (역순)
        String firstKey = reverseMap.firstKey();
        
        return firstKey.equals("c");
    }
    
    private static boolean testConcurrentHashMap() {
        // 스레드 안전한 HashMap
        ConcurrentHashMap<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        
        // 기본 연산
        concurrentMap.put("key1", 100);
        concurrentMap.putIfAbsent("key2", 200);
        concurrentMap.putIfAbsent("key1", 300); // 무시됨
        
        return concurrentMap.get("key1") == 100 &&
               concurrentMap.get("key2") == 200;
    }
    
    private static boolean testSynchronizedMap() {
        Map<String, Integer> normalMap = new HashMap<>();
        Map<String, Integer> syncMap = Collections.synchronizedMap(normalMap);
        
        syncMap.put("test", 123);
        
        // syncMap과 normalMap이 같은 백킹 데이터를 공유하는지 확인
        boolean sameValue = syncMap.get("test").equals(123);
        boolean backingMapUpdated = normalMap.get("test").equals(123);
        
        // syncMap이 wrapper인지 확인 (다른 클래스여야 함)
        boolean isDifferentType = !syncMap.getClass().equals(normalMap.getClass());
        
        return sameValue && backingMapUpdated && isDifferentType;
    }
    
    private static boolean testMapCapacity() {
        // 초기 용량 지정
        HashMap<String, Integer> mapWithCapacity = new HashMap<>(16);
        HashMap<String, Integer> mapWithLoadFactor = new HashMap<>(16, 0.75f);
        
        mapWithCapacity.put("test", 1);
        mapWithLoadFactor.put("test", 1);
        
        return mapWithCapacity.size() == 1 &&
               mapWithLoadFactor.size() == 1;
    }
    
    private static boolean testNullPolicy() {
        // HashMap은 null 허용
        Map<String, String> hashMap = new HashMap<>();
        hashMap.put(null, "null key");
        hashMap.put("null value", null);
        
        // TreeMap은 null 키 불허용 (값은 허용)
        Map<String, String> treeMap = new TreeMap<>();
        treeMap.put("key", null);
        
        boolean nullKeyAllowed = hashMap.containsKey(null);
        boolean nullValueAllowed = treeMap.containsValue(null);
        
        return nullKeyAllowed && nullValueAllowed;
    }
    
    private static boolean testMapCopyReference() {
        Map<String, Integer> original = new HashMap<>();
        original.put("a", 1);
        original.put("b", 2);
        
        // 얕은 복사
        Map<String, Integer> copy1 = new HashMap<>(original);
        
        // 참조 복사
        Map<String, Integer> reference = original;
        
        original.put("c", 3);
        
        return copy1.size() == 2 &&     // 복사본은 영향 없음
               reference.size() == 3;   // 참조는 영향 받음
    }
    
    private static boolean testSetOperationsSyntax() {
        Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(2, 3, 4));
        
        // 교집합 (원본 수정)
        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        
        // 합집합
        Set<Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        
        // 차집합
        Set<Integer> difference = new HashSet<>(set1);
        difference.removeAll(set2);
        
        return intersection.equals(Set.of(2, 3)) &&
               union.size() == 4 &&
               difference.equals(Set.of(1));
    }
    
    private static boolean testMapConversion() {
        // Map을 다른 컬렉션으로 변환
        Map<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        
        // 키를 List로
        List<String> keyList = new ArrayList<>(map.keySet());
        
        // 값을 배열로
        Integer[] valueArray = map.values().toArray(new Integer[0]);
        
        return keyList.size() == 2 &&
               valueArray.length == 2;
    }
    
    private static boolean testLambdaWithMaps() {
        Map<String, Integer> map = new HashMap<>();
        map.put("apple", 5);
        map.put("banana", 3);
        map.put("orange", 7);
        
        // forEach with lambda
        map.forEach((key, value) -> {
            // 람다식 내에서 처리
        });
        
        // replaceAll with lambda
        map.replaceAll((key, value) -> value * 2);
        
        return map.get("apple") == 10 &&
               map.get("banana") == 6;
    }
    
    private static boolean testStreamWithMaps() {
        Map<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        map.put("c", 3);
        map.put("d", 4);
        
        // Stream으로 필터링
        Map<String, Integer> evenValues = map.entrySet().stream()
            .filter(entry -> entry.getValue() % 2 == 0)
            .collect(HashMap::new,
                    (m, entry) -> m.put(entry.getKey(), entry.getValue()),
                    HashMap::putAll);
        
        return evenValues.size() == 2 &&
               evenValues.containsKey("b") &&
               evenValues.containsKey("d");
    }
    
    private static boolean testNestedMaps() {
        // Map<String, Map<String, Integer>> 형태
        Map<String, Map<String, Integer>> nestedMap = new HashMap<>();
        
        // 내부 Map 생성 및 추가
        Map<String, Integer> innerMap1 = new HashMap<>();
        innerMap1.put("score", 95);
        innerMap1.put("age", 25);
        
        Map<String, Integer> innerMap2 = new HashMap<>();
        innerMap2.put("score", 87);
        innerMap2.put("age", 30);
        
        nestedMap.put("Alice", innerMap1);
        nestedMap.put("Bob", innerMap2);
        
        return nestedMap.get("Alice").get("score") == 95 &&
               nestedMap.get("Bob").get("age") == 30;
    }
}