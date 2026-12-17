import java.util.*;

class CautBin {
  public static void main(String[] www) {
     int[] a; int n,p,u,x,i;
     Scanner sc = new Scanner(System.in);
     System.out.print("n = "); n = sc.nextInt();
     a = new int[n+2]; a[0] = -1000; a[n+1] = 1000;
     for(i=1; i<=n; i++) a[i] = sc.nextInt();
     System.out.print("x = "); x = sc.nextInt(); 

     p = 1; u = n;
     while(p<=u) {
       i = (p+u)/2;
       if(a[i]==x) { System.out.println("true " + i); System.exit(1); }
       if(x<a[i]) u=i-1;                           
       else p=i+1;
     }
     System.out.println("false " + p); System.exit(1); }
  }

  