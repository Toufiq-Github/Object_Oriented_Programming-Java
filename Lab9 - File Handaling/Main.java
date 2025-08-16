/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab9;

import java.io.*;

public class Main {
    public static void main(String[] args) {
        List[] lists = new List[5];
        for (int i = 0; i < 5; i++) {
            lists[i] = new List();
            lists[i].push(i + 1);
            lists[i].push(i + 2);
            lists[i].push(i + 3);
        }

        try {
            FileOutputStream fos = new FileOutputStream("Lab08_04.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(lists);
            oos.close();
            fos.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
