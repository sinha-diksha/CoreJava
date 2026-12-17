
enum Status{
  Running,
  Pending,
  Failed,
  Success;
}
public class A {
  public static void main(String args[]){
    Status s = Status.Running;

    if(s == Status.Running){
      System.out.println("running");
    }else if( s == Status.Pending){
      System.out.println("Pending");
    }else if( s== Status.Failed){
      System.out.println("failed");
    }else{
      System.out.println("All good");
    }


    switch(s){
      case Running: // as s is of type 
        System.out.println("Running");
        break;
      case Pending:
        System.out.println("pending");
        break;
      case Failed:
        System.out.println("failed");
        break;
      case Success:
        System.out.println("Success");
        break;
    }
  }
}
