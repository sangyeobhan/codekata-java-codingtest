package day07;

import java.util.*;

/**
 * Day 7 - 그래프 핵심 개념 연습
 * 그래프 표현과 탐색의 핵심 개념들을 assert로 검증하며 학습
 */
public class Day07Concepts {
    
    public static void main(String[] args) {
        System.out.println("=== Day 7 그래프 핵심 개념 연습 ===");
        
        // 1. 인접 리스트 vs 인접 행렬 이해
        assert testGraphRepresentation() : "문제 1 실패: 그래프 표현 방법";
        System.out.println("✓ 문제 1: 그래프 표현 방법");
        
        // 2. 인접 리스트 생성과 조작
        assert testAdjacencyList() : "문제 2 실패: 인접 리스트 조작";
        System.out.println("✓ 문제 2: 인접 리스트 조작");
        
        // 3. 인접 행렬 생성과 조작
        assert testAdjacencyMatrix() : "문제 3 실패: 인접 행렬 조작";
        System.out.println("✓ 문제 3: 인접 행렬 조작");
        
        // 4. DFS 재귀 구현 패턴
        assert testDFSRecursive() : "문제 4 실패: DFS 재귀 구현";
        System.out.println("✓ 문제 4: DFS 재귀 구현");
        
        // 5. DFS 반복(스택) 구현 패턴
        assert testDFSIterative() : "문제 5 실패: DFS 반복 구현";
        System.out.println("✓ 문제 5: DFS 반복 구현");
        
        // 6. BFS 큐 기반 구현 패턴
        assert testBFS() : "문제 6 실패: BFS 구현";
        System.out.println("✓ 문제 6: BFS 구현");
        
        // 7. 방문 배열 패턴
        assert testVisitedArray() : "문제 7 실패: 방문 배열 사용법";
        System.out.println("✓ 문제 7: 방문 배열 사용법");
        
        // 8. 그래프 연결성 확인
        assert testGraphConnectivity() : "문제 8 실패: 그래프 연결성";
        System.out.println("✓ 문제 8: 그래프 연결성 확인");
        
        // 9. 사이클 탐지 (무향 그래프)
        assert testCycleDetectionUndirected() : "문제 9 실패: 무향 그래프 사이클 탐지";
        System.out.println("✓ 문제 9: 무향 그래프 사이클 탐지");
        
        // 10. 경로 존재 확인
        assert testPathExists() : "문제 10 실패: 경로 존재 확인";
        System.out.println("✓ 문제 10: 경로 존재 확인");
        
        // 11. 그래프 구성 요소 개수
        assert testConnectedComponents() : "문제 11 실패: 연결 구성 요소";
        System.out.println("✓ 문제 11: 연결 구성 요소 개수");
        
        // 12. 이분 그래프 개념
        assert testBipartiteGraph() : "문제 12 실패: 이분 그래프";
        System.out.println("✓ 문제 12: 이분 그래프 개념");
        
        // 13. 그래프 색칠 알고리즘
        assert testGraphColoring() : "문제 13 실패: 그래프 색칠";
        System.out.println("✓ 문제 13: 그래프 색칠 알고리즘");
        
        // 14. 방향 그래프 vs 무향 그래프
        assert testDirectedVsUndirected() : "문제 14 실패: 방향/무향 그래프";
        System.out.println("✓ 문제 14: 방향/무향 그래프 차이");
        
        // 15. DFS 순회 순서
        assert testDFSTraversalOrder() : "문제 15 실패: DFS 순회 순서";
        System.out.println("✓ 문제 15: DFS 순회 순서");
        
        // 16. BFS 순회 순서
        assert testBFSTraversalOrder() : "문제 16 실패: BFS 순회 순서";
        System.out.println("✓ 문제 16: BFS 순회 순서");
        
        // 17. 그래프 밀도 계산
        assert testGraphDensity() : "문제 17 실패: 그래프 밀도";
        System.out.println("✓ 문제 17: 그래프 밀도 계산");
        
        // 18. 차수 계산 (Degree)
        assert testNodeDegree() : "문제 18 실패: 노드 차수";
        System.out.println("✓ 문제 18: 노드 차수 계산");
        
        // 19. 그래프 시간 복잡도
        assert testTimeComplexity() : "문제 19 실패: 시간 복잡도";
        System.out.println("✓ 문제 19: 그래프 시간 복잡도");
        
        // 20. 그래프 공간 복잡도
        assert testSpaceComplexity() : "문제 20 실패: 공간 복잡도";
        System.out.println("✓ 문제 20: 그래프 공간 복잡도");
        
        System.out.println("\n🎉 모든 그래프 개념 테스트 통과! 🎉");
    }
    
