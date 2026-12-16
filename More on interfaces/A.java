interface X{
  void show();
  void config();
}

interface Y{
  void show();
}

class B implements X,Y{
  public void show(){
    System.out.println("show");
  }
  public void config(){
    System.out.println("config");
  }
}

public class A {
  public static void main(String args[]){
    B obj = new B();
    obj.show();
    obj.config();

    X obj2 = new B();
    obj2.show();

    Y obj3 = new B();
    // obj3.run();  we can't do this as Y do not have any idea about run function
  }
}
