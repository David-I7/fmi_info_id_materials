import java.util.*;

public class Fibonacci_DivImp {

  public static void prodmat(int[][] st, int[][] dr) {
    int a,b,c,d;
    a = st[0][0] * dr[0][0] + st[0][1] * dr[1][0];
    b = st[0][0] * dr[0][1] + st[0][1] * dr[1][1]; 
    c = st[1][0] * dr[0][0] + st[1][1] * dr[1][0];
    d = st[1][0] * dr[0][1] + st[1][1] * dr[1][1];
    st[0][0] = a; st[0][1] = b; st[1][0] = c; st[1][1] = d;
  }

  // ridicarea unei matrice 2x2 la puterea n
  public static void putere(int[][] matrice, int n) {
    if (n<2) return;
    int[][] baza = { {1,1},{1,0} };
    putere(matrice, n/2);
    prodmat(matrice, matrice);
    if(n%2 != 0) prodmat(matrice,baza);
  }

  public static int fibonacci(int n) {
    if(n<=0) return 0;
    else if(n==1) return 1;

    int[][] matrice = { {1,1},{1,0} };
    putere(matrice,n-1);  // matrice la puterea n-1
    return matrice[0][0]; // rezultatul este intors in matrice[][]
  }

  public static void main(String[] arg) {
    Scanner sc = new Scanner(System.in); int n = sc.nextInt();
    System.out.println ("Rezultat = " + fibonacci(n));
  } 

}

// BigInteger in java.math