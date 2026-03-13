s = input().rstrip()
substrings = set()

for i in range(len(s)):
    for j in range(i + 1, len(s) + 1):
        substrings.add(s[i:j])

print(len(substrings))

# 나중에 다시 풀어보기