# 🚀 자바 알고리즘 인터뷰 카타 (14일 완성)

박상길의 "자바 알고리즘 인터뷰 with 코틀린" 책을 기반으로 한 14일 코딩테스트 준비 프로그램

## 📅 14일 스케줄 개요

| 일차 | 주제 | 챕터 | 핵심 학습 내용 | 상태 |
|------|------|-------|----------------|------|
| Day 1-2 | 문자열 + 배열 | Ch 6, 7 | String, StringBuilder, 배열 조작, 투 포인터 | ⏸️ |
| Day 3-4 | 연결리스트 + 스택/큐 | Ch 8, 9 | LinkedList, Stack, Queue 구현 및 활용 | ⏸️ |
| Day 5-6 | 데크/우선순위큐 + 해시테이블 | Ch 10, 11 | ArrayDeque, PriorityQueue, HashMap 패턴 | ⏸️ |
| Day 7-8 | 그래프 + DFS/BFS | Ch 12, 13 | 그래프 표현, 탐색 알고리즘, 최단 경로 | ⏸️ |
| Day 9-10 | 트리 + 힙 | Ch 14, 15 | 이진트리, BST, 힙 구조 | ⏸️ |
| Day 11 | 정렬 + 이진탐색 | Ch 17, 18 | Comparator 활용, 이진탐색 변형 | ⏸️ |
| Day 12 | 고급패턴 1 | Ch 20, 21 | 슬라이딩 윈도우, 그리디 알고리즘 | ⏸️ |
| Day 13 | 고급패턴 2 | Ch 22, 23 | 분할 정복, 동적 계획법 | ⏸️ |
| Day 14 | 실전 종합 | 부록 | 카카오 문제, 복합 패턴 활용 | ⏸️ |

## 📂 프로젝트 구조

```
src/main/java/
├── templates/          # 재사용 가능한 알고리즘 템플릿
├── utils/             # 공통 유틸리티 클래스
├── day01/             # Day 1: 문자열 조작
│   ├── README.md          # 학습 가이드
│   ├── ValidPalindrome.java    # 실습 문제
│   ├── ReverseString.java      # 실습 문제
│   ├── GroupAnagrams.java      # 실습 문제
│   ├── Day01Concepts.java      # 핵심 개념 연습 (20문제)
│   ├── Day01Syntax.java        # 자바 문법 연습 (18문제)
│   └── Day01Methods.java       # 메소드 활용 연습 (18문제)
├── day02/             # Day 2: 배열
│   ├── README.md          # 학습 가이드
│   ├── TwoSum.java           # 실습 문제
│   ├── TrappingRainWater.java # 실습 문제
│   ├── ThreeSum.java         # 실습 문제
│   ├── Day02Concepts.java    # 배열 개념 연습 (20문제)
│   └── Day02Methods.java     # Arrays 클래스 연습 (18문제)
├── day03/             # Day 3: 연결 리스트
├── day04/             # Day 4: 스택, 큐
├── day05/             # Day 5: 데크, 우선순위 큐
│   └── Day05Concepts.java    # 데크/우선순위큐 개념 (15문제)
├── day06/             # Day 6: 해시 테이블
├── day07/             # Day 7: 그래프 기초
├── day08/             # Day 8: DFS, BFS, 최단 경로
├── day09/             # Day 9: 트리
├── day10/             # Day 10: 힙
├── day11/             # Day 11: 정렬, 이진 탐색
│   └── Day11Concepts.java    # 정렬/이진탐색 개념 (15문제)
├── day12/             # Day 12: 슬라이딩 윈도우, 그리디
├── day13/             # Day 13: 분할 정복, 동적 계획법
└── day14/             # Day 14: 실전 종합
```

## 🎯 각 일차별 학습 방식 (2시간)

### 📋 3단계 학습 시스템

**30분: 개념 익히기**
- `DayXXConcepts.java` 실행으로 핵심 개념 검증
- `DayXXSyntax.java` 실행으로 자바 문법 숙련
- `DayXXMethods.java` 실행으로 메소드 활용법 체득

**60분: 실전 문제 풀이**
- README.md의 단계별 연습 문제 해결
- 카타 형태의 TDD 방식 연습 
- 빈 템플릿에서 시작해서 해답과 비교

**30분: 복습 및 정리**
- assert 테스트로 이해도 검증
- 시간복잡도 분석 및 최적화
- 다음 날 연계 내용 미리보기

## 🔧 실행 방법

```bash
# 프로젝트 빌드
./gradlew build

# 개념 연습 실행 (assertion 활성화)
java -ea src/main/java/day01/Day01Concepts.java
java -ea src/main/java/day01/Day01Syntax.java
java -ea src/main/java/day01/Day01Methods.java

# 실전 문제 실행
java src/main/java/day01/ValidPalindrome.java
java src/main/java/day02/TwoSum.java

# 전체 테스트 (JUnit 방식)
./gradlew test
```

### 💡 학습 팁
- **assertion 활성화** (`-ea` 플래그)로 개념 검증
- **한 번에 하나씩** 문제를 해결하며 단계별 학습
- **해답 보기 전에** 충분히 고민해보기
- **시간 측정**으로 실전 감각 기르기

## 📚 참고 자료

- 📖 **교재**: 자바 알고리즘 인터뷰 with 코틀린 (박상길 저)
- 🔗 **GitHub**: [onlybooks/java-algorithm-interview](https://github.com/onlybooks/java-algorithm-interview)
- ⏰ **학습 시간**: 하루 2시간 × 14일 = 총 28시간

---

**진행 상황을 체크하면서 꾸준히 학습하세요! 💪**