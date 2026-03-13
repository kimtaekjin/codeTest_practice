import sys
import math

input = sys.stdin.readline

a, b = map(int, input().split())
c, d = map(int, input().split())

# 분자
numerator = a*d + b*c 

# 분모
denominator = b*d

# 최대공약수 (두 수의 배수에서 가장 큰 수)
g = math.gcd(numerator, denominator)

# 기약분수 - 더이상 약분할 수 없는 분수

print(numerator//g, denominator//g)