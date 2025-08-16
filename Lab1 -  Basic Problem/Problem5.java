import java.util.Scanner;
public class ex4 {
     public static void main(String[]args)
             {Scanner input= new Scanner (System.in);
            int p,q;
       System.out.println("Enter center (p,q)=");
       p=input.nextInt();
       q=input.nextInt();
       double r;
       System.out.println("Enter radious");
       r=input.nextDouble();
       int x,y;
       System.out.println("Enter point (x,y)=");
       x=input.nextInt();
       y=input.nextInt();
       double distance=Math.sqrt((p-x)-(q-y)*(q-y));
       if(distance<r){
           System.out.println("Incide the circle");
       }
       else if(distance==r){
            System.out.println("Inside the circle");
            
       }
       else if(distance==r){
           System.out.println("on the circle");
       }
           else
              {
                   System.out.println("outside the circle");
                   }
           
       }}
       
       


    

