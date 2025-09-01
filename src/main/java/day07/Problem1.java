package day07;

/**
 * Problem 1: 섬의 개수 (Number of Islands) ⭐ 쉬움
 * 
 * 문제: 2D 그리드에서 '1'은 육지, '0'은 물을 나타낸다.
 *       인접한 육지들은 하나의 섬을 이룬다. (상하좌우만 인접)
 *       전체 섬의 개수를 구하시오.
 * 
 * 예시:
 * [["1","1","1","1","0"],
 *  ["1","1","0","1","0"], 
 *  ["1","1","0","0","0"],
 *  ["0","0","0","0","0"]]
 * 결과: 1 (하나의 큰 섬)
 * 
 * [["1","1","0","0","0"],
 *  ["1","1","0","0","0"],
 *  ["0","0","1","0","0"],
 *  ["0","0","0","1","1"]]
 * 결과: 3 (세 개의 섬)
 */
public class Problem1 {
    
    public static void main(String[] args) {
        System.out.println("=== Problem 1: 섬의 개수 ===");
        
        // 테스트 케이스 1: 하나의 큰 섬
        char[][] grid1 = {
            {'1','1','1','1','0'},
            {'1','1','0','1','0'},
            {'1','1','0','0','0'},
            {'0','0','0','0','0'}
        };
        
        int result1 = numIslands(grid1);
        System.out.println("테스트 1 결과: " + result1 + " (예상: 1)");
        assert result1 == 1 : "테스트 1 실패";
        
        // 테스트 케이스 2: 세 개의 섬
        char[][] grid2 = {
            {'1','1','0','0','0'},
            {'1','1','0','0','0'},
            {'0','0','1','0','0'},
            {'0','0','0','1','1'}
        };
        
        int result2 = numIslands(grid2);
        System.out.println("테스트 2 결과: " + result2 + " (예상: 3)");
        assert result2 == 3 : "테스트 2 실패";
        
        // 테스트 케이스 3: 섬이 없는 경우
        char[][] grid3 = {
            {'0','0','0'},
            {'0','0','0'}
        };
        
        int result3 = numIslands(grid3);
        System.out.println("테스트 3 결과: " + result3 + " (예상: 0)");
        assert result3 == 0 : "테스트 3 실패";
        
        // 테스트 케이스 4: 모두 섬인 경우  
        char[][] grid4 = {
            {'1','1'},
            {'1','1'}
        };
        
        int result4 = numIslands(grid4);
        System.out.println("테스트 4 결과: " + result4 + " (예상: 1)");
        assert result4 == 1 : "테스트 4 실패";
        
        // 테스트 케이스 5: 각각 떨어진 섬들
        char[][] grid5 = {
            {'1','0','1','0','1'},
            {'0','0','0','0','0'},
            {'1','0','1','0','1'}
        };
        
        int result5 = numIslands(grid5);
        System.out.println("테스트 5 결과: " + result5 + " (예상: 6)");
        assert result5 == 6 : "테스트 5 실패";
        
        System.out.println("✅ 모든 테스트 통과!");
        
        // 추가 설명
        System.out.println("\n📖 알고리즘 설명:");
        System.out.println("1. 2D 그리드를 순회하면서 '1'을 만나면 새로운 섬 발견");
        System.out.println("2. DFS를 사용해 연결된 모든 육지('1')를 '0'으로 변경 (방문 처리)"); 
        System.out.println("3. 섬 개수를 1 증가시키고 다음 위치로 이동");
        System.out.println("4. 시간복잡도: O(m×n), 공간복잡도: O(m×n) [재귀 스택]");
    }
    
    /**
     * 2D 그리드에서 섬의 개수를 계산
     * @param grid 2D 문자 배열 ('1': 육지, '0': 물)
     * @return 섬의 개수
     */
    public static int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        
        int rows = grid.length;
        int cols = grid[0].length;
        int islandCount = 0;
        
        // 모든 위치를 순회
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // 육지('1')를 발견하면 새로운 섬
                if (grid[i][j] == '1') {
                    islandCount++;
                    // DFS로 연결된 모든 육지를 방문 처리
                    dfs(grid, i, j, rows, cols);
                }
            }
        }
        
        return islandCount;
    }
    
    /**
     * DFS를 사용해 연결된 모든 육지를 방문 처리
     * @param grid 2D 그리드
     * @param row 현재 행
     * @param col 현재 열  
     * @param rows 총 행 수
     * @param cols 총 열 수
     */
    private static void dfs(char[][] grid, int row, int col, int rows, int cols) {
        // 경계를 벗어나거나 물('0')이면 종료
        if (row < 0 || row >= rows || col < 0 || col >= cols || grid[row][col] == '0') {
            return;
        }
        
        // 현재 육지를 방문 처리 ('1' → '0')
        grid[row][col] = '0';
        
        // 상하좌우 4방향으로 DFS 탐색
        dfs(grid, row - 1, col, rows, cols); // 위
        dfs(grid, row + 1, col, rows, cols); // 아래  
        dfs(grid, row, col - 1, rows, cols); // 왼쪽
        dfs(grid, row, col + 1, rows, cols); // 오른쪽
    }
    
    /**
     * 그리드를 출력하는 헬퍼 메소드 (디버깅용)
     */
    public static void printGrid(char[][] grid) {
        System.out.println("Grid:");
        for (char[] row : grid) {
            for (char cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}