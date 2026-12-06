# LONGESPREFIX - Rating 1050

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Longest Common Prefix

You are given a list of $N$ strings. Your task is to find the  **longest common prefix**  shared by all the strings.

If there is  **no common prefix**, return an empty string (`""`).

## Function Declaration
### Function Name

$longestCommonPrefix$ – This function finds the longest common prefix among a list of strings.

### Parameters
- $strs$ : A reference to a vector of strings containing $N$ strings.
### Return Value
- Returns a string representing the longest common prefix among all given strings.
- Returns an empty string ("") if no common prefix exists.
### Constraints
- $1 \leq N \leq 200$
- $0 \leq |strs[i]| \leq 200$
- Each string contains only lowercase English letters ($a – z$).
### Input Format
- The first line contains a single integer $N$, the number of strings.
- The next $N$ lines each contain one string.
### Output Format
- Print the longest common prefix among all strings.
- If no common prefix exists, print an empty string $""$.
### Sample 1:
Input
Output

```
4
interview
internet
internal
interval

```

```
inter

```

### Explanation:

All strings start with `"inter"`, which is the longest common prefix.

### Sample 2:
Input
Output

```
3
apple
ape
april

```

```
ap

```

### Explanation:

All strings start with `"ap"` — that’s the longest common prefix.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T17:47:58.702Z  

```java
public static String longestCommonPrefix(String[] strs){
    String s=strs[0];
    for(int i=0;i<s.length();i++){
        char c=s.charAt(i);
        for(int j=1;j<strs.length;j++){
            if(i>=strs[j].length()||strs[j].charAt(i)!=c)return s.substring(0,i);
        }
    }
    return s;
}
```

---

[View on CodeChef](https://www.codechef.com/problems/LONGESPREFIX)