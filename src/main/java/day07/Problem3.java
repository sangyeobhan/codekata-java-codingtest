package day07;

import java.util.*;

/**
 * Problem 3: 이분 그래프 판별 (Is Graph Bipartite) ⭐ 쉬움
 * 
 * 문제: 주어진 무향 그래프가 이분 그래프인지 판별하시오.
 *       이분 그래프란 그래프의 정점을 두 개의 집합으로 분할할 수 있고,
 *       같은 집합에 속한 정점들끼리는 간선으로 연결되지 않은 그래프이다.
 *       즉, 모든 간선은 서로 다른 집합의 정점들을 연결한다.
 * 
 * 예시:
 * graph = [[1,3], [0,2], [1,3], [0,2]]
 * 결과: true (0,2를 한 그룹, 1,3을 다른 그룹으로 분할 가능)
 * 
 * graph = [[1,2,3], [0,2], [0,1,3], [0,2]]
 * 결과: false (홀수 길이 사이클 존재)
 */
public class Problem3 {
    
    public static void main(String[] args) {
        System.out.println("=== Problem 3: 이분 그래프 판별 ===");
        
        // 테스트 케이스 1: 이분 그래프 (사각형)
        int[][] graph1 = {{1,3}, {0,2}, {1,3}, {0,2}};
        boolean result1 = isBipartite(graph1);
        System.out.println("테스트 1 결과: " + result1 + " (예상: true)");
        assert result1 == true : "테스트 1 실패";
        
        // 테스트 케이스 2: 이분 그래프가 아님 (삼각형)
        int[][] graph2 = {{1,2,3}, {0,2}, {0,1,3}, {0,2}};
        boolean result2 = isBipartite(graph2);
        System.out.println("테스트 2 결과: " + result2 + " (예상: false)");
        assert result2 == false : "테스트 2 실패";
        
        // 테스트 케이스 3: 단순한 이분 그래프 (직선)
        int[][] graph3 = {{1}, {0,2}, {1}};
        boolean result3 = isBipartite(graph3);
        System.out.println("테스트 3 결과: " + result3 + " (예상: true)");
        assert result3 == true : "테스트 3 실패";
        
        // 테스트 케이스 4: 홀수 사이클 (5각형)
        int[][] graph4 = {{1,4}, {0,2}, {1,3}, {2,4}, {3,0}};
        boolean result4 = isBipartite(graph4);
        System.out.println("테스트 4 결과: " + result4 + " (예상: false)");
        assert result4 == false : "테스트 4 실패";
        
        // 테스트 케이스 5: 연결되지 않은 그래프
        int[][] graph5 = {{1}, {0}, {3}, {2}};
        boolean result5 = isBipartite(graph5);
        System.out.println("테스트 5 결과: " + result5 + " (예상: true)");
        assert result5 == true : "테스트 5 실패";
        
        // 테스트 케이스 6: 빈 그래프 (모든 노드가 독립)
        int[][] graph6 = {{}, {}, {}};
        boolean result6 = isBipartite(graph6);
        System.out.println("테스트 6 결과: " + result6 + " (예상: true)");
        assert result6 == true : "테스트 6 실패";
        
        System.out.println("✅ 모든 테스트 통과!");
        
        // 추가 설명
        System.out.println("\n📖 알고리즘 설명:");
        System.out.println("1. 그래프 색칠 문제로 접근 - 인접한 노드는 다른 색으로 칠함");
        System.out.println("2. BFS/DFS를 사용해 노드를 두 가지 색(0, 1)으로 칠함");
        System.out.println("3. 인접한 노드가 같은 색이면 이분 그래프가 아님");
        System.out.println("4. 모든 연결 구성 요소를 확인해야 함");
        System.out.println("5. 시간복잡도: O(V+E), 공간복잡도: O(V)");
    }
    
