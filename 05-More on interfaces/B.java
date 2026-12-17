// class - class => extends
// class - interface => implements
// interface - interface => extends

class X{
  public void show(){
    System.out.println("in X");
  }
}

class Y extends X{
  public void show2(){
    System.out.println("int Y");
    show();
  }
}

interface Z {
  void show();
}

interface W extends Z{

}
class T implements W{
  public void show(){
    System.out.println("in T");
  }
}
public class B {
  public static void main(String args[]){
    
  }
}
