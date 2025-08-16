/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab9;


import java.io.*;
import java.util.Random;

public class Lab08_02 {
    public static void main(String[] args) {
        
        File file = new File("Lab08_02.dat");

        try {
            
            FileOutputStream fos = new FileOutputStream(file, true);

            
            if (!file.exists()) {
                file.createNewFile();
                fos = new FileOutputStream(file);
            }

                        DataOutputStream dos = new DataOutputStream(fos);

           
            Random random = new Random();
            for (int i = 0; i < 100; i++) {
                int num = random.nextInt(100) + 1;
                dos.writeInt(num);
                dos.writeByte(' ');
            }

           
            dos.close();
            fos.close();

            
            System.out.println("Finished writing to file.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}



