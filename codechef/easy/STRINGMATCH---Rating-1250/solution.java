static int repeatedStringMatch(String a, String b) {
    int cnt=1;
    String c=a;
    boolean val=true;
    while(!c.contains(b)){
        cnt++;
        c=c+a;
    }
    return cnt;
}