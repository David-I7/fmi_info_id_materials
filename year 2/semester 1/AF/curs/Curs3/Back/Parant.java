import java.util.*;
class Parant {
  int n,dif; char[] a;
  Scanner sc = new Scanner(System.in);
  Parant() {
    System.out.print("n = "); n = sc.nextInt();
    if(n%2 ==1) {
      System.out.println("n impar"); System.exit(0);
    }
    a = new char[n]; a[0] = '('; dif = 1;
    back(1);
  }

  void back(int k) { 
    if(k==n) {
      for(int i=0; i<n; i++) System.out.print(a[i]);
      System.out.println();
    }
    else {
      a[k] = '(';
         dif++; 
         if(dif<=n-k) back(k+1);
         dif--;
      a[k] = ')';
         dif--; 
         if(dif>=0) back(k+1);
         dif++;
    }
  }

  public static void main(String[] qqq) {
    new Parant();
  }
}