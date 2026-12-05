public static boolean canRotate(String s, String goal) {
    String st=goal+goal;
    if(st.contains(s)) return true;
    return false;
}