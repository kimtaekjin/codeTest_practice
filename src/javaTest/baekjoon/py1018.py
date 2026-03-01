import sys
input = sys.stdin.readline

N, M = map(int, input().split())
board = [input().strip() for _ in range(N)]

answer = float('inf')

for i in range(N - 7):
    for j in range(M - 7):
        count_w = 0  # 시작이 W일 때
        count_b = 0  # 시작이 B일 때
        
        for x in range(8):
            for y in range(8):
                current = board[i + x][j + y]
                
                # (x + y) 짝수 위치
                if (x + y) % 2 == 0:
                    if current != 'W':
                        count_w += 1
                    if current != 'B':
                        count_b += 1
                else:
                    if current != 'B':
                        count_w += 1
                    if current != 'W':
                        count_b += 1
        
        answer = min(answer, count_w, count_b)

print(answer)