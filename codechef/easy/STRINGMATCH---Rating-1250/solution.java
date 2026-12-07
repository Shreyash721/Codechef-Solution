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