import java.util.Scanner;
public class Task9{
  public static void main(String[] args){
    Scanner num = new Scanner(System.in);
    
    int n = num.nextInt();
    
    int[][] m = new int [n][n];
    
    for (int i=0;i<n;i++){
      for (int j=0;j<n;j++){
        m[i][j] = num.nextInt();
      }
    }
    
    boolean id= true;
    for (int i=0;i<n;i++){
      for(int j=0;j<n;j++){
        if((i!=j && m[i][j]!=0) || (i==j && m[i][j]!= 1)){
          id=false;
          break;
        }
      }
      if (!id) break;
    }
    if(id){
      System.out.println("identity matrix");
    }
    else{ System.out.println("not identity matrix");}
  }
}