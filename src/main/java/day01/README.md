# Day 1: 문자열 조작 (String Manipulation)
**📖 교재**: 자바 알고리즘 인터뷰 Chapter 6

## 🎯 학습 목표
- 자바에서 문자열 처리의 기본 개념 이해
- String vs StringBuilder vs StringBuffer 차이점 학습
- 문자열 조작 관련 주요 알고리즘 패턴 습득

## 📚 핵심 개념

### 1. 자바 문자열 기초
```java
// String - 불변(Immutable)
String str = "Hello";
str += " World";  // 새로운 객체 생성

// StringBuilder - 가변(Mutable), 단일 스레드
StringBuilder sb = new StringBuilder();
sb.append("Hello").append(" World");

// StringBuffer - 가변(Mutable), 멀티 스레드 안전
StringBuffer sbf = new StringBuffer();
sbf.append("Hello").append(" World");
```

### 2. 주요 String 메소드
- `charAt(int index)`: 특정 위치 문자 반환
- `substring(int start, int end)`: 부분 문자열 추출
- `indexOf(String str)`: 문자열 위치 찾기
- `split(String regex)`: 문자열 분할
- `replace()`, `replaceAll()`: 문자열 치환
- `toCharArray()`: 문자 배열로 변환

### 3. 정규식 기초
```java
// 패턴 매칭
String.matches("\\d+");  // 숫자만 포함
String.replaceAll("[^a-zA-Z]", "");  // 알파벳만 남기기
```

## 🔥 실습 문제

### 문제 1: 유효한 팰린드롬 (Valid Palindrome) ⭐
문자열이 팰린드롬인지 확인하는 함수를 작성하세요.
- 대소문자 구분하지 않음
- 알파벳과 숫자만 고려

**예시:**
```
입력: "A man, a plan, a canal: Panama"
출력: true
```

### 문제 2: 문자열 뒤집기 (Reverse String) ⭐
문자 배열을 제자리에서 뒤집는 함수를 작성하세요.

**예시:**
```
입력: ['h','e','l','l','o']
출력: ['o','l','l','e','h']
```

### 문제 3: 로그 파일 재정렬 (Reorder Log Files) ⭐⭐
로그를 다음 규칙에 따라 재정렬하세요:
1. 문자 로그가 숫자 로그보다 앞에 옴
2. 문자 로그는 내용 순으로 정렬
3. 숫자 로그는 입력 순서 유지

### 문제 4: 가장 흔한 단어 (Most Common Word) ⭐
금지된 단어를 제외하고 가장 자주 등장하는 단어를 찾으세요.

### 문제 5: 그룹 애너그램 (Group Anagrams) ⭐⭐
애너그램끼리 그룹화하는 함수를 작성하세요.

## ✅ 체크리스트
- [ ] String 불변성 이해
- [ ] StringBuilder 활용법 습득
- [ ] 문자열 조작 기본 메소드 숙지
- [ ] 정규식 기초 패턴 학습
- [ ] 팰린드롬 검증 로직 구현
- [ ] 문자열 뒤집기 알고리즘 구현
- [ ] 복잡한 문자열 파싱 문제 해결

## 🚀 다음 단계
Day 2에서는 배열(Arrays) 조작에 대해 학습합니다.