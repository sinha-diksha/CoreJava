interface A{

  int age = 24;  // final and statid
  String area="Hyderabad";
  void show();
  void config();
}
class B implements A{
  public void show(){
    System.out.println("in show");
  }
  public void config(){
    System.out.println("in config");
  }

}
public class Demo {
  public static void main(String args[]){
    A obj = new B();
    obj.show();
    obj.config();
    System.out.println(A.age + " " + A.area);
  }
}
