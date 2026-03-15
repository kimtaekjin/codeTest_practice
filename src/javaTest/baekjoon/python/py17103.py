import sys
input = sys.stdin.readline

# 1) 1,000,000까지 소수 판별
MAX = 1000000
prime = [True] * (MAX + 1)
prime[0] = prime[1] = False

for i in range(2, int(MAX ** 0.5) + 1):
    if prime[i]:
        for j in range(i * i, MAX + 1, i):
            prime[j] = False

# 2) 테스트 케이스 처리
T = int(input())
for _ in range(T):
    n = int(input())
    count = 0

    # i + (n - i) = n
    for i in range(2, (n // 2) + 1):
        if prime[i] and prime[n - i]:
            count += 1

    print(count)