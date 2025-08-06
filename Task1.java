import java.util.Scanner;

class Task1 {
    public static void main(String[] args) {
      
      int[] n = new int[10];
      int x=0;
      
      Scanner num = new Scanner(System.in);
      
      for(int i=0;i<n.length;i++){
      x = num.nextInt();
      n[i]= x;
      }
      int sum =0; int min =n[0]; int max =0; double avg =0; int c=0;
      for (int j=0; j<n.length; j++){
        if(n[j]>0 &&(n[j]/2)!=0){sum+= n[j];}
        if (n[j]>0 &&(n[j]/2)!=0 && max<n[j]){max=n[j];}
        if (n[j]>0 &&(n[j]/2)!=0 && min>n[j]){min=n[j];}
        if(n[j]>0 &&(n[j]/2)!=0){c++;}
      }
     avg = sum/c;
     System.out.println("Sum = " + sum);
     System.out.println("Minimum = " + min);
     System.out.println("Maximum = " + max);
     System.out.println("Average = " + avg);
    }
}
