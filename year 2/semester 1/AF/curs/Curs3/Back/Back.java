javac Back.javimport java.util.*;
class Back {
  public static void main(String[] qqq) {
    C Ob = new C(); Ob.back();
  }
}

class C {
  int n,k,i,j; int[] x;
  C() {
    Scanner sc = new Scanner(System.in); 
    System.out.print("n= "); n = sc.nextInt();
    x = new int[n]; for(i=0; i<n; i++) x[i]=-1;
    k=0;
  }

  void back() {
    while(k>=0) {
      if(k==n) { scrie(); k--; }
      else if(x[k]<n-1) { 
        x[k]++; // aici verific !!!
        k++; 
      }
      else { x[k] = -1; k--; }
    } 
  }

  boolean cont(int k) {
    return true;
  }

  void scrie() {
   for(i=0; i<n; i++) System.out.print(x[i] + "\t");
   System.out.println();
  }
}
