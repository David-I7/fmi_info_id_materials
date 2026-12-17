import java.util.*;

class C {
  int v; boolean sex;   //campuri
  C(int z, boolean x) { v=z; sex = x;}  //constructor
  C() { }  
  void met() { System.out.println( v + " " + sex); }
  boolean met(int k) { return k<v; }
}

class A{
  public static void main(String[] uu){
    Scanner sc = new Scanner(System.in);
    C Ob1 = new C(sc.nextInt(),true); Ob1.met();
    C Ob2 = new C(); System.out.println(Ob2.met(-4));
  }
}
