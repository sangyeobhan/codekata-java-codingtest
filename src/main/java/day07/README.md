# Day 7: 그래프 (Graphs) 🌐

**📖 교재**: 박상길의 자바 알고리즘 인터뷰 Chapter 12  
**⏰ 목표 학습시간**: 2시간 (개념 30분 + 문제풀이 90분)

## 🎯 학습 목표
- **그래프 표현 방법** (인접 리스트, 인접 행렬) 완전 이해
- **DFS/BFS 탐색 알고리즘** 구현 패턴 체득
- **그래프 기본 문제** 해결 능력 향상
- **자바 컬렉션** 활용한 그래프 구현 숙련

---

## 🧠 핵심 개념 (30분)

### 1. 그래프 표현 방법

#### 인접 리스트 (Adjacency List) - 추천 ⭐
```java
// 노드 수 만큼 ArrayList 생성
List<List<Integer>> graph = new ArrayList<>();
for (int i = 0; i < n; i++) {
    graph.add(new ArrayList<>());
}

// 간선 추가: 0-1, 1-2 무향 그래프
graph.get(0).add(1); graph.get(1).add(0);
graph.get(1).add(2); graph.get(2).add(1);
```

#### 인접 행렬 (Adjacency Matrix)
```java
int[][] matrix = new int[n][n];
matrix[0][1] = matrix[1][0] = 1; // 0-1 간선
matrix[1][2] = matrix[2][1] = 1; // 1-2 간선
```

### 2. DFS (깊이 우선 탐색)

#### 재귀 방식 - 기본 📚
```java
public void dfsRecursive(int node, boolean[] visited, List<List<Integer>> graph) {
    visited[node] = true;
    System.out.print(node + " ");
    
    for (int neighbor : graph.get(node)) {
        if (!visited[neighbor]) {
            dfsRecursive(neighbor, visited, graph);
        }
    }
}
```

#### 반복 방식 (스택 사용)
```java
public void dfsIterative(int start, List<List<Integer>> graph) {
    boolean[] visited = new boolean[graph.size()];
    Stack<Integer> stack = new Stack<>();
    
    stack.push(start);
    
    while (!stack.isEmpty()) {
        int node = stack.pop();
        if (!visited[node]) {
            visited[node] = true;
            System.out.print(node + " ");
            
            for (int neighbor : graph.get(node)) {
                if (!visited[neighbor]) {
                    stack.push(neighbor);
                }
            }
        }
    }
}
```

### 3. BFS (너비 우선 탐색)

#### 큐를 사용한 레벨 순회 📚
```java
public void bfs(int start, List<List<Integer>> graph) {
    boolean[] visited = new boolean[graph.size()];
    Queue<Integer> queue = new LinkedList<>();
    
    visited[start] = true;
    queue.offer(start);
    
    while (!queue.isEmpty()) {
        int node = queue.poll();
        System.out.print(node + " ");
        
        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                visited[neighbor] = true;
                queue.offer(neighbor);
            }
        }
    }
}
```

---

## ⚙️ 자바 문법 포인트

### 필수 컬렉션 사용법
```java
// List<List<Integer>> 인접 리스트
List<List<Integer>> graph = new ArrayList<>();

// Queue<Integer> BFS용
Queue<Integer> queue = new LinkedList<>();
queue.offer(node);    // 추가
Integer node = queue.poll();  // 제거하고 반환

// Stack<Integer> DFS용  
Stack<Integer> stack = new Stack<>();
stack.push(node);     // 추가
Integer node = stack.pop();   // 제거하고 반환

// boolean[] 방문 체크
boolean[] visited = new boolean[n];
Arrays.fill(visited, false); // 기본값이므로 생략 가능
```

---

## 🎯 실습 문제 (90분)

### Problem 1: 섬의 개수 (Number of Islands) ⭐ 쉬움
**파일**: `Problem1.java`  
**소요 시간**: 25분

```java
// 2D 그리드에서 '1'은 육지, '0'은 물
char[][] grid = {
    {'1','1','0','0','0'},
    {'1','1','0','0','0'},
    {'0','0','1','0','0'},
    {'0','0','0','1','1'}
};
// 결과: 3개의 섬
```

**핵심 아이디어**: DFS로 연결된 육지를 모두 방문 처리

### Problem 2: 모든 경로 찾기 (All Paths) ⭐ 쉬움  
**파일**: `Problem2.java`  
**소요 시간**: 30분

```java
// DAG에서 0부터 n-1까지 모든 경로 찾기
int[][] graph = {{1,2},{3},{3},{}};
// 결과: [[0,1,3],[0,2,3]]
```

