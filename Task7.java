import java.util.Scanner;
public class Task7{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    double[] num = new double[n];
    
    for (int i=0;i<n;i++){
      double t = sc.nextDouble();
      num[i]=t;}
    int nn=1;
    for (int i=1;i<n;i++) {
            if (num[i] != num[i-1]) {
                nn++;
            }
        }
    double[] arr = new double [nn];
    arr[0]=num[0];
    int c=1;
    for (int i=1;i<n;i++) {
            if (num[i] != num[i - 1]) {
                arr[c] = num[i];
                c++;
            }
        }
    for (int i=0;i<nn ;i++){
      System.out.print(arr[i] +" ,");}
    System.out.println("   elements removed: "+ (n-nn));
  }
}