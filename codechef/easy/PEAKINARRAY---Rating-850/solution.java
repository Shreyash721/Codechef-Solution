public static void findPeaks(int[] A, int n) {
    boolean found=false;

    for(int i=0;i<n;i++){
        if((i==0||A[i]>A[i-1])&&(i==n-1||A[i]>A[i+1])){
            System.out.print(A[i]+" ");
            found=true;
        }
    }

    if(!found)System.out.println(-1);
}