/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab8;

import java.util.Scanner;

public class MyException extends Exception{
        public MyException(String message) {
            super(message);
        }
    }






public class product {
    
    public static int productCheck(int weight) throws MyException {
        if (weight >= 100) {
            return weight;
        } else {
            throw new MyException("Product is invalid");
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int weight = in.nextInt();
        try {
            System.out.println(productCheck(weight));
        } catch (MyException e) {
           System.out.println(e);
        }
    }
}