
public class A{
  public static void main(String args[]){
    int i=0;
    int j=10;

  try {
    j=j/i;
  }
  catch(Exception e){
    System.out.println("Something went wrong");
  }

    System.out.println(j);
  }
}