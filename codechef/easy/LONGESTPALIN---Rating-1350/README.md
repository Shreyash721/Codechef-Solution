# LONGESTPALIN - Rating 1350

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Longest Palindromic Substring

Chef has a string  **S**  consisting of letters and digits.
He wants to find the  **longest palindromic substring**.

A  **palindromic substring**  is a contiguous sequence of characters that reads the same forward and backward. Due to case sensitivity 'A' != 'a' in a palindrome.

The function searches for all possible palindromic substrings in $s$ and returns the one with the maximum length.
If there is a tie, priority is given to the substring with the  **smallest starting index**.

## Function Declaration
### Function Name

$findLongestPalindrome$ – This function finds the longest palindromic substring in a given string.

### Parameters
- $s$ : A string consisting of English letters (uppercase and lowercase) and digits.
### Return Value
- Returns a string representing the longest palindromic substring in $s$.
- If multiple palindromic substrings of the same maximum length exist, the one that appears first in $s$ is returned.
## Constraints
- $1 \leq |s| \leq 1000$
- String $s$ consists of: English letters (uppercase and lowercase) Digits (0–9)
### Input Format
- A single line containing the string $s$.
### Output Format
- Print the longest palindromic substring.
- If multiple answers exist, print the one that appears first in the string.
### Sample 1:
Input
Output

```
racecar12321

```

```
racecar

```

### Explanation:

"racecar" and "12321" are both palindromes.

Both have length 7 and 5 respectively.

"racecar" length is larger so it is printed.

### Sample 2:
Input
Output

```
abaxyzzyxf

```

```
xyzzyx

```

### Explanation:

The longest palindromic substring is "xyzzyx" (length 6).

Even though "aba" is a palindrome, it is shorter than "xyzzyx".

### Sample 3:
Input
Output

```
121323
```

```
121
```

### Explanation:

121 and 323 are both palindrome.

Both have length of 3.

Thus for tie breaker the palindrome with the smaller starting index will be printed.

121 starting index=0. 323 starting index=3.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T16:49:24.005Z  

```java
public static String findLongestPalindrome(String s){
    int n=s.length();
    int start=0; // Starting index of longest palindrome
    int max=1;   // Maximum palindrome length

    for(int i=0;i<n;i++){
        // Odd length palindrome
        int l=i,r=i;

        while(l>=0&&r<n&&s.charAt(l)==s.charAt(r)){
            if(r-l+1>max){
                max=r-l+1;
                start=l;
            }
            l--;
            r++;
        }

        // Even length palindrome
        l=i;
        r=i+1;

        while(l>=0&&r<n&&s.charAt(l)==s.charAt(r)){
            if(r-l+1>max){
                max=r-l+1;
                start=l;
            }
            l--;
            r++;
        }
    }

    return s.substring(start,start+max);
}
```

---

[View on CodeChef](https://www.codechef.com/problems/LONGESTPALIN)