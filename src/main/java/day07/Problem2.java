package day07;

import java.util.*;

/**
 * Problem 2: 모든 경로 (All Paths From Source to Target) ⭐ 쉬움
 * 
 * 문제: DAG(방향성 비순환 그래프)에서 노드 0부터 노드 n-1까지의 모든 경로를 찾으시오.
 *       그래프는 graph[i] = [j, k, ...]로 표현되며, 
 *       이는 노드 i에서 노드 j, k, ... 로의 간선이 존재함을 의미한다.
 * 
 * 예시:
 * graph = [[1,2],[3],[3],[]]
 * 결과: [[0,1,3],[0,2,3]]
 * 설명: 0→1→3 경로와 0→2→3 경로가 존재
 * 
 * graph = [[4,3,1],[3,2,4],[3],[4],[]]  
 * 결과: [[0,4],[0,3,4],[0,1,3,4],[0,1,2,3,4],[0,1,4]]
 */
public class Problem2 {
    
    public static void main(String[] args) {
        System.out.println("=== Problem 2: 모든 경로 찾기 ===");
        
        // 테스트 케이스 1: 기본 예시
        int[][] graph1 = {{1,2},{3},{3},{}};
        List<List<Integer>> result1 = allPathsSourceTarget(graph1);
        System.out.println("테스트 1 결과: " + result1);
        System.out.println("예상: [[0,1,3],[0,2,3]]");
        assert result1.size() == 2 : "테스트 1 실패";
        
        // 테스트 케이스 2: 더 복잡한 그래프
        int[][] graph2 = {{4,3,1},{3,2,4},{3},{4},{}};
        List<List<Integer>> result2 = allPathsSourceTarget(graph2);
        System.out.println("테스트 2 결과: " + result2);
        System.out.println("예상: 5개의 경로");
        assert result2.size() == 5 : "테스트 2 실패";
        
        // 테스트 케이스 3: 직선 경로
        int[][] graph3 = {{1},{2},{3},{}};
        List<List<Integer>> result3 = allPathsSourceTarget(graph3);
        System.out.println("테스트 3 결과: " + result3);
        System.out.println("예상: [[0,1,2,3]]");
        assert result3.size() == 1 : "테스트 3 실패";
        
        // 테스트 케이스 4: 직접 연결
        int[][] graph4 = {{3},{},{},{}};
        List<List<Integer>> result4 = allPathsSourceTarget(graph4);
        System.out.println("테스트 4 결과: " + result4);
        System.out.println("예상: [[0,3]]");
        assert result4.size() == 1 : "테스트 4 실패";
        
        // 테스트 케이스 5: 단일 노드
        int[][] graph5 = {{}};
        List<List<Integer>> result5 = allPathsSourceTarget(graph5);
        System.out.println("테스트 5 결과: " + result5);
        System.out.println("예상: [[0]]");
        assert result5.size() == 1 : "테스트 5 실패";
        
        System.out.println("✅ 모든 테스트 통과!");
        
        // 추가 설명
        System.out.println("\n📖 알고리즘 설명:");
        System.out.println("1. DFS(깊이 우선 탐색)를 사용하여 모든 경로를 탐색");
        System.out.println("2. 현재 경로를 저장하면서 목표 노드에 도달하면 결과에 추가");
        System.out.println("3. 백트래킹을 사용해 다른 가능한 경로들도 탐색");
        System.out.println("4. 시간복잡도: O(2^N × N), 공간복잡도: O(2^N × N)");
    }
    
    /**
     * 방법 1: DFS with 백트래킹 (재귀)
     * @param graph 인접 리스트로 표현된 DAG
     * @return 0에서 n-1까지의 모든 경로
     */
    public static List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        
        // 시작 노드 0을 경로에 추가
        path.add(0);
        
        // DFS 시작
        dfs(graph, 0, graph.length - 1, path, result);
        
        return result;
    }
    
    /**
     * DFS를 사용한 경로 탐색
     * @param graph 그래프
     * @param current 현재 노드
     * @param target 목표 노드 (n-1)
     * @param path 현재까지의 경로
     * @param result 모든 경로를 저장할 리스트
     */
    private static void dfs(int[][] graph, int current, int target, 
                           List<Integer> path, List<List<Integer>> result) {
        
        // 목표 노드에 도달하면 현재 경로를 결과에 추가
        if (current == target) {
            result.add(new ArrayList<>(path)); // 경로 복사 후 추가
            return;
        }
        
        // 현재 노드의 모든 이웃 노드 탐색
        for (int neighbor : graph[current]) {
            path.add(neighbor);              // 이웃 노드를 경로에 추가
            dfs(graph, neighbor, target, path, result); // 재귀 호출
            path.remove(path.size() - 1);    // 백트래킹: 마지막 노드 제거
        }
    }
    
    /**
     * 방법 2: BFS 사용 (반복적 방법)
     * @param graph 인접 리스트로 표현된 DAG
     * @return 0에서 n-1까지의 모든 경로
     */
    public static List<List<Integer>> allPathsSourceTargetBFS(int[][] graph) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<List<Integer>> queue = new LinkedList<>();
        
        // 시작 경로 [0]를 큐에 추가
        List<Integer> startPath = new ArrayList<>();
        startPath.add(0);
        queue.offer(startPath);
        
        int target = graph.length - 1;
        
        while (!queue.isEmpty()) {
            List<Integer> currentPath = queue.poll();
            int currentNode = currentPath.get(currentPath.size() - 1);
            
            // 목표 노드에 도달하면 결과에 추가
            if (currentNode == target) {
                result.add(currentPath);
                continue;
            }
            
            // 현재 노드의 모든 이웃 탐색
            for (int neighbor : graph[currentNode]) {
                List<Integer> newPath = new ArrayList<>(currentPath);
                newPath.add(neighbor);
                queue.offer(newPath);
            }
        }
        
        return result;
    }
    
    /**
     * 그래프를 시각적으로 출력하는 헬퍼 메소드
     */
    public static void printGraph(int[][] graph) {
        System.out.println("Graph representation:");
        for (int i = 0; i < graph.length; i++) {
            System.out.print("Node " + i + " -> ");
            if (graph[i].length == 0) {
                System.out.println("(끝)");
            } else {
                System.out.println(Arrays.toString(graph[i]));
            }
        }
        System.out.println();
    }
    
    /**
     * 경로들을 정렬하여 출력하는 헬퍼 메소드
     */
    public static void printPaths(List<List<Integer>> paths) {
        System.out.println("발견된 경로들:");
        for (int i = 0; i < paths.size(); i++) {
            System.out.println((i + 1) + ". " + paths.get(i));
        }
        System.out.println();
    }
}