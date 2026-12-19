class DikshaException extends Exception{
  public DikshaException(String str){
    super(str);
  }
}

public class A {
  public static void main(String args[]){
    int i=20;
    int j=0;


    try{
      j=18/i;
      if(j==0) throw new DikshaException("this is diksha exception");
    }catch(DikshaException e){
      System.out.println(e.getMessage());
    }catch(Exception e){
      System.out.println("Something went wrong");
    }

    System.out.println(j);
  }
}
