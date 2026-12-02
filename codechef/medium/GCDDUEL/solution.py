import math
t=int(input())
for _ in range(t):
    n,k=map(int , input().split())
    a=list(map(int , input().split()))
    cnt=0
    pos=False
    for i in range(n):
        if a[i]==1:
            continue
        iss=True
        l=1
        
        for j in range(n):
            if i==j:
                continue
            if math.gcd(a[i],a[j])!=1:
                iss=False
                break
                
        if iss:
            cnt+=1
            for j in range(n):
                if i==j:
                    continue
                l=math.lcm(l,a[j])
                if l>k:
                    break;
            if l<=k:
                pos=True
                
    if pos and cnt%2==1:
        print("Alice")
    else:
        print("Bob")