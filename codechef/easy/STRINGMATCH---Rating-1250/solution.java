static int repeatedStringMatch(String a, String b) {
    int c=1;
    boolean val=true;
    while(val){
        if(a.contains(b)){
            val=false;
        }
        else{
            a=a+a;
            c++;
        }
    }
    
    return c;
}