import java.util.Scanner;

class Task2 {
    public static void main(String[] args) {
      
      int i=0;
      int f =0; int c=0;
      Scanner num = new Scanner(System.in);
            i = num.nextInt();
       f = num.nextInt();
      for(int x=i;x<f;x++){
        
      boolean prime = prime(x);
        
        if (prime) {
          c++;
        }
        
      }
      
     System.out.print("total prime numbers between "+i+" & "+f+" is "+c);
    }
    public static boolean prime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
