class A{
  public void show(){
    System.out.println("in A");
  }
}

public class Demo {
  public static void main(String args[]){
    A obj = new A(){
      public void show(){
        System.out.println("Anonymous inner class");
      }
    };

    obj.show();
  }
}
