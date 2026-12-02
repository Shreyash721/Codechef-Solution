# GCDDUEL

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### GCD Duel

Alice and Bob are given an array $A$ of $N$ positive integers and an integer $K$.
The array elements satisfy $1 \le A_i \le K$.

They take turns, starting with Alice.
On their turn, the current player chooses an integer $k$ satisfying $1 \leq x \leq K$, and every element of the array is replaced at the same time:

$$ A_i \gets \gcd(A_i, x) \quad \text{for every } 1 \leq i \leq N. $$

A move is called  *legal*  only if  **exactly one**  element changes, and that element becomes $1$.

Whoever is unable to make a legal move loses.
Determine the winner if both players play optimally.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of two lines of input. The first line of each test case contains two space-separated integers $N$ and $K$ — the length of the array and the maximum allowed value on each turn. The second line contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$.
### Output Format

For each test case, output on a new line `Alice` if Alice wins, and `Bob` otherwise.

Each letter of the output may be printed in either uppercase or lowercase.

### Constraints
- $1 \leq T \leq 10^4$
- $1 \leq N \leq 2000$
- $1 \leq A_i \leq K \leq 10^6$
- The sum of $N^2$ over all test cases does not exceed $2000^2$.
### Sample 1:
Input
Output

```
5
3 10
2 3 1
1 5
4
3 6
2 3 5
3 5
2 3 5
4 100
6 4 5 1

```

```
Bob
Alice
Alice
Bob
Alice

```

### Explanation:

 **Test case 2:**  Alice chooses $x = 1$, which turns $4$ into $1$. Bob then has no legal move.

 **Test case 4:**  Alice has no legal move. For example, turning $5$ into $1$ requires an $x$ that is divisible by both $2$ and $3$ but not by $5$, and the smallest such $x$ is $6 \gt K$.

 **Test case 5:**  Alice chooses $x = 12$, which turns $5$ into $1$ and leaves the other elements unchanged. It can be shown that Bob then has no legal move.

## Solution

**Language:** Python  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T15:14:04.883Z  

```py
import math
t=int(input())
for _ in range(t):
    n,k=map(int , input().split())
    a=list(map(int , input().split()))
    cnt=0
    pos=False
    for i in range(n):
        if a[i]==1:
            continue
        iss=True
        l=1
        
        for j in range(n):
            if i==j:
                continue
            if math.gcd(a[i],a[j])!=1:
                iss=False
                break
                
        if iss:
            cnt+=1
            for j in range(n):
                if i==j:
                    continue
                l=math.lcm(l,a[j])
                if l>k:
                    break;
            if l<=k:
                pos=True
                
    if pos and cnt%2==1:
        print("Alice")
    else:
        print("Bob")
```

---

[View on CodeChef](https://www.codechef.com/problems/GCDDUEL)