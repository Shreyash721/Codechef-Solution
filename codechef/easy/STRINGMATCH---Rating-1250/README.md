# STRINGMATCH - Rating 1250

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Repeated String Match

You are given two strings  **$A$**  and  **$B$**, consisting of lowercase English letters.

In one operation, you may repeat string  **$A$**  any number of times and concatenate the results.

Your task is to find the  **minimum number of repetitions**  required so that  **$B$**  appears as a  **substring**  of the repeated string.

If no such number of repetitions exists, return  **$-1$**.

### Function Declaration
- Function Name: $repeatedStringMatch$
- Parameters: $A$ (string) The base string that can be repeated any number of times. $B$ (string) The target string that must appear as a substring.
- Return Value: Returns an int representing the minimum number of repetitions of $A$ needed so that $B$ is a substring. Returns $-1$ if it is impossible.
### Input Format

The first line contains a single integer  **$T$**  — the number of test cases.

For each test case:

- The first line contains the string $A$.
- The second line contains the string $B$.
### Output Format

For each test case, print a single integer — the  **minimum number of repetitions**  of  **$A$**  needed so that  **$B$**  is a substring, or  **$-1$**  if it is impossible.

### Constraints
- $1 \le T \le 100$
- $1 \le |A|, |B| \le 10^4$
- $A$ and $B$ consist of only lowercase English letters.
### Sample 1:
Input
Output

```
2
abcd
cdabcdab
a
aa

```

```
3
2

```

### Explanation:
- Test Case 1 : Repeating "abcd" three times gives "abcdabcdabcd", which contains "cdabcdab" as a substring. Hence, the minimum number of repetitions required is 3.
- Test Case 2 : Repeating "a" two times gives "aa", which contains "aa" as a substring. Hence, the minimum number of repetitions required is 2.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T16:41:48.572Z  

```java
// static int repeatedStringMatch(String a, String b) {
//     int cnt=1;
//     String c=a;
//     while(!c.contains(b)){
//         cnt++;
//         c=c+a;
//     }
//     return cnt;
// }

static int repeatedStringMatch(String a, String b) {
    StringBuilder sb=new StringBuilder(a);
    int cnt=1;
    while(sb.length()<b.length()){
        sb.append(a);
        cnt++;
    }
    if(sb.toString().contains(b)) return cnt;
    sb.append(a);
    if(sb.toString().contains(b)) return cnt+1;
    return -1;
}
```

---

[View on CodeChef](https://www.codechef.com/problems/STRINGMATCH)