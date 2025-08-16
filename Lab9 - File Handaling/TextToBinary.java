/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab9;


import java.io.*;

public class TextToBinary {
    public static void main(String[] args) {
        
        File textFile = new File("input.txt");

        try {
            
            BufferedReader reader = new BufferedReader(new FileReader(textFile));

            
            FileOutputStream fos = new FileOutputStream("output.bin");

            
            DataOutputStream dos = new DataOutputStream(fos);

            
            String line;
            while ((line = reader.readLine()) != null) {
                dos.writeUTF(line);
            }

            
            reader.close();
            dos.close();
            fos.close();

            
            System.out.println("Finished writing to file.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}



