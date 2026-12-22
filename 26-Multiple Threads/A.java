class C extends Thread {
  public void run(){
    for(int i=0; i<100; i++){
      System.out.println("Hi");
    }
  }
}


class Z extends Thread{
  public void run(){
    for(int i=0; i<100; i++){
      System.out.println("Hello");
    }
  }
}
public class A {
  public static void main(String args[]){
    C obj=new C();
    Z obj1=new Z();

    obj.start();
    obj1.start();
  }
}
