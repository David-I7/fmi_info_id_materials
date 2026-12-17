
import java.util.*;

class Dame_probab {
  public static void main(String[] qqq) {
    int n, n2;
    int[] x, a;
    boolean[] C, NV_SE, NE_SV;
    Scanner sc = new Scanner(System.in);
    System.out.print("n = "); n = sc.nextInt(); n2 = 2*n-1;
    x = new int[n]; a = new int[n]; 
    C = new boolean[n]; 
    NV_SE = new boolean[n2]; NE_SV = new boolean[n2];
    int na=-3, k, i, ii; boolean fi;
    int nr=0; // nr = numarul de incercari
    do {
      nr++;
      for(i=0; i<n; i++) C[i] = true;   // true = liber
      for(i=0; i<n2; i++) { NV_SE[i] = NE_SV[i] = true; }
      k = 0;
      do {
        na = 0;
        for(i=0; i<n; i++) {
          fi = C[i] && NV_SE[n-1-k+i] && NE_SV[k+i];     
          if(fi) a[na++] = i; 
        }
        if(na>0) {
          int r = (int) (na*Math.random()); r = a[r];
          x[k] = r; 
          C[r] = NV_SE[n-1-k+r] = NE_SV[k+r]= false;
          k++;
        } 
      }
      while (na>0 && k<n);
    }
    while (k<n);
    for(i=0; i<n; i++) System.out.print(x[i] + "\t");
    System.out.println("\ndupa " + nr + " incercari");
   
  }
}
