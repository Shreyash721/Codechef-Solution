public static String reverseWords(String s) {
    String st="";
    String[] arr=s.split(" ");
    for(int i=arr.length-1;i>=0;i--){
        st=st+arr[i]+" ";
    }
    return st.trim();
    
    
}