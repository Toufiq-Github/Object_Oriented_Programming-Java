
import java.util.Scanner;

public class ex2 {
    public static void main(String[]args)
    {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter an integer:");
    int x =input.nextInt();
    
    if((x%2==0)&&(x%3 ==0))
        System.out.println("False");
    else if((x%2 ==0) || (x%3 ==0))
        System.out.println("True");
    else 
        System.out.println("False");
   
            
            }
    }
