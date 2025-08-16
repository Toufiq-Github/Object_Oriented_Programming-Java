/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab8;

import java.util.*;
public class ArrayOutOfBound {
  public static void main(String[] args){
     Scanner in=new Scanner(System.in);
      int[] arr = new int[100]; 
     
     for (int i=0;i<arr.length;i++){
         arr[i]=(int)(Math.random()*arr.length-1);
         System.out.println(" "+arr[i]); 
     }
     try{
         int indx=in.nextInt();
     System.out.println(" "+arr[indx]);
     }
     catch(IndexOutOfBoundsException e){
         System.out.println(e);
     }
  }
}