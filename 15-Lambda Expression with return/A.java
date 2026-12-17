
@FunctionalInterface
interface B{
  int add(int i, int j);
}

public class A {
  public static void main(String args[]){
    B obj = (i,j) ->  i+j;
    int val=obj.add(3,4);
    System.out.println(val);
  }
}
