import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Scanner;

public class A {
  public static void main(String args[]) throws IOException{
    System.out.println("Enter a number");
    // int num = System.in.read();
    // System.out.println(num);

    // InputStreamReader r = new InputStreamReader(System.in);
    // BufferedReader bf = new BufferedReader(r);
    // int num1= Integer.parseInt(bf.readLine());
    // System.out.println(num1);

    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    System.out.println(a);
  }
}
