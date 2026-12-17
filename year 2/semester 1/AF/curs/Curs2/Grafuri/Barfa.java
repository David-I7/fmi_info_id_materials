import java.util.*;

class B { 
  LinkedList<Integer>[] vecini,fii;
  ListIterator<Integer> iter;
  int n,nr=0; boolean[] b; 

  B() {
    int i,j; 
    Scanner sc = new Scanner(System.in);
    System.out.print("n = "); n = sc.nextInt();
    vecini = new LinkedList[n]; fii = new LinkedList[n];
    b = new boolean[n];
    for (i=0; i<n; i++) {
      vecini[i] = new LinkedList(); fii[i] = new LinkedList();
      b[i] = false;
    }
    while(sc.hasNextInt()) {
      i = sc.nextInt(); j = sc.nextInt();
      vecini[i].add(j); vecini[j].add(i);
    }
    for(i=0; i<n; i++) {
      System.out.print(i+ " : ");
      iter = vecini[i].listIterator();
      while(iter.hasNext()) 
        System.out.print(iter.next() + " ");
      System.out.println();
    }
    System.out.println("********");
  }
  
  void DF(int i) {
    int j,k;
    b[i] = true; nr++; 
    for(j=0; j<vecini[i].size(); j++) {
      k = vecini[i].get(j);
      if( !b[k] ) { fii[i].add(k) ; DF(k); }
    }
  }

  void scrieArb() {
    for(int i=0; i<n; i++) {
      System.out.print(i+ " : ");
      iter = fii[i].listIterator();
      while(iter.hasNext()) 
        System.out.print(iter.next() + " ");
      System.out.println();
    }
  }

  void postord(int i) {
    for(int j=0; j<fii[i].size(); j++) {
       int k = fii[i].get(j);
       postord(k); System.out.print(" (" + k +"," + i + ")");
    }
  }

  void preord(int i) {
    for(int j=0; j<fii[i].size(); j++) {
       int k = fii[i].get(j);
       System.out.print(" (" + i +"," + k + ")"); preord(k);
    }
  }
}

class Barfa {
  public static void main(String[] abc ){
    B ob = new B();
    ob.DF(0); ob.scrieArb();
    if(ob.nr != ob.n) {
      System.out.println("neconex"); System.exit(0);
    }
    else System.out.println("conex");
    System.out.println("*******"); ob.postord(0);
    System.out.println("\n*******"); ob.preord(0);  
    System.out.println();
  }
}
