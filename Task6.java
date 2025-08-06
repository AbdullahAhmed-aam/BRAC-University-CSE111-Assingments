import java.util.Scanner;

class Task6 {
    public static void main(String[] args) {
      
      Scanner num = new Scanner(System.in);
 
      int x = num.nextInt();
      int[] n = new int[x];
      int c=0;
      
      for(int i=0;i<n.length;i++){
      int t = num.nextInt();
      n[i]= t;}
    
      for(int j=0;j<n.length;j++){
        int s=n[j];
        for(int i=0;i<n.length;i++){
          if (n[i]==s){c++;}
        }
    
        System.out.println( n[j]+" - " +c+ " times ");
        c=0;
        
      }
    }
}
            