    /**
     * 방법 1: BFS를 사용한 이분 그래프 판별
     * @param graph 인접 리스트로 표현된 무향 그래프
     * @return 이분 그래프 여부
     */
    public static boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] colors = new int[n];
        Arrays.fill(colors, -1); // -1: 아직 칠하지 않음, 0: 첫 번째 색, 1: 두 번째 색
        
        // 모든 연결 구성 요소를 확인
        for (int i = 0; i < n; i++) {
            if (colors[i] == -1) {
                if (!bfsColoring(graph, i, colors)) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    /**
     * BFS를 사용한 그래프 색칠
     */
    private static boolean bfsColoring(int[][] graph, int start, int[] colors) {
        Queue<Integer> queue = new LinkedList<>();
        colors[start] = 0; // 시작 노드를 첫 번째 색으로 칠함
        queue.offer(start);
        
        while (!queue.isEmpty()) {
            int node = queue.poll();
            
            // 현재 노드의 모든 이웃 확인
            for (int neighbor : graph[node]) {
                if (colors[neighbor] == -1) {
                    // 아직 칠하지 않은 노드: 현재 노드와 다른 색으로 칠함
                    colors[neighbor] = 1 - colors[node];
                    queue.offer(neighbor);
                } else if (colors[neighbor] == colors[node]) {
                    // 이미 칠해진 노드가 같은 색이면 이분 그래프가 아님
                    return false;
                }
            }
        }
        
        return true;
    }
    
    /**
     * 방법 2: DFS를 사용한 이분 그래프 판별
     */
    public static boolean isBipartiteDFS(int[][] graph) {
        int n = graph.length;
        int[] colors = new int[n];
        Arrays.fill(colors, -1);
        
        // 모든 연결 구성 요소를 확인
        for (int i = 0; i < n; i++) {
            if (colors[i] == -1) {
                if (!dfsColoring(graph, i, 0, colors)) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    /**
     * DFS를 사용한 그래프 색칠
     */
    private static boolean dfsColoring(int[][] graph, int node, int color, int[] colors) {
        colors[node] = color;
        
        // 모든 이웃 노드 확인
        for (int neighbor : graph[node]) {
            if (colors[neighbor] == color) {
                // 같은 색이면 이분 그래프가 아님
                return false;
            }
            if (colors[neighbor] == -1 && !dfsColoring(graph, neighbor, 1 - color, colors)) {
                // 아직 칠하지 않은 노드를 다른 색으로 칠하는데 실패
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * 방법 3: Union-Find를 사용한 이분 그래프 판별
     * (고급 방법 - 참고용)
     */
    public static boolean isBipartiteUnionFind(int[][] graph) {
        int n = graph.length;
        UnionFind uf = new UnionFind(2 * n); // 각 노드마다 두 개의 버전 생성
        
        for (int i = 0; i < n; i++) {
            for (int neighbor : graph[i]) {
                // i와 neighbor가 같은 집합에 있으면 이분 그래프가 아님
                if (uf.isConnected(i, neighbor)) {
                    return false;
                }
                // i를 neighbor의 반대 그룹과 연결
                uf.union(i, neighbor + n);
                uf.union(i + n, neighbor);
            }
        }
        
        return true;
    }
    
    /**
     * Union-Find 자료구조 (참고용)
     */
    static class UnionFind {
        private int[] parent;
        
        public UnionFind(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }
        
        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }
        
        public void union(int x, int y) {
            parent[find(x)] = find(y);
        }
        
        public boolean isConnected(int x, int y) {
            return find(x) == find(y);
        }
    }
    
    /**
     * 그래프의 색칠 결과를 출력하는 헬퍼 메소드
     */
    public static void printColoring(int[][] graph) {
        int[] colors = new int[graph.length];
        Arrays.fill(colors, -1);
        
        boolean isBipartite = true;
        
        for (int i = 0; i < graph.length; i++) {
            if (colors[i] == -1) {
                if (!bfsColoring(graph, i, colors)) {
                    isBipartite = false;
                    break;
                }
            }
        }
        
        System.out.println("그래프 색칠 결과:");
        System.out.println("이분 그래프: " + isBipartite);
        
        if (isBipartite) {
            System.out.print("그룹 A: ");
            for (int i = 0; i < colors.length; i++) {
                if (colors[i] == 0) System.out.print(i + " ");
            }
            System.out.println();
            
            System.out.print("그룹 B: ");
            for (int i = 0; i < colors.length; i++) {
                if (colors[i] == 1) System.out.print(i + " ");
            }
            System.out.println();
        }
        
        System.out.println();
    }
}