enum Laptop{
  Macbook(2000),
  XPS(100),
  Surface,
  ThinkPad(500);

  private int price;
  private Laptop(){

  }
  private Laptop(int price){ // constructor is private as we make the objecct inside the same class
    this.price = price;
  }

  public int getPrice(){
    return price;
  }
}
public class A {
  public static void main(String args[]){
    for(Laptop l:Laptop.values()){
      System.out.println(l + " : " + l.getPrice());
    }
  }
}
