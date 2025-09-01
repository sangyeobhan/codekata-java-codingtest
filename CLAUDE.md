# 🚀 자바 코테 카타 14일 완주 가이드

박상길의 "자바 알고리즘 인터뷰 with 코틀린" 교재 **준비 단계** 연습 프로그램

> ⚡ **중요**: 이 레포지토리는 박상길 교재의 102문제를 본격적으로 풀기 전에, 
> 자바 문법과 알고리즘 개념들을 손에 익히기 위한 **사전 준비 과정**입니다.

---

## 📋 14일 마스터플랜

### 🎯 목표
- **박상길 교재를 본격적으로 풀기 전 준비 단계**로 기본기 완전 정복
- **자주 까먹는 자바 문법**과 **컬렉션 프레임워크**를 손에 익히는 연습
- **핵심 개념과 패턴**을 체득한 후 실제 교재 102문제에 도전할 수 있는 실력 구축

### 📚 교재 챕터별 일정

| 일차 | 주제 | 교재 챕터 | 핵심 학습 내용 | 상태 |
|------|------|-----------|----------------|------|
| **Day 1** | 문자열 조작 | Ch 6 | String, StringBuilder, 정규식, 팰린드롬 | 🔄 |
| **Day 2** | 배열 | Ch 7 | Arrays 클래스, 투 포인터, 슬라이딩 윈도우 | 🔄 |
| **Day 3** | 연결 리스트 | Ch 8 | ListNode, 투 포인터, 순환 탐지 | ⏸️ |
| **Day 4** | 스택, 큐 | Ch 9 | Stack, Queue, Deque 인터페이스 활용 | ⏸️ |
| **Day 5** | 데크, 우선순위 큐 | Ch 10 | ArrayDeque, PriorityQueue, 힙 구조 | 🔄 |
| **Day 6** | 해시 테이블 | Ch 11 | HashMap, TreeMap, 빈도 계산 패턴 | ⏸️ |
| **Day 7** | 그래프 | Ch 12 | 인접리스트, DFS/BFS 기본 | ⏸️ |
| **Day 8** | 최단 경로 | Ch 13 | 다익스트라, BFS 최단경로 | ⏸️ |
| **Day 9** | 트리 | Ch 14 | TreeNode, 순회, BST | ⏸️ |
| **Day 10** | 힙 | Ch 15 | 최대힙, 최소힙, 힙정렬 | ⏸️ |
| **Day 11** | 트라이 + 정렬 | Ch 16, 17 | Trie, Comparator, 커스텀 정렬 | 🔄 |
| **Day 12** | 이진탐색 + 비트 | Ch 18, 19 | Binary Search, 비트 연산 | ⏸️ |
| **Day 13** | 고급 패턴 | Ch 20, 21, 22 | 슬라이딩 윈도우, 그리디, 분할정복 | ⏸️ |
| **Day 14** | 동적계획법 + 실전 | Ch 23 + 부록 | DP, 카카오 문제 | ⏸️ |

**범례**: ✅ 완료 | 🔄 진행중 | ⏸️ 대기

---

## 🏗️ 각 Day별 구성 요소

### 📁 파일 구조 (Day별 동일)
```
dayXX/
├── README.md              # 📖 학습 가이드
├── DayXXConcepts.java      # 🧠 핵심 개념 검증 (15-20문제)
├── DayXXSyntax.java        # ⚙️ 자바 문법 연습 (15-18문제)  
├── DayXXMethods.java       # 🔧 메소드 활용 연습 (15-18문제)
├── Problem1.java           # 🎯 기본기 연습 문제 1 (⭐ 쉬움)
├── Problem2.java           # 🎯 기본기 연습 문제 2 (⭐ 쉬움)
└── Problem3.java           # 🎯 기본기 연습 문제 3 (⭐ 쉬움)
```

> 💡 **연습 문제 특징**: **모두 쉬운 기본기 문제**로만 구성
> - ⭐ 쉬움: 자바 문법과 기본 개념만 확인하는 수준
> - 어려운 문제는 **박상길 교재에서 별도로 진행**

### ⏰ 학습 시간표 (총 2시간)
```
📚 30분: 개념 익히기
├── DayXXConcepts.java 실행 (assert 검증)
├── DayXXSyntax.java 실행 (문법 숙련)  
└── DayXXMethods.java 실행 (메소드 체득)

🎯 90분: 쉬운 기본기 연습 문제 풀이
├── 60분: 개념 확인용 쉬운 문제 3-4개 해결
└── 30분: 자바 문법 복습 (부담 없는 난이도)

🔍 필수 확인 사항
├── javac -cp src/main/java src/main/java/dayXX/*.java (컴파일 에러 없는지 확인)
├── java -ea -cp src/main/java dayXX.DayXXConcepts (assertion 통과)
├── java -ea -cp src/main/java dayXX.DayXXSyntax (문법 테스트 통과)
└── java -ea -cp src/main/java dayXX.DayXXMethods (메소드 테스트 통과)
```

---

## 📝 Day별 상세 학습 계획

