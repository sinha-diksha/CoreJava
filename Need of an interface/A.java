class Laptop{

  public void code(){
    System.out.println("Laptop code");
  }
}

class Developer{

  public void devApp(Laptop lap){
    lap.code(); // tight coupling, not good
  }

}

public class A{
  public static void main(String args[]){
    Laptop lap = new Laptop();
    Developer dev = new Developer();
    dev.devApp(lap);
  }
}