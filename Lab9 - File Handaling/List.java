/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab9;

import java.io.Serializable;

public class List implements Serializable {
    private int Index;
    private int MaxSize;
    private int[] Data;

   
    public List() {
        this.MaxSize = 10;
        this.Index = -1;
        this.Data = new int[MaxSize];
    }

    
    public List(int MaxSize) {
        this.MaxSize = MaxSize;
        this.Index = -1;
        this.Data = new int[MaxSize];
    }

   
    public void push(int data) {
        if (Index < MaxSize - 1) {
            Index++;
            Data[Index] = data;
        }
        else {
            System.out.println("List is full, cannot add more items");
        }
    }

    
    public void pop() {
        if (Index > -1) {
            Index--;
        }
        else {
            System.out.println("List is empty, cannot remove items");
        }
    }

    
    public int top() {
        if (Index > -1) {
            return Data[Index];
        }
        else {
            System.out.println("List is empty");
            return -1; 
        }
    }

    
    public void display() {
        if (Index > -1) {
            System.out.print("[");
            for (int i = 0; i <= Index; i++) {
                System.out.print(Data[i]);
                if (i < Index) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
        else {
            System.out.println("List is empty");
        }
    }
}
