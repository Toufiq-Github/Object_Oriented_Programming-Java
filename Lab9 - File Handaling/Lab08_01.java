/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab9;

import java.io.*;
import java.util.Random;

public class Lab08_01 {
    public static void main(String[] args) {
        
        File file = new File("Lab08 01.txt");

        try {
          
            FileWriter writer = new FileWriter(file, true);

           
            if (!file.exists()) {
                file.createNewFile();
                writer = new FileWriter(file);
            }

            
            Random random = new Random();
            for (int i = 0; i < 100; i++) {
                int num = random.nextInt(100) + 1;
                writer.write(Integer.toString(num) + " ");
            }

            
            writer.close();

            
            System.out.println("Finished writing to file.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}



