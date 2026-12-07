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