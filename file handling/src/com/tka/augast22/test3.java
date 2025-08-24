package com.tka.augast22;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class test3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String path = "C:\\Users\\aishw\\OneDrive\\Desktop\\filehandling\\db1.txt";
        student s1 = new student("jay", "jay@gmail.com", "jay@1234");
        student s2 = new student("raj", "raj@gmail.com", "raj@5678");
        FileOutputStream fo = null;
        ObjectOutputStream oos = null;

        try {
            fo = new FileOutputStream(path);
            System.out.println("File opened successfully in writing mode!!");

            oos = new ObjectOutputStream(fo);

          
            oos.writeObject(s1);
            oos.writeObject(s2);
           

            System.out.println("Two objects written successfully!");

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
                if (fo != null) fo.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}