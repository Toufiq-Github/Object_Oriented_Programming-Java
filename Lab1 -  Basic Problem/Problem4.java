import java.util.Scanner;
public class ex5 {
    public static void main(String[]args)
             {Scanner input= new Scanner (System.in);
             int num;
             System.out.println("Enter");
             num=input.nextInt();
             System.out.println("Enter amount");
             double amount=input.nextDouble();
             double dollar_to_bdt=.004;
             if(num==0){
                 double bdt=amount/dollar_to_bdt;
                 System.out.println(amount+"USD to BDT is:"+bdt);
             }
             else if(num==1)
             {
                 double usd=amount*dollar_to_bdt;
                 System.out.println(amount+"BDT to USD  is="+usd);
             }
             else
             {System.out.println("invalid");
             }
             }
}

    