    private static boolean testGraphRepresentation() {
        // 4개 노드, 3개 간선 그래프: 0-1, 1-2, 2-3
        
        // 인접 리스트
        List<List<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            adjList.add(new ArrayList<>());
        }
        adjList.get(0).add(1);
        adjList.get(1).add(0);
        adjList.get(1).add(2);
        adjList.get(2).add(1);
        adjList.get(2).add(3);
        adjList.get(3).add(2);
        
        // 인접 행렬
        int[][] adjMatrix = new int[4][4];
        adjMatrix[0][1] = adjMatrix[1][0] = 1;
        adjMatrix[1][2] = adjMatrix[2][1] = 1;
        adjMatrix[2][3] = adjMatrix[3][2] = 1;
        
        return adjList.get(0).contains(1) &&
               adjMatrix[0][1] == 1 &&
               adjList.get(1).size() == 2 &&
               adjMatrix[1][2] == 1;
    }
    
    private static boolean testAdjacencyList() {
        List<List<Integer>> graph = new ArrayList<>();
        
        // 3개 노드 초기화
        for (int i = 0; i < 3; i++) {
            graph.add(new ArrayList<>());
        }
        
        // 간선 추가: 0-1, 1-2
        graph.get(0).add(1);
        graph.get(1).add(0);
        graph.get(1).add(2);
        graph.get(2).add(1);
        
        return graph.size() == 3 &&
               graph.get(0).size() == 1 &&
               graph.get(1).size() == 2 &&
               graph.get(2).size() == 1;
    }
    
    private static boolean testAdjacencyMatrix() {
        int n = 3;
        int[][] matrix = new int[n][n];
        
        // 간선 추가: 0-1, 1-2
        matrix[0][1] = matrix[1][0] = 1;
        matrix[1][2] = matrix[2][1] = 1;
        
        // 간선 개수 계산
        int edges = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (matrix[i][j] == 1) edges++;
            }
        }
        
        return edges == 2 &&
               matrix[0][1] == 1 &&
               matrix[0][2] == 0;
    }
    
    private static boolean testDFSRecursive() {
        List<List<Integer>> graph = createSimpleGraph();
        boolean[] visited = new boolean[3];
        List<Integer> result = new ArrayList<>();
        
        dfsRecursive(0, graph, visited, result);
        
        return result.size() == 3 && result.get(0) == 0;
    }
    
    private static void dfsRecursive(int node, List<List<Integer>> graph, 
                                   boolean[] visited, List<Integer> result) {
        visited[node] = true;
        result.add(node);
        
        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfsRecursive(neighbor, graph, visited, result);
            }
        }
    }
    
    private static boolean testDFSIterative() {
        List<List<Integer>> graph = createSimpleGraph();
        boolean[] visited = new boolean[3];
        List<Integer> result = new ArrayList<>();
        
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        
        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (!visited[node]) {
                visited[node] = true;
                result.add(node);
                
                for (int neighbor : graph.get(node)) {
                    if (!visited[neighbor]) {
                        stack.push(neighbor);
                    }
                }
            }
        }
        
        return result.size() == 3 && result.get(0) == 0;
    }
    
    private static boolean testBFS() {
        List<List<Integer>> graph = createSimpleGraph();
        boolean[] visited = new boolean[3];
        List<Integer> result = new ArrayList<>();
        
        Queue<Integer> queue = new LinkedList<>();
        visited[0] = true;
        queue.offer(0);
        
        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);
            
            for (int neighbor : graph.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
        
        return result.size() == 3 && result.get(0) == 0;
    }
    
    private static boolean testVisitedArray() {
        boolean[] visited = new boolean[5];
        
        visited[0] = visited[2] = visited[4] = true;
        
        int visitedCount = 0;
        for (boolean v : visited) {
            if (v) visitedCount++;
        }
        
        return visitedCount == 3 &&
               visited[0] && !visited[1] && visited[2];
    }
    
    private static boolean testGraphConnectivity() {
        // 연결된 그래프 테스트
        List<List<Integer>> connectedGraph = createSimpleGraph();
        boolean isConnected = isGraphConnected(connectedGraph);
        
        // 비연결 그래프 생성
        List<List<Integer>> disconnectedGraph = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            disconnectedGraph.add(new ArrayList<>());
        }
        disconnectedGraph.get(0).add(1);
        disconnectedGraph.get(1).add(0);
        // 노드 2, 3은 분리됨
        
        boolean isDisconnected = !isGraphConnected(disconnectedGraph);
        
        return isConnected && isDisconnected;
    }
    
    private static boolean isGraphConnected(List<List<Integer>> graph) {
        if (graph.isEmpty()) return true;
        
        boolean[] visited = new boolean[graph.size()];
        dfsRecursive(0, graph, visited, new ArrayList<>());
        
        for (boolean v : visited) {
            if (!v) return false;
        }
        return true;
    }
    
    private static boolean testCycleDetectionUndirected() {
        // 사이클이 있는 그래프: 0-1-2-0
        List<List<Integer>> cycleGraph = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            cycleGraph.add(new ArrayList<>());
        }
        cycleGraph.get(0).add(1); cycleGraph.get(1).add(0);
        cycleGraph.get(1).add(2); cycleGraph.get(2).add(1);
        cycleGraph.get(2).add(0); cycleGraph.get(0).add(2);
        
        // 사이클이 없는 그래프 (트리)
        List<List<Integer>> treeGraph = createSimpleGraph();
        
        return hasCycle(cycleGraph) && !hasCycle(treeGraph);
    }
    
    private static boolean hasCycle(List<List<Integer>> graph) {
        boolean[] visited = new boolean[graph.size()];
        
        for (int i = 0; i < graph.size(); i++) {
            if (!visited[i]) {
                if (hasCycleDFS(i, -1, graph, visited)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private static boolean hasCycleDFS(int node, int parent, List<List<Integer>> graph, boolean[] visited) {
        visited[node] = true;
        
        for (int neighbor : graph.get(node)) {
            if (neighbor == parent) continue;
            
            if (visited[neighbor] || hasCycleDFS(neighbor, node, graph, visited)) {
                return true;
            }
        }
        return false;
    }
    
    private static boolean testPathExists() {
        List<List<Integer>> graph = createSimpleGraph();
        
        return pathExists(graph, 0, 2) && pathExists(graph, 2, 0);
    }
    
    private static boolean pathExists(List<List<Integer>> graph, int start, int end) {
        if (start == end) return true;
        
        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> queue = new LinkedList<>();
        
        visited[start] = true;
        queue.offer(start);
        
        while (!queue.isEmpty()) {
            int node = queue.poll();
            
            for (int neighbor : graph.get(node)) {
                if (neighbor == end) return true;
                
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
        return false;
    }
    
    private static boolean testConnectedComponents() {
        // 2개의 연결 구성 요소를 가진 그래프
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            graph.add(new ArrayList<>());
        }
        
        // 첫 번째 구성 요소: 0-1-2
        graph.get(0).add(1); graph.get(1).add(0);
        graph.get(1).add(2); graph.get(2).add(1);
        
        // 두 번째 구성 요소: 3-4
        graph.get(3).add(4); graph.get(4).add(3);
        
        return countConnectedComponents(graph) == 2;
    }
    
    private static int countConnectedComponents(List<List<Integer>> graph) {
        boolean[] visited = new boolean[graph.size()];
        int count = 0;
        
        for (int i = 0; i < graph.size(); i++) {
            if (!visited[i]) {
                dfsRecursive(i, graph, visited, new ArrayList<>());
                count++;
            }
        }
        return count;
    }
    
    private static boolean testBipartiteGraph() {
        // 이분 그래프 (짝수 사이클)
        List<List<Integer>> bipartite = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            bipartite.add(new ArrayList<>());
        }
        bipartite.get(0).add(1); bipartite.get(1).add(0);
        bipartite.get(1).add(2); bipartite.get(2).add(1);
        bipartite.get(2).add(3); bipartite.get(3).add(2);
        bipartite.get(3).add(0); bipartite.get(0).add(3);
        
        return isBipartite(bipartite);
    }
    
    private static boolean isBipartite(List<List<Integer>> graph) {
        int[] colors = new int[graph.size()];
        Arrays.fill(colors, -1);
        
        for (int i = 0; i < graph.size(); i++) {
            if (colors[i] == -1) {
                if (!colorGraph(i, 0, graph, colors)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    private static boolean colorGraph(int node, int color, List<List<Integer>> graph, int[] colors) {
        colors[node] = color;
        
        for (int neighbor : graph.get(node)) {
            if (colors[neighbor] == color) {
                return false;
            }
            if (colors[neighbor] == -1 && !colorGraph(neighbor, 1 - color, graph, colors)) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean testGraphColoring() {
        List<List<Integer>> graph = createSimpleGraph();
        int[] colors = new int[graph.size()];
        Arrays.fill(colors, -1);
        
        return colorGraph(0, 0, graph, colors);
    }
    
    private static boolean testDirectedVsUndirected() {
        // 무향 그래프에서는 양방향 간선
        List<List<Integer>> undirected = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            undirected.add(new ArrayList<>());
        }
        undirected.get(0).add(1); undirected.get(1).add(0);
        
        // 방향 그래프에서는 단방향 간선
        List<List<Integer>> directed = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            directed.add(new ArrayList<>());
        }
        directed.get(0).add(1); // 0 -> 1만 존재
        
        return undirected.get(1).contains(0) && !directed.get(1).contains(0);
    }
    
    private static boolean testDFSTraversalOrder() {
        List<List<Integer>> graph = createSimpleGraph();
        List<Integer> traversal = new ArrayList<>();
        boolean[] visited = new boolean[graph.size()];
        
        dfsRecursive(0, graph, visited, traversal);
        
        // DFS는 깊이 우선이므로 0에서 시작해서 가능한 한 깊이 들어감
        return traversal.get(0) == 0 && traversal.size() == 3;
    }
    
    private static boolean testBFSTraversalOrder() {
        List<List<Integer>> graph = createSimpleGraph();
        List<Integer> traversal = new ArrayList<>();
        boolean[] visited = new boolean[graph.size()];
        
        Queue<Integer> queue = new LinkedList<>();
        visited[0] = true;
        queue.offer(0);
        
        while (!queue.isEmpty()) {
            int node = queue.poll();
            traversal.add(node);
            
            for (int neighbor : graph.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
        
        // BFS는 레벨별로 탐색
        return traversal.get(0) == 0 && traversal.size() == 3;
    }
    
    private static boolean testGraphDensity() {
        List<List<Integer>> graph = createSimpleGraph();
        
        int vertices = graph.size();
        int edges = 0;
        
        for (int i = 0; i < vertices; i++) {
            edges += graph.get(i).size();
        }
        edges /= 2; // 무향 그래프이므로 2로 나눔
        
        int maxPossibleEdges = vertices * (vertices - 1) / 2;
        double density = (double) edges / maxPossibleEdges;
        
        return density > 0 && density <= 1;
    }
    
    private static boolean testNodeDegree() {
        List<List<Integer>> graph = createSimpleGraph();
        
        // 노드 1의 차수 계산 (연결된 간선의 수)
        int degree = graph.get(1).size();
        
        return degree == 2; // 노드 1은 0, 2와 연결
    }
    
    private static boolean testTimeComplexity() {
        // DFS/BFS의 시간 복잡도는 O(V + E)
        // V: 정점 수, E: 간선 수
        
        int vertices = 100;
        int edges = 200;
        
        // 인접 리스트: O(V + E) 공간, O(V + E) 탐색 시간
        // 인접 행렬: O(V^2) 공간, O(V^2) 탐색 시간
        
        return vertices + edges > vertices && // 일반적으로 E >= V-1 (연결 그래프)
               vertices * vertices > vertices + edges; // 행렬이 더 많은 공간 사용
    }
    
    private static boolean testSpaceComplexity() {
        int vertices = 5;
        
        // 인접 리스트 공간 복잡도 테스트
        List<List<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adjList.add(new ArrayList<>());
        }
        
        // 인접 행렬 공간 복잡도 테스트  
        int[][] adjMatrix = new int[vertices][vertices];
        
        return adjList.size() == vertices && 
               adjMatrix.length == vertices &&
               adjMatrix[0].length == vertices;
    }
    
    // 헬퍼 메소드: 간단한 연결 그래프 생성 (0-1-2)
    private static List<List<Integer>> createSimpleGraph() {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            graph.add(new ArrayList<>());
        }
        
        graph.get(0).add(1);
        graph.get(1).add(0);
        graph.get(1).add(2);
        graph.get(2).add(1);
        
        return graph;
    }
}