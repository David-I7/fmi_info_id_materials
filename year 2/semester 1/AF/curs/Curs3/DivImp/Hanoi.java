import java.util.*;

class Hanoi {
   public static void main(String[] qqqq) {
     new C();
   }
}

class C {
  C() {
    int n; Scanner sc = new Scanner(System.in);
    System.out.print("n = "); n=sc.nextInt();
    H(n,1,2);
  }

  void H(int m, int i, int j) {
    int k;
    if(m==1) System.out.print( "(" + i + "," + j + ")" );
    else {
      k=6-i-j;
      H(m-1,i,k); H(1,i,j); H(m-1,k,j);
    }
  }
}