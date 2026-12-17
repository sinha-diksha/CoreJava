
class X{
  public void show(){
    System.out.println("in A");
  }
}

class B extends X{

  @Override
  public void show(){
    System.out.println("in B");
  }
}
public class A {
  public static void main(String args[]){
    B obj = new B();
    obj.show();
  }
}
