import java.util.Scanner;

class Task5 {
    public static void main(String[] args) {
      
      Scanner num = new Scanner(System.in);

      int x = num.nextInt();
      int[] n = new int[x];
     
      
      
      for(int i=0;i<n.length;i++){
      int s = num.nextInt();
      n[i]= s;
 
      }
      for (int i=0,j=x-1;i<j;i++,j--){
            int t = n[i];
            n[i] = n[j];
            n[j] = t;
            
      }
      for(int i=0;i<n.length;i++){
      System.out.print(n[i]);
        
      }

    }
}