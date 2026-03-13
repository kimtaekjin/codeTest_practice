import sys

input = sys.stdin.readline  # 빠른 입력
N = int(input())
numbers = [int(input()) for _ in range(N)]
numbers.sort()  # 오름차순 정렬

for num in numbers:
    print(num)


# 파이썬 내장함수 sys를 사용하여 input을 받아 실행속도를 향상시킨다.