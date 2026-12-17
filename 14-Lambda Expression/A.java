
@FunctionalInterface
interface B{
  void show();
}

@FunctionalInterface
interface C{
  void run(int i, int j);
}

public class A {
  public static void main(String args[]){
    B obj = new B(){
      public void show(){
        System.out.println("in B");
      }
    };
    obj.show();

    B obj1 = () -> {
        System.out.println("int B2");
      };
    

    obj1.show();

    B obj3 = () -> System.out.println ("int B3");
    
    
     obj3.show();

     C obj4 = (i,j) -> System.out.println(i + " " + j);

     obj4.run(1,2);  
  }
}
