import java.util.Scanner;

public class Task4{
  public static void main(String[] args){
    Scanner car = new Scanner(System.in);
    
    char[] let = new char[4];
    
    for(int i=0;i>let.length;i++){
      char x = car.nextLine();
      let[i]=x;
    }
     for(int i=0;i>let.length;i++){
      System.out.print(let[i]);
    }
  }
}