### Day 1: 문자열 조작 (String Manipulation)
**🎯 목표**: 자바 문자열 처리의 모든 것
- **핵심 개념**: String 불변성, StringBuilder, 정규식
- **자바 문법**: 문자열 선언, 비교, 조작 메소드
- **메소드 활용**: charAt, substring, split, replace 계열
- **기본기 문제**: 팰린드롬 검증, 문자열 뒤집기, 애너그램 확인 (⭐ 쉬움)

### Day 2: 배열 (Arrays)  
**🎯 목표**: 배열과 Arrays 클래스 완전 정복
- **핵심 개념**: 투 포인터, 슬라이딩 윈도우, 배열 회전
- **자바 문법**: 배열 선언, 다차원 배열, 참조 vs 복사
- **메소드 활용**: Arrays.sort, binarySearch, copyOf, fill
- **기본기 문제**: 두 수의 합, 배열 회전, 중복 제거 (⭐ 쉬움)

### Day 3: 연결 리스트 (Linked Lists)
**🎯 목표**: 포인터 조작과 연결 리스트 패턴
- **핵심 개념**: ListNode, 투 포인터(slow/fast), 순환 탐지
- **자바 문법**: 클래스 정의, 참조 변수, null 처리
- **메소드 활용**: 노드 생성, 삽입, 삭제, 순회
- **기본기 문제**: 리스트 뒤집기, 두 리스트 병합, 중간 노드 찾기 (⭐ 쉬움)

### Day 4: 스택과 큐 (Stacks and Queues)
**🎯 목표**: LIFO/FIFO 자료구조 활용
- **핵심 개념**: Stack, Queue, Deque 인터페이스 차이점
- **자바 문법**: 인터페이스 구현, 제네릭 타입
- **메소드 활용**: push/pop, offer/poll, peek
- **실전 문제**: 유효한 괄호, 스택으로 큐 구현, 일일 온도

### Day 5: 데크와 우선순위 큐 (Deque and Priority Queue) 
**🎯 목표**: 고급 큐 자료구조와 힙
- **핵심 개념**: ArrayDeque, PriorityQueue, 힙 구조
- **자바 문법**: Comparator 작성, 람다식
- **메소드 활용**: addFirst/Last, Comparator.comparing
- **실전 문제**: 슬라이딩 윈도우 최댓값, K번째 큰 수, Top K 빈도

### Day 6: 해시 테이블 (Hash Tables)
**🎯 목표**: 해싱과 빈도 계산 마스터  
- **핵심 개념**: HashMap, TreeMap, 충돌 해결
- **자바 문법**: Map 인터페이스, entrySet, keySet
- **메소드 활용**: put, get, getOrDefault, computeIfAbsent
- **실전 문제**: 두 수의 합, 애너그램 그룹, 빈도 계산

### Day 7: 그래프 (Graphs)
**🎯 목표**: 그래프 표현과 기본 탐색
- **핵심 개념**: 인접 리스트, 인접 행렬, DFS/BFS
- **자바 문법**: List<List<Integer>>, 2차원 배열
- **메소드 활용**: 재귀, Stack, Queue 활용 탐색
- **실전 문제**: 섬의 개수, 모든 경로, 이분 그래프

### Day 8: 최단 경로 (Shortest Path)
**🎯 목표**: 최단 경로 알고리즘 구현
- **핵심 개념**: BFS 최단경로, 다익스트라 기본
- **자바 문법**: PriorityQueue와 배열 조합
- **메소드 활용**: 거리 배열, 방문 체크
- **실전 문제**: 미로 탈출, 네트워크 지연시간

### Day 9: 트리 (Trees)
**🎯 목표**: 이진 트리와 순회 알고리즘
- **핵심 개념**: TreeNode, 전위/중위/후위 순회, BST
- **자바 문법**: 재귀 호출, null 체크
- **메소드 활용**: 트리 순회, 높이 계산, 경로 탐색
- **실전 문제**: 트리 순회, 최대 깊이, 경로의 합

### Day 10: 힙 (Heaps)
**🎯 목표**: 힙 자료구조와 힙 정렬
- **핵심 개념**: 최대힙, 최소힙, 힙 성질
- **자바 문법**: PriorityQueue 심화, Comparator
- **메소드 활용**: heapify, 힙 정렬 구현
- **실전 문제**: 배열에서 K번째 큰 수, 힙 정렬

### Day 11: 트라이와 정렬 (Trie and Sorting)
**🎯 목표**: 문자열 검색과 고급 정렬
- **핵심 개념**: Trie 구조, Comparator 체이닝
- **자바 문법**: 중첩 클래스, 메소드 참조
- **메소드 활용**: Comparator.comparing().thenComparing()
- **실전 문제**: 단어 검색, 다중 조건 정렬

### Day 12: 이진 탐색과 비트 조작 (Binary Search and Bit Manipulation)
**🎯 목표**: 로그 시간 탐색과 비트 연산
- **핵심 개념**: 이진 탐색 변형, 비트 마스킹
- **자바 문법**: 비트 연산자, 시프트 연산
- **메소드 활용**: Arrays.binarySearch, 매개변수 탐색
- **실전 문제**: 회전 배열 탐색, 비트 카운팅

