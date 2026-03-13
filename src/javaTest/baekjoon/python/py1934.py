t = int(input().strip())

for _ in range(t):
    a, b = map(int, input().split())
    
    # 최대공약수(GCD) 구하기(유클리드 호제법)
    x, y = a, b
    while y != 0:
        x, y = y, x % y
    
    # 최소공배수 = a * b / 최대공약수
    lcm = a * b // x
    print(lcm)