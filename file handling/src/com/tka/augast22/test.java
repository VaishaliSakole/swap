package com.tka.augast22;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String path= "C:\\Users\\aishw\\OneDrive\\Desktop\\filehandling\\db.txt.txt";
 student s1=new student("jay","jay@gmil.com","jay@1234");
 FileOutputStream fo =null;
 ObjectOutputStream foo=null;
try {
 fo= new FileOutputStream(path);
 System.out.println(" file openned successfully in writing mode");
foo=new  ObjectOutputStream(fo);
     foo.writeObject(s1);
	}
catch(FileNotFoundException e) {
	e.printStackTrace();
} catch (IOException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
finally {

    try {
        if (fo != null) fo.close();
        if (foo != null) foo.close();
    } catch (IOException e) {
        e.printStackTrace();
    }
}
	}
}
