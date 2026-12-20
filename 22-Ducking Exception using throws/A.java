
class Demo{
  public void show() throws ClassNotFoundException{
    Class.forName("calc");
  }
}
public class A {
  public static void main(String args[]){
    Demo obj = new Demo();
    try {
      obj.show();
    } catch (ClassNotFoundException e) {
      e.printStackTrace();
    }
  }
}
