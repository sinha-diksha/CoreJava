// loose Coupling
interface computer{
  void code();
}

class Desktop implements computer{
  public void code(){
    System.out.println("desktop");
  }
}

class laptop implements computer{
  public void code(){
    System.out.println("laptop");
  }
}

class Developer{

  public void devApp(computer c){
    c.code();
  }
}

public class B {
  public static void main(String args[]){
    computer l = new laptop();
    Developer d=new Developer();
    d.devApp(l);
  }
}
