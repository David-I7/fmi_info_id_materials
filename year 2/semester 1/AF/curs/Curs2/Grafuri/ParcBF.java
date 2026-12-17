import java.util.*;

class bf {      
  LinkedList<Integer>[] liste;
  LinkedList<Integer> coada;
  int n; boolean[] atins; 
  bf() {
    int i,j; 
    Scanner sc = new Scanner(System.in);
    System.out.print("n = "); n = sc.nextInt();
    liste = new LinkedList[n];
    for (i=0; i<n; i++) liste[i] = new LinkedList();
    while(sc.hasNextInt()) {
      i = sc.nextInt(); j = sc.nextInt();
      liste[i].add(j); liste[j].add(i);
    }
    ListIterator<Integer> iter;
    for(i=0; i<n; i++) {
      System.out.print(i+ " : ");
      iter = liste[i].listIterator();
      while(iter.hasNext()) 
        System.out.print(iter.next() + " ");
      System.out.println();
    }
    System.out.println("**************");
  }

  void parcurg() {
    atins = new boolean[n]; int i,j,k;
    for(i=0; i<n; i++) atins[i] = false;
    coada = new LinkedList();
    coada.addLast(0); atins[0] = true;
    // while(coada.size()>0) {
    while(!coada.isEmpty()) {
      i = coada.removeFirst(); System.out.print(i + " ");
      for(j=0; j<liste[i].size(); j++)  {
        k = liste[i].get(j);
        if(!atins[k]) {
          atins[k] = true; coada.addLast(k);
        }
      }
    }
    System.out.println();
  }
}

class ParcBF {
  public static void main(String[] s) {
    new bf().parcurg();
  }
}
