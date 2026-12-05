# LONGESPREFIX - Rating 850

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T08:56:59.881Z  

```java
public static boolean canRotate(String s, String goal) {
    String st=goal+goal;
    if(st.contains(s)) return true;
    return false;
}
```

---

[View on CodeChef](https://www.codechef.com/problems/LONGESPREFIX)