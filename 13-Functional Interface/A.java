@FunctionalInterface
interface B{
  void show();
}

class C implements B{
  public void show(){
    System.out.println("in B");
  }
}
public class A {
  public static void main(String args[]){
    B obj = new C();
    obj.show();

    B obj2 = new B(){
      public void show(){
        System.out.println("in anon inner class");
      }
    };

    obj2.show();

  }
}