**핵심 아이디어**: DFS + 백트래킹으로 경로 탐색

### Problem 3: 이분 그래프 판별 ⭐ 쉬움
**파일**: `Problem3.java`  
**소요 시간**: 35분

```java
// 노드를 두 그룹으로 나눌 수 있는지 확인
int[][] graph = {{1,3}, {0,2}, {1,3}, {0,2}};
// 결과: true (0,2 vs 1,3 그룹 가능)
```

**핵심 아이디어**: BFS/DFS + 색칠 알고리즘

---

## 🔧 실행 방법

### 📋 일일 학습 루틴
```bash
# 1. 컴파일 에러 체크 (필수!)
javac -cp src/main/java src/main/java/day07/*.java

# 2. 개념 검증 실행 (assertion 활성화)
java -ea -cp src/main/java day07.Day07Concepts
java -ea -cp src/main/java day07.Day07Syntax  
java -ea -cp src/main/java day07.Day07Methods

# 3. 기본기 연습 문제 풀이
java -cp src/main/java day07.Problem1
java -cp src/main/java day07.Problem2
java -cp src/main/java day07.Problem3

# 4. 전체 빌드 확인
./gradlew build
```

### 🚨 자주 나는 컴파일 에러
```bash
# import 관련
import java.util.*;  // List, ArrayList, Queue, Stack 등

# 제네릭 타입 선언
List<List<Integer>> graph = new ArrayList<>();  // ✅
List<List<Integer>> graph = new ArrayList();    // ❌

# Queue 구현체 
Queue<Integer> queue = new LinkedList<>();      // ✅ 
Queue<Integer> queue = new Queue<>();           // ❌
```

---

## ✅ 학습 체크리스트

### 🧠 개념 이해도 체크
- [ ] **인접 리스트 vs 인접 행렬** 장단점 설명 가능
- [ ] **DFS vs BFS** 차이점과 사용 시기 이해  
- [ ] **시간/공간 복잡도** 계산 가능 (O(V+E))
- [ ] **방문 처리 패턴** 다양한 방법 숙지

### ⚙️ 구현 능력 체크  
- [ ] **`List<List<Integer>>`** 인접 리스트 자유롭게 조작
- [ ] **재귀 DFS** 5분 안에 작성 가능
- [ ] **BFS 큐 패턴** 암기 수준으로 작성
- [ ] **2차원 배열 순회** 4방향/8방향 모두 구현

### 🎯 문제 해결력 체크
- [ ] **연결 구성 요소 개수** 계산 가능  
- [ ] **경로 탐색 + 백트래킹** 구현 가능
- [ ] **그래프 색칠 문제** 해결 가능
- [ ] **사이클 탐지** 기본 로직 이해

---

## 🔥 추가 도전 과제 (시간 여유시)

### 심화 개념
- **위상 정렬** (Topological Sort) 구현
- **강연결 구성 요소** (SCC) 이해
- **최소 신장 트리** (MST) 기본 개념

### 추가 문제
- **단어 사다리** (Word Ladder) 
- **친구 관계 네트워크** (Friend Circles)
- **미로 탈출** (Maze Solver)

---

## 🎯 다음 학습 방향

### Day 8 예고: 최단 경로 (Shortest Path)
- **다익스트라 알고리즘** 구현
- **BFS 최단경로** 활용
- **가중치 그래프** 처리

### 장기 로드맵  
- **Day 7**: 그래프 기초 ← **현재 위치**
- **Day 8**: 최단 경로 알고리즘
- **Day 9**: 트리 순회와 탐색
- **Day 10**: 힙과 우선순위 큐

---

## 💡 학습 팁

### 🧠 개념 암기법
1. **DFS = 깊이 + 스택(재귀)**
2. **BFS = 너비 + 큐**  
3. **인접리스트 = 공간효율 + 간선순회빠름**
4. **인접행렬 = 간선존재확인빠름**

### 🔧 구현 팁
- **방문배열 초기화** 항상 확인
- **큐/스택 empty 체크** 잊지 말기
- **인덱스 범위** 벗어나지 않도록 주의
- **무향그래프는 양방향** 간선 추가

### 🐛 디버깅 팁  
- **그래프 출력** 메소드 활용
- **방문순서 로깅** 으로 동작 확인
- **간단한 테스트케이스**부터 시작

---

**🚀 Day 7 완료 후 상태**: 그래프 기초 마스터, DFS/BFS 자유자재로 구현 가능!