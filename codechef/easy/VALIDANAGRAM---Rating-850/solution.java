public static boolean isAnagram(String s, String t) {
    char[] ch=s.toCharArray();
    char[] chh=t.toCharArray();
    Arrays.sort(ch);
    Arrays.sort(chh);
    if(ch.length!=chh.length) return false;
    for(int i=0;i<ch.length;i++){
        if(ch[i]!=chh[i]) return false;
    }
    
    return true;
}