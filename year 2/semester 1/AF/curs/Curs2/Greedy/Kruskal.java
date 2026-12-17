import java.util.*;
class Kruskal {
  public static void main(String[] sss) {
    C Ob = new C(); Ob.sol();
  }
}

class C{
  int n,m,cost,nm,i,k,i0,i1,r0,r1; 
  int[][] mat; int[] r;
  C() {
    Scanner sc = new Scanner(System.in);
    System.out.print("n = "); n = sc.nextInt();
    System.out.print("m = "); m = sc.nextInt();
    mat = new int[m][3]; r = new int[n]; 
    for(i=0; i<n; i++) r[i] = i;
    for(i=0; i<m; i++) 
      for(int j=0; j<3; j++) mat[i][j] = sc.nextInt();
  }
  void sol() { 
    k = nm = cost = 0;
    while( (k<m)&&(nm<n-1)){
      i0=mat[k][0]; i1=mat[k][1];
      r0=r[i0]; r1=r[i1];
      if(r0!=r1) {
        nm++; cost+=mat[k][2];
        System.out.print(i0+","+i1+"\t");
        for(int x=0; x<n; x++) if(r[x]==r0) r[x]=r1;
      }
      k++;
    }
    System.out.println("\tnm = "+nm);
    if(nm<n-1) System.out.println("Graf neconex"); 
    else System.out.println("cost = "+cost);
  }
}
