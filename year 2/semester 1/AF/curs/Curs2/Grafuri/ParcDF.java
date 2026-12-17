import java.util.*;

class df {      
  LinkedList<Integer>[] liste;
  int n; boolean[] atins; 
  df() {
    int i,j; 
    Scanner sc = new Scanner(System.in);
    System.out.print("n = "); n = sc.nextInt();
    liste = new LinkedList[n];
    for (i=0; i<n; i++) liste[i] = new LinkedList();
    while(sc.hasNextInt()) {
      i = sc.nextInt(); j = sc.nextInt();
      liste[i].add(j); liste[j].add(i);
    }
    System.out.println("**************");
  }

  void parcurg() {
    atins = new boolean[n];
    int cc=0, i;
    for (i=0; i<n; i++) atins[i] = false;
    for (i=0; i<n; i++)
      if ( ! atins[i] ) {
        System.out.print("Comp. conexa " + ++cc + " :\t");
        DF(i); System.out.println();
      }
  }
	
  private void DF(int i) {
    int j; ListIterator<Integer> iter;
    atins[i] = true; System.out.print(i + " ");
    iter = liste[i].listIterator();
    while(iter.hasNext()) {
      j = iter.next(); if(!atins[j]) DF(j);
    }
  }
}

class ParcDF {
  public static void main(String[] s) {
    df Ob = new df(); Ob.parcurg();
  }
}
