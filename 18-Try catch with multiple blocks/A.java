
public class A {
  public static void main(String args[]){
    int i=5 ;
    int j=10;
    int[] arr= new int[5];
    String str=null;
    try{
      j=j/i;
      System.out.println(arr[1]);
      System.out.println(arr[5]);
      System.out.println(str.length());
    }
    catch(ArithmeticException e){
      System.out.println("Cannot divide by zero");
    }
    catch(ArrayIndexOutOfBoundsException e){
      System.out.println("Stay in array limit");
    }
    catch(Exception e){
      System.out.println("Some thing went wrong");
    }

    System.out.println("Hey");
  }
}
