public static int myAtoi(String s) {
    if (s == null || s.length() == 0) return 0;
    
    int i = 0;
    int n = s.length();
    int sign = 1;
    long num = 0;
    
    // 1. Skip leading whitespaces
    while (i < n && s.charAt(i) == ' ') i++;
    
    // If string ends after spaces
    if (i == n) return 0;
    
    // 2. Check sign
    if (s.charAt(i) == '-' || s.charAt(i) == '+') {
        if (s.charAt(i) == '-') sign = -1;
        i++;
    }
    
    // 3. Convert digits and clamp
    while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
        num = num * 10 + (s.charAt(i) - '0');
        
        // 4. Clamp to 32-bit integer range
        if (sign == 1 && num > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (sign == -1 && -num < Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        
        i++;
    }
    
    return (int) (num * sign);
}