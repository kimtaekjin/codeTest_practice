import sys
import math

input = sys.stdin.readline

n = int(input())
trees = [int(input()) for _ in range(n)]
trees.sort()  # 좌표 정렬

# 1. 인접 나무 거리 계산
distances = []
for i in range(1, n):
    distances.append(trees[i] - trees[i-1])

# 2. 거리들의 GCD 계산
g = distances[0]
for d in distances[1:]:
    g = math.gcd(g, d)

# 3. 추가 심어야 하는 나무 계산
answer = 0
for d in distances:
    answer += d // g - 1

print(answer)