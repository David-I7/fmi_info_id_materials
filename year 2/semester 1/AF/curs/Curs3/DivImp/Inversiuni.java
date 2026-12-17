import java.util.*;

class Inversiuni {
  public static void main(String[] ppp) {
    new DI();
  }
}

class DI {
  int[] a,b; int n,i;
  DI() {
    Scanner sc = new Scanner(System.in);
    System.out.print("n = "); n = sc.nextInt();
    a = new int[n]; b = new int[n]; 
    System.out.print("Elementele : ");
    for(i=0; i<n; i++) a[i] = sc.nextInt();
    SortInter(0,n-1);
    for(i=0; i<n; i++) System.out.print(a[i] + " ");
  }

  void SortInter(int p, int u) {
    if(p==u);
    else {
      int m = (p+u)/2;
      SortInter(p,m); SortInter(m+1,u);
      Inter(p,m,u); 
    }
  }

  void Inter(int p, int m, int u) {
    int k1=p, k2=m+1, k3=p, i;
    while( (k1<=m) && (k2<=u) ) 
      if(a[k1]<a[k2]) b[k3++] = a[k1++];
      else b[k3++] = a[k2++];
    if(k1>m) for(i=k2; i<=u; i++) b[k3++] = a[i];
    else for(i=k1; i<=m; i++) b[k3++] = a[i];
    for(i=p; i<=u; i++) a[i] = b[i];                    
  }
}
