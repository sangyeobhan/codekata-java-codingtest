package day01;

import java.util.*;

/**
 * 문제 3: 그룹 애너그램 (Group Anagrams) ⭐⭐
 * 
 * 애너그램끼리 그룹화하는 함수를 작성하세요.
 * 
 * 예시:
 * 입력: ["eat","tea","tan","ate","nat","bat"]
 * 출력: [["bat"],["nat","tan"],["ate","eat","tea"]]
 */
public class Problem3 {
    
    public List<List<String>> groupAnagrams(String[] strs) {
        // TODO: 구현하세요
        // 힌트: 1) 각 문자열을 정렬해서 키로 사용
        //       2) HashMap<String, List<String>>으로 그룹핑
        //       3) 최종적으로 values()를 리스트로 반환
        
        return new ArrayList<>();
    }
    
    // 해답: 아래 주석을 해제하여 확인
    /*
    public List<List<String>> groupAnagramsSolution(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        
        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = String.valueOf(chars);
            
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        
        return new ArrayList<>(map.values());
    }
    */
    
    public static void main(String[] args) {
        Problem3 ga = new Problem3();
        
        // 테스트 케이스 1
        String[] strs1 = {"eat","tea","tan","ate","nat","bat"};
        List<List<String>> result1 = ga.groupAnagrams(strs1);
        System.out.println("Result 1: " + result1);
        
        // 테스트 케이스 2
        String[] strs2 = {""};
        List<List<String>> result2 = ga.groupAnagrams(strs2);
        System.out.println("Result 2: " + result2);
        
        // 테스트 케이스 3
        String[] strs3 = {"a"};
        List<List<String>> result3 = ga.groupAnagrams(strs3);
        System.out.println("Result 3: " + result3);
    }
}