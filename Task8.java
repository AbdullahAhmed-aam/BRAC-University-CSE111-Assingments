import java.util.Scanner;

public class Task8{
  public static void main(String[] args){
    Scanner num = new Scanner(System.in);
    int r = num.nextInt();
    int c = num.nextInt();
    int l = r*c;
    
    int[][] arr = new int[r][c];
    
    for (int i=0;i<r;i++){
            for (int j=0;j<c;j++){
                arr[i][j] = num.nextInt();
            }
    }
    int[] arrr = new int[l];
    int t=0;
    for (int i=0;i<r;i++){
      for (int j=0;j<c;j++){
        arrr[t]=arr[i][j];
        t++;
      }
    }
    for (int i=0;i<r;i++){
      for (int j=0;j<c;j++){
        System.out.print(arr[i][j] + " ");
      }
      System.out.println();
    }
    System.out.println();
    for (int i=0;i<arrr.length;i++){
      System.out.print(arrr[i]+" , ");
    }
  }
}