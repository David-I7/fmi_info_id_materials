import java.util.*;

public class Putere {

  public static void main(String[] arg) {
    Scanner sc = new Scanner(System.in);
    System.out.println("x=, n= ");
    int x = sc.nextInt(), n = sc.nextInt();
    System.out.println(Prod(x,n));
  } 

  static int Prod(int x, int n) {
    int q;
    if (n==1) return x;
    else {
      q = Prod(x,n/2); 
      q=q*q; if (n%2==1) q=q*x; 
      return q;
    }
  }
 
}

// Prod este invocata de log n ori, la fiecare invocare cel mult 2 inmultiri