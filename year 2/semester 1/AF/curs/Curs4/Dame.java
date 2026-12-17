import java.util.*; // java.lang

class Dame {
  public static void main(String[] kkk) {
    new Back();
  }
}

class Back {
  int n; int[] x;

  Back() {
    Scanner sc = new Scanner(System.in);
    System.out.print("n = "); n = sc.nextInt();
    x = new int[n];
    back();
  }

  void back() {
    int i,k;
    k = 0; for(i=0; i<n; i++) x[i] = -1;
    while(k>=0) {
      if (k==n ){
        for(i=0; i<k; i++) System.out.print(x[i] +"  ");
        System.out.println(); k--; System.exit(0);
      }
      else if(x[k]<n-1) {
             x[k]++;
             if(cont(k)) k++;
           }
           else x[k--]=-1;
    }
  }

  boolean cont(int k) {
    int i=0;
    while(i<k) {
      if( (Math.abs(x[i]-x[k]) == k-i) || (x[k]==x[i])  ) return false;
      i++;
    }
    return true;

  }  

}