### Day 13: 고급 패턴 (Advanced Patterns)  
**🎯 목표**: 슬라이딩 윈도우, 그리디, 분할정복
- **핵심 개념**: 윈도우 기법, 그리디 선택, 재귀 분할
- **자바 문법**: Stream API, 함수형 인터페이스
- **메소드 활용**: 윈도우 이동, 최적해 선택
- **실전 문제**: 최장 부분 문자열, 활동 선택, 병합 정렬

### Day 14: 동적 계획법과 실전 종합 (DP and Final Practice)
**🎯 목표**: DP와 카카오 실전 문제
- **핵심 개념**: 메모이제이션, 타뷸레이션, 상태 전이
- **자바 문법**: 2차원 배열, Map을 이용한 캐싱  
- **메소드 활용**: 점화식 구현, 경계 처리
- **실전 문제**: 피보나치, 계단 오르기, 카카오 기출

---

## 🔧 실행 명령어 모음

### 📋 일일 학습 루틴
```bash
# 1. 컴파일 에러 체크 (필수 첫 단계!)
javac -cp src/main/java src/main/java/day01/*.java

# 2. 개념 검증 (assertion 활성화 필수!)
java -ea -cp src/main/java day01.Day01Concepts
java -ea -cp src/main/java day01.Day01Syntax
java -ea -cp src/main/java day01.Day01Methods

# 3. 기본기 연습 문제 풀이
java -cp src/main/java day01.ValidPalindrome
java -cp src/main/java day01.ReverseString
java -cp src/main/java day01.GroupAnagrams

# 4. 전체 빌드 확인
./gradlew build

# 5. 다음 날 준비
ls src/main/java/day02/
```

### 🚨 컴파일 에러 해결 가이드
```bash
# 1. 개별 파일 컴파일 에러 확인
javac -cp src/main/java src/main/java/day01/Day01Concepts.java

# 2. 전체 Day 컴파일 에러 확인
javac -cp src/main/java src/main/java/day01/*.java

# 3. 패키지 경로 문제 시
cd src/main/java && java -ea day01.Day01Concepts

# 4. import 문제 시 - 사용하지 않는 import 제거
# 5. 클래스명과 파일명 일치 확인
```

> 🔥 **중요**: 각 Day 구현할 때마다 반드시 컴파일 에러 체크부터 시작!

---

## ✅ 진행 체크리스트

### 🏁 전체 진행 상황
- [ ] **Day 1** - 문자열 조작 (진행중 🔄)
- [ ] **Day 2** - 배열 (진행중 🔄)  
- [ ] **Day 3** - 연결 리스트
- [ ] **Day 4** - 스택, 큐
- [ ] **Day 5** - 데크, 우선순위 큐 (부분완료 🔄)
- [ ] **Day 6** - 해시 테이블
- [ ] **Day 7** - 그래프  
- [ ] **Day 8** - 최단 경로
- [ ] **Day 9** - 트리
- [ ] **Day 10** - 힙
- [ ] **Day 11** - 트라이, 정렬 (부분완료 🔄)
- [ ] **Day 12** - 이진탐색, 비트조작
- [ ] **Day 13** - 고급 패턴
- [ ] **Day 14** - 동적계획법, 실전

### 🔨 각 Day 구현 시 필수 체크사항
- [ ] **컴파일 에러 0개**: `javac -cp src/main/java src/main/java/dayXX/*.java`
- [ ] **import 문 정리**: 불필요한 import 제거
- [ ] **패키지 경로 통일**: `package dayXX;` 정확히 명시
- [ ] **assertion 테스트 통과**: 모든 개념/문법/메소드 파일에서 100% 통과
- [ ] **실행 가능한 main 메소드**: 각 파일별로 독립 실행 가능

> ⚠️ **경고**: 컴파일 에러가 하나라도 있으면 해당 Day는 미완성으로 간주!

---

## 🎉 완주 후 기대 효과

### 💪 준비 완료 상태
- ✅ 자바 컬렉션 프레임워크 완전 정복
- ✅ 기본 알고리즘 패턴 체득  
- ✅ 시간복잡도 분석 능력 향상
- ✅ **박상길 교재 도전 준비 완료!**

### 📈 학습 단계별 진행
- **현재 단계**: 기본기 다지기 (14일 카타) 📚
- **다음 단계**: 박상길 교재 102문제 도전 💪
- **최종 목표**: 실전 코딩테스트 완전 정복 🏆

### 🚀 학습 로드맵
1. **14일 기본기 카타 완주** ← 현재 위치 (쉬운 문제만)
2. **박상길 교재 102문제 풀이** ← 별도 진행 (어려운 문제)
3. **실전 코딩테스트 도전**

> 📝 **중요**: 이 카타는 1단계만! 어려운 문제는 교재에서 따로 풉니다.

---

**🚀 지금 바로 시작하세요! Day 1부터 차근차근 따라하면 14일 후 완전히 달라진 자신을 만날 수 있습니다!**

---

*📝 이 문서는 학습 진행에 따라 지속적으로 업데이트됩니다.*