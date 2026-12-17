import java.util.*;

class QuickSort {
  public static void main(String[] qqq) {
    C Ob = new C(); Ob.sortare(); Ob.listare();
    //new C().sortare();
  }
}

class C {
  int[] a; int n,i;

  void sortare() {
    Scanner sc = new Scanner(System.in);
    System.out.print("n = "); n = sc.nextInt();
    a = new int[n];
    System.out.print("Elementele lui a = ");
    for(i=0; i<n; i++) a[i] = sc.nextInt();
    QS(0,n-1);
//    for(i=0; i<n; i++) System.out.print(a[i] +" ");
//    System.out.println(); 
  } 

  void QS(int p, int u) {
    if(p>=u);
    else {
      int k = poz(p,u);
      QS(p,k-1); QS(k+1,u);
    }
  }

  int poz(int p, int u) {
    int i=p, j=u, ii=0, jj=-1, temp;
    while(i<j) {
      if(a[i]<=a[j]);
      else {
        temp = a[i]; a[i] = a[j]; a[j] = temp;
        temp = ii; ii = -jj; jj = -temp;
      }
        i += ii; j += jj;
    }
    return i;
  }

  void listare() {
    for(int i=0; i<n; i++) System.out.print(a[i] +" ");
    System.out.println(); 
  }
}
