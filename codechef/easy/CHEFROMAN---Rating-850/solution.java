public static int romanToInt(String s) {
    int ans=0;
    for(int i=0;i<s.length();i++){
        int a=get(s.charAt(i));
        if(i+1<s.length() && a<get(s.charAt(i+1)))
            ans-=a;
        else
            ans+=a;
    }
    return ans;
}
static int get(char c){
    switch(c){
        case 'I':return 1;
        case 'V':return 5;
        case 'X':return 10;
        case 'L':return 50;
        case 'C':return 100;
        case 'D':return 500;
        case 'M':return 1000;
    }
    return 0;
}